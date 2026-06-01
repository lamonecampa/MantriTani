package com.example.viewmodel

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color as AndroidColor
import android.util.Base64
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api.Candidate
import com.example.api.Content
import com.example.api.GeminiRequest
import com.example.api.InlineData
import com.example.api.Part
import com.example.api.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.util.UUID

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val isUser: Boolean,
    val image: Bitmap? = null,
    val timestamp: Long = System.currentTimeMillis()
)

// -- States for Calculators --
data class PesticideInput(
    val luasLahan: String = "1",
    val dosisRekomendasi: String = "2.0", // ml/liter
    val kapasitasTangki: String = "16", // liter
    val volumeSemprotPerHa: String = "400" // liter/hektar
)

data class PesticideResult(
    val totalPesticideNeeded: Double, // total ml atau gram
    val totalVolumeSemprot: Double,   // total liter air
    val jumlahTangkiSemprot: Double,  // berapa kali isi ulang tangki
    val dosisPerTangki: Double        // ml atau gram pestisida sekali isi tangki
)

data class FertilizerInput(
    val komoditas: String = "Padi", // "Padi", "Jagung", "Cabai"
    val luasLahan: String = "1", // hektar
    val targetHasil: String = "6.0", // ton per hektar
    val hargaUreaPerKg: String = "5000", // Rp per kg
    val hargaNpkPerKg: String = "9000",   // Rp per kg
    val hargaOrganikPerKg: String = "3000" // Rp per kg
)

data class FertilizerResult(
    val ureaNeededKg: Double,
    val npkNeededKg: Double,
    val organikNeededKg: Double,
    val ureaSacks: Int,  // asumsikan 50kg per karung
    val npkSacks: Int,
    val organikSacks: Int,
    val estimasiBiayaUrea: Double,
    val estimasiBiayaNpk: Double,
    val estimasiBiayaOrganik: Double,
    val totalBiayaPupuk: Double
)

data class RoiInput(
    val komoditas: String = "Padi",
    val luasLahan: String = "1", // hektar
    val biayaBibit: String = "2000000", // Rupiah
    val biayaPestisida: String = "1500000",
    val biayaPupuk: String = "3500000",
    val biayaTenagaKerja: String = "4000000",
    val biayaLainnya: String = "1000000",
    val estimasiHasilTon: String = "6.5", // ton total hasil
    val prediksiHargaJualPerKg: String = "7000" // Rupiah per kg
)

data class RoiResult(
    val totalPengeluaran: Double,
    val totalPendapatanKotor: Double,
    val labaBersih: Double,
    val roiPercentage: Double // Prosentase ROI
)

class MainViewModel : ViewModel() {

    // --- Chat Room States ---
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                text = "Halo pak/bu tani! Saya **MantriTani**, asisten medis pertanian terpercaya Anda. \n\nSaya bisa membantu mendiagnosis penyakit tanaman lewat analisa keluhan teks atau dari **foto daun tanaman Anda**. Silakan kirim pertanyaan atau foto daun tanaman Anda di sini!",
                isUser = false
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _chatInput = MutableStateFlow("")
    val chatInput: StateFlow<String> = _chatInput.asStateFlow()

    private val _selectedBitmap = MutableStateFlow<Bitmap?>(null)
    val selectedBitmap: StateFlow<Bitmap?> = _selectedBitmap.asStateFlow()

    private val _isTyping = MutableStateFlow(false)
    val isTyping: StateFlow<Boolean> = _isTyping.asStateFlow()

    // --- Calculator States ---
    private val _pesticideInput = MutableStateFlow(PesticideInput())
    val pesticideInput: StateFlow<PesticideInput> = _pesticideInput.asStateFlow()

    private val _pesticideResult = MutableStateFlow<PesticideResult?>(null)
    val pesticideResult: StateFlow<PesticideResult?> = _pesticideResult.asStateFlow()

    private val _fertilizerInput = MutableStateFlow(FertilizerInput())
    val fertilizerInput: StateFlow<FertilizerInput> = _fertilizerInput.asStateFlow()

    private val _fertilizerResult = MutableStateFlow<FertilizerResult?>(null)
    val fertilizerResult: StateFlow<FertilizerResult?> = _fertilizerResult.asStateFlow()

    private val _roiInput = MutableStateFlow(RoiInput())
    val roiInput: StateFlow<RoiInput> = _roiInput.asStateFlow()

    private val _roiResult = MutableStateFlow<RoiResult?>(null)
    val roiResult: StateFlow<RoiResult?> = _roiResult.asStateFlow()

    init {
        // Trigger initial calculations
        calculatePesticide()
        calculateFertilizer()
        calculateRoi()
    }

    // --- Chat Logic ---
    fun updateChatInput(input: String) {
        _chatInput.value = input
    }

    fun selectBitmap(bitmap: Bitmap?) {
        _selectedBitmap.value = bitmap
    }

    fun makeSampleLeafBitmap(type: String): Bitmap {
        val bitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = Paint()

        // Background
        paint.color = AndroidColor.parseColor("#1B4332")
        canvas.drawRect(0f, 0f, 300f, 300f, paint)

        // Leaf Body (Oval)
        paint.color = AndroidColor.parseColor("#40916C")
        paint.style = Paint.Style.FILL
        canvas.drawOval(50f, 100f, 250f, 200f, paint)

        // Sick Spot details
        paint.style = Paint.Style.FILL
        when (type) {
            "Blas Padi" -> {
                paint.color = AndroidColor.parseColor("#8E6E53") // Brown spots
                canvas.drawCircle(120f, 140f, 15f, paint)
                canvas.drawCircle(180f, 160f, 12f, paint)
                canvas.drawCircle(150f, 130f, 8f, paint)
            }
            "Bakteri Daun" -> {
                paint.color = AndroidColor.parseColor("#FFE600") // Yellow rings
                canvas.drawCircle(110f, 150f, 18f, paint)
                canvas.drawCircle(190f, 130f, 16f, paint)
                paint.color = AndroidColor.parseColor("#5F4E2B") // Dark centers
                canvas.drawCircle(110f, 150f, 8f, paint)
                canvas.drawCircle(190f, 130f, 7f, paint)
            }
            "Kutu Kebul" -> {
                paint.color = AndroidColor.parseColor("#FFFFFF") // White flies spots
                canvas.drawCircle(100f, 130f, 5f, paint)
                canvas.drawCircle(110f, 135f, 4f, paint)
                canvas.drawCircle(170f, 150f, 6f, paint)
                canvas.drawCircle(185f, 145f, 5f, paint)
                canvas.drawCircle(210f, 135f, 4f, paint)
            }
            else -> {
                paint.color = AndroidColor.parseColor("#F4A261") // Mild infestation
                canvas.drawCircle(150f, 150f, 20f, paint)
            }
        }

        // Draw cross representing MantriTani
        paint.color = AndroidColor.RED
        paint.strokeWidth = 4f
        canvas.drawLine(140f, 40f, 160f, 40f, paint)
        canvas.drawLine(150f, 30f, 150f, 50f, paint)

        return bitmap
    }

    private fun Bitmap.toBase64(): String {
        val outputStream = ByteArrayOutputStream()
        this.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
        return Base64.encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)
    }

    fun sendMessage() {
        val text = _chatInput.value.trim()
        val bitmap = _selectedBitmap.value

        if (text.isEmpty() && bitmap == null) return

        // Create user message
        val userMsg = ChatMessage(text = text, isUser = true, image = bitmap)
        _chatMessages.value = _chatMessages.value + userMsg

        // Reset input state
        _chatInput.value = ""
        _selectedBitmap.value = null
        _isTyping.value = true

        viewModelScope.launch {
            try {
                val apiKey = com.example.BuildConfig.GEMINI_API_KEY
                if (apiKey == "MY_GEMINI_API_KEY" || apiKey.isEmpty()) {
                    _chatMessages.value = _chatMessages.value + ChatMessage(
                        text = "Kunci API Gemini tidak terkonfigurasi. Silakan atur GEMINI_API_KEY Anda di Panel Secrets AI Studio untuk mendiagnosis secara cerdas menggunakan kecerdasan buatan!\n\n*(Sebagai alternatif, tim kami siap mengarahkan Anda ke tab Library Pintar di bawah untuk panduan lengkap).* ",
                        isUser = false
                    )
                    _isTyping.value = false
                    return@launch
                }

                val systemInstruction = "Anda adalah MantriTani, asisten medis pertanian terpercaya di Indonesia. " +
                        "Tugas utama Anda adalah mendiagnosis penyakit tanaman secara akurat berbasis keluhan teks atau dari foto daun yang sakit, serta memberikan " +
                        "panduan detail langkah demi langkah pengendalian hama secara ramah, lengkap, dan profesional dalam bahasa Indonesia. " +
                        "Batasi jawaban Anda hanya seputar topik pertanian, budidaya tanaman, hama, pupuk, dosis pestisida, dan penyakit pertanian. " +
                        "Jika ditanya di luar konteks pertanian, tolak secara halus dan arahkan kembali ke topik pertanian."

                val contentsToSend = mutableListOf<com.example.api.Part>()
                if (text.isNotEmpty()) {
                    contentsToSend.add(Part(text = text))
                }
                if (bitmap != null) {
                    val base64Image = withContext(Dispatchers.IO) { bitmap.toBase64() }
                    contentsToSend.add(Part(inlineData = InlineData(mimeType = "image/jpeg", data = base64Image)))
                }

                val request = GeminiRequest(
                    contents = listOf(Content(parts = contentsToSend)),
                    systemInstruction = Content(parts = listOf(Part(text = systemInstruction)))
                )

                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.service.generateContent(apiKey, request)
                }

                val replyText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    ?: "Maaf, saya tidak dapat memahami gambar/pesan tersebut. Bisakah Anda menjelaskannya secara lebih rinci?"

                _chatMessages.value = _chatMessages.value + ChatMessage(text = replyText, isUser = false)

            } catch (e: Exception) {
                _chatMessages.value = _chatMessages.value + ChatMessage(
                    text = "Gagal menghubungi MantriTani AI: ${e.localizedMessage}. Silakan periksa koneksi internet Anda atau coba kembali beberapa saat lagi.",
                    isUser = false
                )
            } finally {
                _isTyping.value = false
            }
        }
    }

    // --- Calculator Logic ---

    // 1. Pesticide Calc
    fun updatePesticideLuasLahan(v: String) {
        _pesticideInput.value = _pesticideInput.value.copy(luasLahan = v)
        calculatePesticide()
    }
    fun updatePesticideDosis(v: String) {
        _pesticideInput.value = _pesticideInput.value.copy(dosisRekomendasi = v)
        calculatePesticide()
    }
    fun updatePesticideTangki(v: String) {
        _pesticideInput.value = _pesticideInput.value.copy(kapasitasTangki = v)
        calculatePesticide()
    }
    fun updatePesticideVolumeSemprot(v: String) {
        _pesticideInput.value = _pesticideInput.value.copy(volumeSemprotPerHa = v)
        calculatePesticide()
    }

    private fun calculatePesticide() {
        val input = _pesticideInput.value
        val luas = input.luasLahan.toDoubleOrNull() ?: 1.0
        val dosis = input.dosisRekomendasi.toDoubleOrNull() ?: 2.0
        val tangki = input.kapasitasTangki.toDoubleOrNull() ?: 16.0
        val volumePerHa = input.volumeSemprotPerHa.toDoubleOrNull() ?: 400.0

        val totalVolumeSemprot = volumePerHa * luas
        val totalPesticideNeeded = totalVolumeSemprot * dosis // total ml
        val jumlahTangkiSemprot = if (tangki > 0) totalVolumeSemprot / tangki else 0.0
        val dosisPerTangki = dosis * tangki

        _pesticideResult.value = PesticideResult(
            totalPesticideNeeded = totalPesticideNeeded,
            totalVolumeSemprot = totalVolumeSemprot,
            jumlahTangkiSemprot = jumlahTangkiSemprot,
            dosisPerTangki = dosisPerTangki
        )
    }

    // 2. Fertilizer Calc
    fun updateFertilizerKomoditas(v: String) {
        _fertilizerInput.value = _fertilizerInput.value.copy(komoditas = v)
        calculateFertilizer()
    }
    fun updateFertilizerLuasLahan(v: String) {
        _fertilizerInput.value = _fertilizerInput.value.copy(luasLahan = v)
        calculateFertilizer()
    }
    fun updateFertilizerTargetHasil(v: String) {
        _fertilizerInput.value = _fertilizerInput.value.copy(targetHasil = v)
        calculateFertilizer()
    }
    fun updateFertilizerHargaUrea(v: String) {
        _fertilizerInput.value = _fertilizerInput.value.copy(hargaUreaPerKg = v)
        calculateFertilizer()
    }
    fun updateFertilizerHargaNpk(v: String) {
        _fertilizerInput.value = _fertilizerInput.value.copy(hargaNpkPerKg = v)
        calculateFertilizer()
    }
    fun updateFertilizerHargaOrganik(v: String) {
        _fertilizerInput.value = _fertilizerInput.value.copy(hargaOrganikPerKg = v)
        calculateFertilizer()
    }

    private fun calculateFertilizer() {
        val input = _fertilizerInput.value
        val komoditas = input.komoditas
        val luas = input.luasLahan.toDoubleOrNull() ?: 1.0
        val target = input.targetHasil.toDoubleOrNull() ?: 6.0

        val pUrea = input.hargaUreaPerKg.toDoubleOrNull() ?: 5000.0
        val pNpk = input.hargaNpkPerKg.toDoubleOrNull() ?: 9000.0
        val pOrganik = input.hargaOrganikPerKg.toDoubleOrNull() ?: 3000.0

        // Basal nutrient rules per Ha
        val (baseUrea, baseNpk, baseOrg) = when (komoditas) {
            "Padi" -> Triple(250.0, 300.0, 500.0)
            "Jagung" -> Triple(300.0, 250.0, 400.0)
            "Cabai" -> Triple(200.0, 400.0, 800.0)
            else -> Triple(250.0, 300.0, 500.0)
        }

        // Efficiency Factor: If target harvest is high, scaling is increased slightly
        val multiplier = 1.0 + ((target - 5.0).coerceAtLeast(0.0) * 0.1)

        val ureaNeededKg = baseUrea * luas * multiplier
        val npkNeededKg = baseNpk * luas * multiplier
        val organikNeededKg = baseOrg * luas * multiplier

        val ureaSacks = kotlin.math.ceil(ureaNeededKg / 50.0).toInt()
        val npkSacks = kotlin.math.ceil(npkNeededKg / 50.0).toInt()
        val organikSacks = kotlin.math.ceil(organikNeededKg / 50.0).toInt()

        val estimasiBiayaUrea = ureaNeededKg * pUrea
        val estimasiBiayaNpk = npkNeededKg * pNpk
        val estimasiBiayaOrganik = organikNeededKg * pOrganik
        val totalBiayaPupuk = estimasiBiayaUrea + estimasiBiayaNpk + estimasiBiayaOrganik

        _fertilizerResult.value = FertilizerResult(
            ureaNeededKg = ureaNeededKg,
            npkNeededKg = npkNeededKg,
            organikNeededKg = organikNeededKg,
            ureaSacks = ureaSacks,
            npkSacks = npkSacks,
            organikSacks = organikSacks,
            estimasiBiayaUrea = estimasiBiayaUrea,
            estimasiBiayaNpk = estimasiBiayaNpk,
            estimasiBiayaOrganik = estimasiBiayaOrganik,
            totalBiayaPupuk = totalBiayaPupuk
        )
    }

    // 3. ROI Economy Calc
    fun updateRoiKomoditas(v: String) {
        _roiInput.value = _roiInput.value.copy(komoditas = v)
        calculateRoi()
    }
    fun updateRoiLuasLahan(v: String) {
        _roiInput.value = _roiInput.value.copy(luasLahan = v)
        calculateRoi()
    }
    fun updateRoiBibit(v: String) {
        _roiInput.value = _roiInput.value.copy(biayaBibit = v)
        calculateRoi()
    }
    fun updateRoiPestisida(v: String) {
        _roiInput.value = _roiInput.value.copy(biayaPestisida = v)
        calculateRoi()
    }
    fun updateRoiPupuk(v: String) {
        _roiInput.value = _roiInput.value.copy(biayaPupuk = v)
        calculateRoi()
    }
    fun updateRoiTenaga(v: String) {
        _roiInput.value = _roiInput.value.copy(biayaTenagaKerja = v)
        calculateRoi()
    }
    fun updateRoiLainnya(v: String) {
        _roiInput.value = _roiInput.value.copy(biayaLainnya = v)
        calculateRoi()
    }
    fun updateRoiHasil(v: String) {
        _roiInput.value = _roiInput.value.copy(estimasiHasilTon = v)
        calculateRoi()
    }
    fun updateRoiHargaJual(v: String) {
        _roiInput.value = _roiInput.value.copy(prediksiHargaJualPerKg = v)
        calculateRoi()
    }

    private fun calculateRoi() {
        val input = _roiInput.value
        val bBibit = input.biayaBibit.toDoubleOrNull() ?: 2000000.0
        val bPest = input.biayaPestisida.toDoubleOrNull() ?: 1500000.0
        val bPupuk = input.biayaPupuk.toDoubleOrNull() ?: 3500000.0
        val bTenaga = input.biayaTenagaKerja.toDoubleOrNull() ?: 4000000.0
        val bLain = input.biayaLainnya.toDoubleOrNull() ?: 1000000.0

        val totalPengeluaran = bBibit + bPest + bPupuk + bTenaga + bLain

        val hasilTon = input.estimasiHasilTon.toDoubleOrNull() ?: 6.5
        val hargaJual = input.prediksiHargaJualPerKg.toDoubleOrNull() ?: 7000.0

        val totalPendapatanKotor = (hasilTon * 1000.0) * hargaJual
        val labaBersih = totalPendapatanKotor - totalPengeluaran
        val roiPercentage = if (totalPengeluaran > 0) (labaBersih / totalPengeluaran) * 100.0 else 0.0

        _roiResult.value = RoiResult(
            totalPengeluaran = totalPengeluaran,
            totalPendapatanKotor = totalPendapatanKotor,
            labaBersih = labaBersih,
            roiPercentage = roiPercentage
        )
    }
}
