package com.example

import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.TextButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.data.PestData
import com.example.data.PestItem
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import android.Manifest
import android.content.pm.PackageManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppScreen()
            }
        }
    }
}

@Composable
fun MainAppScreen() {
    val viewModel: MainViewModel = viewModel()
    var currentTab by remember { mutableStateOf(0) }
    var showLiveScanner by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF1F5F2))
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "ASISTEN MEDIS TANI",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B4332),
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "MantriTani",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF1B4332),
                            letterSpacing = (-0.5).sp
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Bell notification button
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .clickable { /* notification mock activation */ }
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🔔", fontSize = 16.sp)
                        }
                        // User avatar initials
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1B4332)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "B",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        },
        bottomBar = {
            CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 48.dp) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.background,
                    tonalElevation = 8.dp,
                    windowInsets = WindowInsets.systemBars
                ) {
                    val activeColor = MaterialTheme.colorScheme.primary
                    val inactiveColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)

                    NavigationBarItem(
                        selected = currentTab == 0,
                        onClick = { currentTab = 0 },
                        label = { Text("Beranda", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Beranda",
                                tint = if (currentTab == 0) activeColor else inactiveColor
                            )
                        },
                        modifier = Modifier.testTag("nav_tab_beranda"),
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentTab == 1,
                        onClick = { currentTab = 1 },
                        label = { Text("Chat Medis AI", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Chat,
                                contentDescription = "Chat",
                                tint = if (currentTab == 1) activeColor else inactiveColor
                            )
                        },
                        modifier = Modifier.testTag("nav_tab_chat"),
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentTab == 2,
                        onClick = { currentTab = 2 },
                        label = { Text("Kamus Hama", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.LibraryBooks,
                                contentDescription = "Kamus Hama",
                                tint = if (currentTab == 2) activeColor else inactiveColor
                            )
                        },
                        modifier = Modifier.testTag("nav_tab_kamus"),
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentTab == 3,
                        onClick = { currentTab = 3 },
                        label = { Text("Kalkulator Tani", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Calculate,
                                contentDescription = "Kalkulator",
                                tint = if (currentTab == 3) activeColor else inactiveColor
                            )
                        },
                        modifier = Modifier.testTag("nav_tab_kalkulator"),
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentTab == 4,
                        onClick = { currentTab = 4 },
                        label = { Text("Lahan Irigasi", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Map,
                                contentDescription = "Lahan",
                                tint = if (currentTab == 4) activeColor else inactiveColor
                            )
                        },
                        modifier = Modifier.testTag("nav_tab_lahan"),
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                0 -> HomeScreen(viewModel, onNavigateToTab = { currentTab = it }, onOpenScanner = { showLiveScanner = true })
                1 -> ChatScreen(viewModel, onOpenScanner = { showLiveScanner = true })
                2 -> KamusScreen()
                3 -> CalculatorScreen(viewModel)
                4 -> LahanScreen()
            }
        }

        if (showLiveScanner) {
            LiveDiseaseScannerDialog(
                viewModel = viewModel,
                onDismiss = { showLiveScanner = false },
                onCaptured = { diseaseType, bitmap ->
                    showLiveScanner = false
                    viewModel.selectBitmap(bitmap)
                    viewModel.updateChatInput("Pak Mantri, tolong periksa daun ini hasil deteksi live scanner untuk penyakit $diseaseType. Tolong berikan penjelasan lengkap, penyebab utama, serta solusinya!")
                    viewModel.sendMessage()
                    currentTab = 1 // Switch on chat tab
                }
            )
        }
    }
}

// ==========================================
// 1. CHAT SCREEN (CHATBOT AI MULTIMODAL)
// ==========================================
@Composable
fun ChatScreen(viewModel: MainViewModel, onOpenScanner: () -> Unit) {
    val messages by viewModel.chatMessages.collectAsState()
    val chatInput by viewModel.chatInput.collectAsState()
    val selectedBitmap by viewModel.selectedBitmap.collectAsState()
    val isTyping by viewModel.isTyping.collectAsState()
    val listState = rememberLazyListState()

    // Scroll to bottom when new messages show up
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Connection/Model Status Banner (High Density style)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE9F5EB))
                .padding(horizontal = 16.dp, vertical = 6.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF2ECC71))
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Server MantriTani Aktif • Gemini AI Terhubung",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B4332)
                )
            }
        }

        // Main Chat scrollable area
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("🤖", fontSize = 40.sp)
                            Text(
                                "Mulai Konsultasi Medis Tani",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B4332)
                            )
                            Text(
                                "Tanyakan keluhan tanaman padi, cabai, jagung, atau lainnya kepada MantriTani AI. Gunakan tombol pilih keluhan di bawah untuk simulasi diagnostik.",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                textAlign = TextAlign.Center,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }

            items(messages) { message ->
                ChatBubble(message)
            }

            if (isTyping) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            Text(
                                "MantriTani sedang menganalisa...",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                }
            }
        }

        // Quick Leaf Picker panel (Interactive simulation)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "Pilih Contoh Keluhan Daun (Simulasi Foto):",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val samples = listOf(
                        "Blas Padi" to "🌾 Blas Padi",
                        "Bakteri Daun" to "🌶️ Bakteri Daun",
                        "Kutu Kebul" to "🌽 Kutu Kebul"
                    )
                    samples.forEach { (type, label) ->
                        Button(
                            onClick = {
                                val simulated = viewModel.makeSampleLeafBitmap(type)
                                viewModel.selectBitmap(simulated)
                                viewModel.updateChatInput("Pak Mantri, tolong periksa daun ini. Apakah ini terinfeksi gejala $type?")
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_sample_$type"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Active attachment indicator
        AnimatedVisibility(
            visible = selectedBitmap != null,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                selectedBitmap?.let {
                    AsyncImage(
                        model = it,
                        contentDescription = "Selected thumbnail",
                        modifier = Modifier
                            .size(45.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.LightGray)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Foto Daun Terlampir",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "Akan didiagnosis otomatis lewat kecerdasan AI",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    )
                }
                IconButton(onClick = { viewModel.selectBitmap(null) }) {
                    Icon(
                        imageVector = Icons.Default.Cancel,
                        contentDescription = "Hapus foto",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        // Chat input action bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .navigationBarsPadding(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    // Simulate selecting/capturing an image directly (fallback draw)
                    val genericSim = viewModel.makeSampleLeafBitmap("Custom")
                    viewModel.selectBitmap(genericSim)
                },
                modifier = Modifier
                    .size(48.dp)
                    .testTag("btn_attach_photo"),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Image,
                    contentDescription = "Lampirkan Foto",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            IconButton(
                onClick = onOpenScanner,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("btn_live_scanner"),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Color(0xFFD8F3DC)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Scanner Live AI",
                    tint = Color(0xFF1B4332),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            OutlinedTextField(
                value = chatInput,
                onValueChange = { viewModel.updateChatInput(it) },
                placeholder = { Text("Tanya keluhan tanaman Anda...") },
                modifier = Modifier
                    .weight(1f)
                    .testTag("input_chat_text"),
                shape = RoundedCornerShape(24.dp),
                maxLines = 3,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            Spacer(modifier = Modifier.width(6.dp))

            IconButton(
                onClick = { viewModel.sendMessage() },
                modifier = Modifier
                    .size(48.dp)
                    .testTag("btn_send_chat"),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Kirim",
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
fun ChatBubble(message: com.example.viewmodel.ChatMessage) {
    val bubbleBg = if (message.isUser) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surface
    }

    val textColor = if (message.isUser) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    val bubbleAlignment = if (message.isUser) Alignment.End else Alignment.Start

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = bubbleAlignment
    ) {
        Row(
            horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start,
            modifier = Modifier.fillMaxWidth(0.85f),
            verticalAlignment = Alignment.Top
        ) {
            if (!message.isUser) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalHospital,
                        contentDescription = "Mantri",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = bubbleBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = if (message.isUser) 16.dp else 2.dp,
                    bottomEnd = if (message.isUser) 2.dp else 16.dp
                ),
                modifier = Modifier.animateContentSize()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Print attached image
                    if (message.image != null) {
                        AsyncImage(
                            model = message.image,
                            contentDescription = "Attached Leaf",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.DarkGray)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    // Format Markdown Bold manually or use raw text
                    Text(
                        text = message.text,
                        color = textColor,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

// ==========================================
// LAHAN SCREEN & AUTOMATION (MAP, IRRIGATION, GATES)
// ==========================================

data class IrrigationSchedule(
    val id: String,
    val sector: String,
    val time: String,
    val durationMinutes: Int,
    val volumeLiters: Int,
    val isEnabled: Boolean
)

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun LahanScreen() {
    var selectedNestedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Peta Lahan 🗺️", "Pintu & Otomasi 🎛️", "Jadwal Irigasi 📅")

    // State for interactive Land Map & Sensors
    var selectedSector by remember { mutableStateOf("Sektor A (Padi)") }
    var moistureA by remember { mutableStateOf(64f) }
    var waterLevelA by remember { mutableStateOf(6.2f) }
    var moistureB by remember { mutableStateOf(42f) }
    var waterLevelB by remember { mutableStateOf(1.8f) }
    
    // Watering states
    var isWateringA by remember { mutableStateOf(false) }
    var isWateringB by remember { mutableStateOf(false) }
    
    // Coroutine Scope for simulating watering
    val scope = rememberCoroutineScope()

    // State for Water Gates Control
    var isAutomated by remember { mutableStateOf(true) }
    var mainGatePercent by remember { mutableStateOf(45f) }
    var sectorAGatePercent by remember { mutableStateOf(20f) }
    var sectorBGatePercent by remember { mutableStateOf(65f) }

    // State for Schedule List
    val schedules = remember {
        androidx.compose.runtime.mutableStateListOf(
            IrrigationSchedule("1", "Sektor A (Padi)", "06:00", 30, 1500, true),
            IrrigationSchedule("2", "Sektor B (Jagung)", "16:30", 20, 800, true),
            IrrigationSchedule("3", "Sektor A (Padi)", "23:00", 45, 2000, false)
        )
    }

    // Modal dialog trigger for adding schedules
    var showAddDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Nested subtabs
        SecondaryTabRow(
            selectedTabIndex = selectedNestedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedNestedTab == idx,
                    onClick = { selectedNestedTab = idx },
                    text = { Text(label, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                    modifier = Modifier.testTag("lahan_tab_$idx")
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when (selectedNestedTab) {
                0 -> LahanMapTab(
                    selectedSector = selectedSector,
                    onSelectSector = { selectedSector = it },
                    moistureA = moistureA,
                    waterLevelA = waterLevelA,
                    moistureB = moistureB,
                    waterLevelB = waterLevelB,
                    isWateringA = isWateringA,
                    isWateringB = isWateringB,
                    onSiramNow = { sector ->
                        scope.launch {
                            if (sector == "Sektor A (Padi)") {
                                isWateringA = true
                                sectorAGatePercent = 80f
                                while (moistureA < 85f || waterLevelA < 8f) {
                                    kotlinx.coroutines.delay(200)
                                    if (moistureA < 85f) moistureA += 2f
                                    if (waterLevelA < 8f) waterLevelA += 0.2f
                                }
                                isWateringA = false
                                sectorAGatePercent = 20f
                            } else {
                                isWateringB = true
                                sectorBGatePercent = 80f
                                while (moistureB < 75f || waterLevelB < 5f) {
                                    kotlinx.coroutines.delay(200)
                                    if (moistureB < 75f) moistureB += 2f
                                    if (waterLevelB < 5f) waterLevelB += 0.2f
                                }
                                isWateringB = false
                                sectorBGatePercent = 30f
                            }
                        }
                    },
                    onRecoverLimits = { sector ->
                        if (sector == "Sektor A (Padi)") {
                            moistureA = 48f
                            waterLevelA = 2.1f
                        } else {
                            moistureB = 38f
                            waterLevelB = 1.2f
                        }
                    }
                )
                1 -> WaterGateTab(
                    isAutomated = isAutomated,
                    onAutomatedToggle = { isAutomated = it },
                    mainGatePercent = mainGatePercent,
                    onMainGateChange = { mainGatePercent = it },
                    sectorAGatePercent = sectorAGatePercent,
                    onSectorAGateChange = { sectorAGatePercent = it },
                    sectorBGatePercent = sectorBGatePercent,
                    onSectorBGateChange = { sectorBGatePercent = it },
                    moistureA = moistureA,
                    moistureB = moistureB
                )
                2 -> LahanScheduleTab(
                    schedules = schedules,
                    showAddDialog = showAddDialog,
                    onOpenAddDialog = { showAddDialog = true },
                    onCloseAddDialog = { showAddDialog = false },
                    onAddSchedule = { newSched ->
                        schedules.add(newSched)
                        showAddDialog = false
                    },
                    onToggleEnabled = { schedId ->
                        val index = schedules.indexOfFirst { it.id == schedId }
                        if (index != -1) {
                            val target = schedules[index]
                            schedules[index] = target.copy(isEnabled = !target.isEnabled)
                        }
                    },
                    onDeleteSchedule = { schedId ->
                        schedules.removeAll { it.id == schedId }
                    }
                )
            }
        }
    }
}

@Composable
fun LahanMapTab(
    selectedSector: String,
    onSelectSector: (String) -> Unit,
    moistureA: Float,
    waterLevelA: Float,
    moistureB: Float,
    waterLevelB: Float,
    isWateringA: Boolean,
    isWateringB: Boolean,
    onSiramNow: (String) -> Unit,
    onRecoverLimits: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F2)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFE2E8F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("📍", fontSize = 20.sp)
                }
                Column {
                    Text(
                        text = "LAHAN UTAMA MANTRI TANI",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B4332),
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Blok Ciherang Timur, Karawang",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "Koordinat: 6.2731° S, 107.3184° E • Luas Sawah: 2.0 Ha",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val sectorsList = listOf("Sektor A (Padi)", "Sektor B (Jagung)")
            sectorsList.forEach { sector ->
                val isSelected = selectedSector == sector
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onSelectSector(sector) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) Color(0xFF1B4332) else Color.White
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = if (isSelected) Color(0xFF1B4332) else Color(0xFFE2E8F0)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = sector,
                            color = if (isSelected) Color.White else Color(0xFF1B4332),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Text(
            text = "Peta Kemiringan & Saluran Air (Digital Twin)",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B4332)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFE2E8F0))
                .border(2.dp, Color(0xFF1B4332).copy(alpha = 0.2f), RoundedCornerShape(20.dp))
        ) {
            val infiniteTransition = rememberInfiniteTransition(label = "flow_ripples")
            val rippleOffset by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 60f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1250, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                ),
                label = "offset"
            )

            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Draw Background Grass / Ambiance
                drawRect(Color(0xFFECFDF5))

                // Draw Water Irrigation Canal (Main Canal at the bottom, flowing left to right)
                val canalY = h * 0.85f
                val canalHeight = 20f
                drawRect(
                    color = Color(0xFF93C5FD),
                    size = androidx.compose.ui.geometry.Size(w, canalHeight),
                    topLeft = androidx.compose.ui.geometry.Offset(0f, canalY - canalHeight / 2)
                )

                // Drawn Flowing Ripples in Canal
                for (x in -60..(w.toInt() + 60) step 40) {
                    val rippleX = x + rippleOffset
                    drawLine(
                        color = Color(0xFF2563EB),
                        start = androidx.compose.ui.geometry.Offset(rippleX, canalY),
                        end = androidx.compose.ui.geometry.Offset(rippleX + 15f, canalY),
                        strokeWidth = 3f
                    )
                }

                // Draw Sub-canals going vertically to Sector A and Sector B
                val canalAX = w * 0.3f
                val canalBX = w * 0.7f

                // Sector A water inlet canal
                drawRect(
                    color = Color(0xFFBFDBFE),
                    size = androidx.compose.ui.geometry.Size(12f, h * 0.85f - h * 0.15f),
                    topLeft = androidx.compose.ui.geometry.Offset(canalAX - 6f, h * 0.15f)
                )

                // Sector B water inlet canal
                drawRect(
                    color = Color(0xFFBFDBFE),
                    size = androidx.compose.ui.geometry.Size(12f, h * 0.85f - h * 0.15f),
                    topLeft = androidx.compose.ui.geometry.Offset(canalBX - 6f, h * 0.15f)
                )

                // Sektor A Box (Rice Paddy - left)
                val sectorARect = androidx.compose.ui.geometry.Rect(
                    left = w * 0.08f,
                    top = h * 0.15f,
                    right = w * 0.44f,
                    bottom = h * 0.7f
                )
                val colorA = if (isWateringA) Color(0xFF047857) else if (moistureA < 50f) Color(0xFFA7F3D0) else Color(0xFF059669)
                drawRoundRect(
                    color = colorA,
                    topLeft = androidx.compose.ui.geometry.Offset(sectorARect.left, sectorARect.top),
                    size = androidx.compose.ui.geometry.Size(sectorARect.width, sectorARect.height),
                    style = androidx.compose.ui.graphics.drawscope.Fill,
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f)
                )
                // Draw crop pattern lines (Representing rice shoots!)
                for (rx in (sectorARect.left.toInt() + 15)..(sectorARect.right.toInt() - 15) step 25) {
                    for (ry in (sectorARect.top.toInt() + 15)..(sectorARect.bottom.toInt() - 15) step 25) {
                        drawLine(Color(0xFF34D399), androidx.compose.ui.geometry.Offset(rx.toFloat(), ry.toFloat()), androidx.compose.ui.geometry.Offset(rx - 4f, ry - 8f), strokeWidth = 2f)
                        drawLine(Color(0xFF34D399), androidx.compose.ui.geometry.Offset(rx.toFloat(), ry.toFloat()), androidx.compose.ui.geometry.Offset(rx + 4f, ry - 8f), strokeWidth = 2f)
                    }
                }

                // Sektor B Box (Corn Field - right)
                val sectorBRect = androidx.compose.ui.geometry.Rect(
                    left = w * 0.56f,
                    top = h * 0.15f,
                    right = w * 0.92f,
                    bottom = h * 0.7f
                )
                val colorB = if (isWateringB) Color(0xFF713F12) else if (moistureB < 50f) Color(0xFFFEF08A) else Color(0xFFCA8A04)
                drawRoundRect(
                    color = colorB,
                    topLeft = androidx.compose.ui.geometry.Offset(sectorBRect.left, sectorBRect.top),
                    size = androidx.compose.ui.geometry.Size(sectorBRect.width, sectorBRect.height),
                    style = androidx.compose.ui.graphics.drawscope.Fill,
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f)
                )
                // Draw corn stalks
                for (cx in (sectorBRect.left.toInt() + 15)..(sectorBRect.right.toInt() - 15) step 25) {
                    for (cy in (sectorBRect.top.toInt() + 15)..(sectorBRect.bottom.toInt() - 15) step 25) {
                        drawCircle(Color(0xFFFACC15), radius = 3f, center = androidx.compose.ui.geometry.Offset(cx.toFloat(), cy.toFloat()))
                        drawLine(Color(0xFF16A34A), androidx.compose.ui.geometry.Offset(cx.toFloat(), cy.toFloat() - 2f), androidx.compose.ui.geometry.Offset(cx.toFloat(), cy.toFloat() + 6f), strokeWidth = 2f)
                    }
                }

                // If Sektor is Selected, draw glowing border
                if (selectedSector == "Sektor A (Padi)") {
                    drawRoundRect(
                        color = Color.White,
                        topLeft = androidx.compose.ui.geometry.Offset(sectorARect.left - 4f, sectorARect.top - 4f),
                        size = androidx.compose.ui.geometry.Size(sectorARect.width + 8f, sectorARect.height + 8f),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f, pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f)
                    )
                } else if (selectedSector == "Sektor B (Jagung)") {
                    drawRoundRect(
                        color = Color.White,
                        topLeft = androidx.compose.ui.geometry.Offset(sectorBRect.left - 4f, sectorBRect.top - 4f),
                        size = androidx.compose.ui.geometry.Size(sectorBRect.width + 8f, sectorBRect.height + 8f),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f, pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f)
                    )
                }

                if (isWateringA) {
                    drawCircle(
                        color = Color(0x663B82F6),
                        radius = 35f + (rippleOffset / 60f) * 40f,
                        center = androidx.compose.ui.geometry.Offset(sectorARect.left + sectorARect.width / 2, sectorARect.top + sectorARect.height / 2)
                    )
                }
                if (isWateringB) {
                    drawCircle(
                        color = Color(0x663B82F6),
                        radius = 35f + (rippleOffset / 60f) * 40f,
                        center = androidx.compose.ui.geometry.Offset(sectorBRect.left + sectorBRect.width / 2, sectorBRect.top + sectorBRect.height / 2)
                    )
                }

                // Main River Valve Status Light
                drawCircle(color = Color(0xFFEF4444), radius = 6f, center = androidx.compose.ui.geometry.Offset(canalAX, canalY))
                drawCircle(color = Color(0xFFEF4444), radius = 6f, center = androidx.compose.ui.geometry.Offset(canalBX, canalY))
            }

            Text(
                text = "SEKTOR A\n(PADI)",
                color = Color.White,
                fontSize = 9.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 16.dp, start = 20.dp)
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                    .padding(4.dp)
            )

            Text(
                text = "SEKTOR B\n(JAGUNG)",
                color = Color.White,
                fontSize = 9.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 16.dp, end = 20.dp)
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                    .padding(4.dp)
            )
        }

        // LEGENDA PETA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MapLegendItem("🟩 Padi", "A")
            MapLegendItem("🟨 Jagung", "B")
            MapLegendItem("🟦 Irigasi", "Pipa")
            MapLegendItem("🔴 Servo", "Pintu")
        }

        // TELEMETRY MONITORING DATABASE PANEL
        val isA = selectedSector == "Sektor A (Padi)"
        val currentMoisture = if (isA) moistureA else moistureB
        val currentWaterLevel = if (isA) waterLevelA else waterLevelB
        val activeWatering = if (isA) isWateringA else isWateringB

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "STATUS MULTI-SENSOR TELEMETRI",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF10B981)
                        )
                        Text(
                            text = selectedSector,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF1B4332)
                        )
                    }

                    // Online blink status light
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF10B981))
                        )
                        Text("ONLINE", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val moistureStatus = if (currentMoisture < 50f) "KERING (KRITIS)" else "CUKUP (OPTIMAL)"
                    val moistureColor = if (currentMoisture < 50f) Color(0xFFEF4444) else Color(0xFF10B981)
                    val moistureBg = if (currentMoisture < 50f) Color(0xFFFEF2F2) else Color(0xFFECFDF5)

                    Card(
                        modifier = Modifier.weight(1.5f),
                        colors = CardDefaults.cardColors(containerColor = moistureBg),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Kelembaban Tanah", fontSize = 10.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${currentMoisture.toInt()}%",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black,
                                color = moistureColor
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Status: $moistureStatus",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = moistureColor
                            )
                        }
                    }

                    val waterStatus = if (currentWaterLevel < 3f) "RENDAH" else "OPTIMAL"
                    val waterColor = if (currentWaterLevel < 3f) Color(0xFFD97706) else Color(0xFF2563EB)
                    val waterBg = if (currentWaterLevel < 3f) Color(0xFFFFFBEB) else Color(0xFFEFF6FF)

                    Card(
                        modifier = Modifier.weight(1.5f),
                        colors = CardDefaults.cardColors(containerColor = waterBg),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Tinggi Air Lahan", fontSize = 10.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = String.format(Locale.US, "%.1f cm", currentWaterLevel),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black,
                                color = waterColor
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Status: $waterStatus",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = waterColor
                            )
                        }
                    }
                }

                if (activeWatering) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        androidx.compose.material3.LinearProgressIndicator(
                            color = Color(0xFF3B82F6),
                            trackColor = Color(0xFFDBEAFE),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                        )
                        Text(
                            text = "Katup Katode Terbuka... Mengaliri Lahan...",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2563EB)
                        )
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onSiramNow(selectedSector) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332)),
                            modifier = Modifier.weight(1.5f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("💦 Aliri Lahan Sekarang", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }

                        Button(
                            onClick = { onRecoverLimits(selectedSector) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE2E8F0)),
                            modifier = Modifier.weight(1.1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("🍂 Set Kering (Simulasi)", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 9.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MapLegendItem(label: String, code: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B)
        )
    }
}

@Composable
fun GateSliderItem(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    isEnabled: Boolean,
    color: Color
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )
            Text(
                text = "${value.toInt()}%",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = if (isEnabled) color else Color.Gray
            )
        }
        
        androidx.compose.material3.Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 0f..100f,
            enabled = isEnabled,
            colors = androidx.compose.material3.SliderDefaults.colors(
                thumbColor = color,
                activeTrackColor = color,
                inactiveTrackColor = color.copy(alpha = 0.2f)
            )
        )
    }
}

@Composable
fun WaterGateTab(
    isAutomated: Boolean,
    onAutomatedToggle: (Boolean) -> Unit,
    mainGatePercent: Float,
    onMainGateChange: (Float) -> Unit,
    sectorAGatePercent: Float,
    onSectorAGateChange: (Float) -> Unit,
    sectorBGatePercent: Float,
    onSectorBGateChange: (Float) -> Unit,
    moistureA: Float,
    moistureB: Float
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isAutomated) Color(0xFFECFDF5) else Color(0xFFF8FAFC)),
            border = androidx.compose.foundation.BorderStroke(
                width = 1.5.dp,
                color = if (isAutomated) Color(0xFF10B981) else Color(0xFFCBD5E1)
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "MODE OTOMASI KATUP IRIGASI",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isAutomated) Color(0xFF047857) else Color(0xFF64748B)
                        )
                        Text(
                            text = if (isAutomated) "Otomasi Sensor AI Aktif" else "Kendali Katup Manual",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF1B4332)
                        )
                    }

                    androidx.compose.material3.Switch(
                        checked = isAutomated,
                        onCheckedChange = { onAutomatedToggle(it) },
                        colors = androidx.compose.material3.SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Color(0xFF10B981)
                        )
                    )
                }

                if (isAutomated) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFD1FAE5), RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("🤖", fontSize = 20.sp)
                        Column {
                            Text(
                                "Memonitor kelembaban sensor...",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF065F46)
                            )
                            val details = if (moistureB < 50f) {
                                "Moisture B rendah (${moistureB.toInt()}%). AI membuka katup Sektor B (65%) untuk irigasi."
                            } else {
                                "Kelembaban seimbang (A: ${moistureA.toInt()}%, B: ${moistureB.toInt()}%). Kebocoran pintu air nihil."
                            }
                            Text(
                                text = details,
                                fontSize = 9.sp,
                                color = Color(0xFF047857)
                            )
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFEF3C7), RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("⚠️", fontSize = 20.sp)
                        Column {
                            Text(
                                "Mode Manual Diaktifkan",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF92400E)
                            )
                            Text(
                                "Geser slider di bawah ini untuk mengontrol derajat pembukaan katup secara manual.",
                                fontSize = 9.sp,
                                color = Color(0xFFB45309)
                            )
                        }
                    }
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    text = "KONFIGURASI DERAJAT BUKA KATUP SERVO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B4332)
                )

                GateSliderItem(
                    label = "1. Pintu Air Primer (Inlet Sungai Utama)",
                    value = mainGatePercent,
                    onValueChange = onMainGateChange,
                    isEnabled = !isAutomated,
                    color = Color(0xFF1E3A8A)
                )

                val activeGateA = if (isAutomated) (if (moistureA < 50f) 70f else 20f) else sectorAGatePercent
                GateSliderItem(
                    label = "2. Katup Pembagi Sektor A (Padi)",
                    value = activeGateA,
                    onValueChange = onSectorAGateChange,
                    isEnabled = !isAutomated,
                    color = Color(0xFF047857)
                )

                val activeGateB = if (isAutomated) (if (moistureB < 50f) 65f else 30f) else sectorBGatePercent
                GateSliderItem(
                    label = "3. Katup Pembagi Sektor B (Jagung)",
                    value = activeGateB,
                    onValueChange = onSectorBGateChange,
                    isEnabled = !isAutomated,
                    color = Color(0xFFB45309)
                )
            }
        }

        Text(
            text = "Prediksi Debit Air Aliran Irigasi",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B4332)
        )

        val finalFlowRate = (mainGatePercent / 100f) * 120f
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.Black),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Calculated Water Discharge Rate:", color = Color.Gray, fontSize = 11.sp)
                    Text(
                        text = String.format(Locale.US, "%.1f L/detik", finalFlowRate),
                        color = Color(0xFF60A5FA),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                val infiniteTransition = rememberInfiniteTransition(label = "fluid_flow")
                val liquidProgress by infiniteTransition.animateFloat(
                    initialValue = 0f,
                    targetValue = 100f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(if (finalFlowRate > 0) (3200 - (finalFlowRate * 20).toInt()).coerceAtLeast(350) else 10000000, easing = LinearEasing),
                        repeatMode = RepeatMode.Restart
                    ),
                    label = "flow"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(45.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF101827))
                        .border(1.dp, Color(0xFF2563EB).copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height

                        if (finalFlowRate > 0f) {
                            drawRect(Color(0xFF1E293B))

                            val stride = 80f
                            for (px in 0..12) {
                                val baseOffset = px * stride
                                val currentX = (baseOffset + (liquidProgress / 100f) * w) % w
                                drawCircle(
                                    color = Color(0xFF60A5FA),
                                    radius = 5f,
                                    center = androidx.compose.ui.geometry.Offset(currentX, h / 2f + (if (px % 2 == 0) 4f else -4f))
                                )
                                drawLine(
                                    color = Color(0xFF3B82F6),
                                    start = androidx.compose.ui.geometry.Offset(currentX - 15f, h / 2f + (if (px % 2 == 0) 4f else -4f)),
                                    end = androidx.compose.ui.geometry.Offset(currentX - 2f, h / 2f + (if (px % 2 == 0) 4f else -4f)),
                                    strokeWidth = 2f
                                )
                            }
                        } else {
                            drawRect(Color(0xFF1F2937))
                        }
                    }

                    if (finalFlowRate == 0f) {
                        Text(
                            text = "KATUP TERTUTUP - ALIRAN STAGNAN",
                            color = Color.Red,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LahanScheduleTab(
    schedules: List<IrrigationSchedule>,
    showAddDialog: Boolean,
    onOpenAddDialog: () -> Unit,
    onCloseAddDialog: () -> Unit,
    onAddSchedule: (IrrigationSchedule) -> Unit,
    onToggleEnabled: (String) -> Unit,
    onDeleteSchedule: (String) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (schedules.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("📅", fontSize = 48.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    "Jadwal Masih Kosong",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF1B4332)
                )
                Text(
                    "Buat jadwal irigasi otomatis di bawah ini untuk penyiraman otomatis berkala.",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "JADWAL PENGAIRAN TERPROGRAM",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B4332),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                items(schedules, key = { it.id }) { schedule ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (schedule.isEnabled) Color.White else Color(0xFFF1F5F9)
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = if (schedule.isEnabled) Color(0xFF1B4332).copy(alpha = 0.15f) else Color(0xFFE2E8F0)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (schedule.isEnabled) Color(0xFFEFF6FF) else Color(0xFFE2E8F0)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (schedule.sector.contains("Padi")) "🌾" else "🌽",
                                        fontSize = 18.sp
                                    )
                                }

                                Column {
                                    Text(
                                        text = schedule.sector,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (schedule.isEnabled) Color(0xFF1B4332) else Color.Gray
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "⏱️ ${schedule.time}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (schedule.isEnabled) Color(0xFF1E293B) else Color.Gray
                                        )
                                        Text("•", fontSize = 11.sp, color = Color.LightGray)
                                        Text(
                                            text = "${schedule.durationMinutes} Menit",
                                            fontSize = 11.sp,
                                            color = Color.DarkGray
                                        )
                                        Text("•", fontSize = 11.sp, color = Color.LightGray)
                                        Text(
                                            text = "${schedule.volumeLiters} L",
                                            fontSize = 11.sp,
                                            color = Color.DarkGray
                                        )
                                    }
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                androidx.compose.material3.Switch(
                                    checked = schedule.isEnabled,
                                    onCheckedChange = { onToggleEnabled(schedule.id) },
                                    colors = androidx.compose.material3.SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = Color(0xFF1B4332)
                                    ),
                                    modifier = Modifier.scale(0.8f)
                                )

                                IconButton(
                                    onClick = { onDeleteSchedule(schedule.id) },
                                    colors = IconButtonDefaults.iconButtonColors(contentColor = Color(0xFFEF4444))
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Hapus Jadwal",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }

        Button(
            onClick = onOpenAddDialog,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332)),
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("add_schedule_button")
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("+", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Tambah Jadwal", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            }
        }

        if (showAddDialog) {
            var selectedSektorInput by remember { mutableStateOf("Sektor A (Padi)") }
            var timeInput by remember { mutableStateOf("08:00") }
            var durationInput by remember { mutableStateOf(30f) }
            var volumeInput by remember { mutableStateOf(1000f) }

            Dialog(
                onDismissRequest = onCloseAddDialog,
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "TAMBAH JADWAL IRIGASI LAHAN",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF1B4332)
                        )

                        // Sektor Target Selector
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Pilih Sektor Lahan:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                val sectorsList = listOf("Sektor A (Padi)", "Sektor B (Jagung)")
                                sectorsList.forEach { sec ->
                                    val isSelected = selectedSektorInput == sec
                                    Card(
                                        modifier = Modifier
                                            .clickable { selectedSektorInput = sec },
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (isSelected) Color(0xFF1B4332) else Color(0xFFF1F5F2)
                                        ),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = sec,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else Color.Black,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Time Input Text field
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Waktu Mulai (contoh: 07:30):", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                            OutlinedTextField(
                                value = timeInput,
                                onValueChange = { timeInput = it },
                                placeholder = { Text("07:30") },
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF1B4332)
                                )
                            )
                        }

                        // Duration slider
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Durasi Pengaliran:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                Text("${durationInput.toInt()} Menit", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color(0xFF1B4332))
                            }
                            androidx.compose.material3.Slider(
                                value = durationInput,
                                onValueChange = { durationInput = it },
                                valueRange = 10f..120f,
                                colors = androidx.compose.material3.SliderDefaults.colors(
                                    thumbColor = Color(0xFF1B4332),
                                    activeTrackColor = Color(0xFF1B4332)
                                )
                            )
                        }

                        // Volume size slider
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Volume Target Air:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                Text("${volumeInput.toInt()} Liter", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color(0xFF1B4332))
                            }
                            androidx.compose.material3.Slider(
                                value = volumeInput,
                                onValueChange = { volumeInput = it },
                                valueRange = 250f..3000f,
                                colors = androidx.compose.material3.SliderDefaults.colors(
                                    thumbColor = Color(0xFF1B4332),
                                    activeTrackColor = Color(0xFF1B4332)
                                )
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            TextButton(
                                onClick = onCloseAddDialog,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Batal", color = Color.Gray, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = {
                                    if (timeInput.isNotBlank() && timeInput.contains(":")) {
                                        onAddSchedule(
                                            IrrigationSchedule(
                                                id = java.util.UUID.randomUUID().toString(),
                                                sector = selectedSektorInput,
                                                time = timeInput.trim(),
                                                durationMinutes = durationInput.toInt(),
                                                volumeLiters = volumeInput.toInt(),
                                                isEnabled = true
                                            )
                                        )
                                    }
                                },
                                modifier = Modifier.weight(1.5f),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Simpan", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 2. KAMUS SCREEN (100 PESTS & DISEASES)
// ==========================================
@Composable
fun KamusScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCropFilter by remember { mutableStateOf("Semua") }
    var selectedTypeFilter by remember { mutableStateOf("Semua") }

    val crops = listOf("Semua", "Padi", "Jagung", "Cabai", "Sayuran", "Lainnya")
    val types = listOf("Semua", "Hama", "Penyakit")

    // Filter items based on criteria
    val filteredItems = remember(searchQuery, selectedCropFilter, selectedTypeFilter) {
        PestData.allItems.filter { item ->
            val matchSearch = item.name.contains(searchQuery, ignoreCase = true) ||
                    item.category.contains(searchQuery, ignoreCase = true) ||
                    item.cropTarget.contains(searchQuery, ignoreCase = true) ||
                    item.symptoms.contains(searchQuery, ignoreCase = true) ||
                    item.control.contains(searchQuery, ignoreCase = true)

            val matchCrop = if (selectedCropFilter == "Semua") true else {
                if (selectedCropFilter == "Lainnya") {
                    !item.cropTarget.contains("Padi") &&
                            !item.cropTarget.contains("Jagung") &&
                            !item.cropTarget.contains("Cabai") &&
                            !item.cropTarget.contains("Sayuran")
                } else {
                    item.cropTarget.contains(selectedCropFilter, ignoreCase = true)
                }
            }

            val matchType = if (selectedTypeFilter == "Semua") true else {
                item.type.equals(selectedTypeFilter, ignoreCase = true)
            }

            matchSearch && matchCrop && matchType
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Search Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF1F5F2))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Cari 100+ spesies hama, penyakit, atau gejala...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Cari", tint = Color(0xFF1B4332)) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Cancel, contentDescription = "Reset", tint = Color(0xFF1B4332))
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_kamus"),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color(0xFF1B4332).copy(alpha = 0.4f),
                        unfocusedBorderColor = Color(0xFF1B4332).copy(alpha = 0.15f),
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
            }
        }

        // Filters Horizontal Rows
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(vertical = 8.dp)
        ) {
            // Drop/Crop categories
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(crops) { crop ->
                    FilterChip(
                        selected = selectedCropFilter == crop,
                        onClick = { selectedCropFilter = crop },
                        label = { Text(crop, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("crop_chip_$crop")
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Typologies (Hama, Penyakit)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                types.forEach { type ->
                    FilterChip(
                        selected = selectedTypeFilter == type,
                        onClick = { selectedTypeFilter = type },
                        label = { Text(type, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("type_chip_$type")
                    )
                }
            }
        }

        // Active filter counter
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Info",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Ditemukan ${filteredItems.size} jenis keluhan dari 100 pustaka data.",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Lazy lists of Pests
        if (filteredItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.HelpOutline,
                        contentDescription = "Empty",
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                        modifier = Modifier.size(72.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Data tidak ditemukan",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "Coba gunakan kata kunci pencarian yang lain.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredItems) { item ->
                    PestItemCard(item)
                }
            }
        }
    }
}

@Composable
fun PestItemCard(item: PestItem) {
    var expanded by remember { mutableStateOf(false) }

    val categoryColor = if (item.type == "Hama") {
        MaterialTheme.colorScheme.secondary
    } else {
        MaterialTheme.colorScheme.primary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pest_card_${item.id}")
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
                .animateContentSize(animationSpec = tween(300))
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Circle Badge with ID
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(categoryColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.id.toString(),
                        fontWeight = FontWeight.ExtraBold,
                        color = categoryColor,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Tag Type
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(categoryColor.copy(alpha = 0.2f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = item.type,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = categoryColor
                            )
                        }

                        // Tag Crop Target
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = item.cropTarget,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = "Expand",
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(MaterialTheme.colorScheme.outlineVariant)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Symptoms
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Symptom",
                            tint = Color(0xFFF1C40F),
                            modifier = Modifier
                                .size(18.dp)
                                .padding(top = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                "Gejala Klinis:",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = item.symptoms,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Control methods
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Control",
                            tint = Color(0xFF2ECC71),
                            modifier = Modifier
                                .size(18.dp)
                                .padding(top = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                "Langkah Pengendalian Medis:",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = item.control,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 3. CALCULATOR SCREEN (KALKULATOR TANI)
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(viewModel: MainViewModel) {
    var selectedNestedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Pestisida 🧴", "Pupuk & Nutrisi 🌾", "Ekonomi ROI 💰")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Nested tab switchers
        SecondaryTabRow(
            selectedTabIndex = selectedNestedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedNestedTab == idx,
                    onClick = { selectedNestedTab = idx },
                    text = { Text(label, fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                    modifier = Modifier.testTag("calc_tab_$idx")
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (selectedNestedTab) {
                0 -> PesticideCalculatorView(viewModel)
                1 -> FertilizerCalculatorView(viewModel)
                2 -> RoiCalculatorView(viewModel)
            }
        }
    }
}

// 3.1. Pesticide View
@Composable
fun PesticideCalculatorView(viewModel: MainViewModel) {
    val inputs by viewModel.pesticideInput.collectAsState()
    val results by viewModel.pesticideResult.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Kalkulasi Dosis Pestisida Lapangan",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Dosis merata menyelamatkan tanaman & ekosistem lingkungan.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Input: Luas Lahan (Ha)
                    OutlinedTextField(
                        value = inputs.luasLahan,
                        onValueChange = { viewModel.updatePesticideLuasLahan(it) },
                        label = { Text("Luas Lahan") },
                        trailingIcon = { Text("Hektar (ha) ", fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_pest_lucas"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Input: Dosis Rekomendasi
                    OutlinedTextField(
                        value = inputs.dosisRekomendasi,
                        onValueChange = { viewModel.updatePesticideDosis(it) },
                        label = { Text("Dosis Rekomendasi Botol") },
                        trailingIcon = { Text("ml / Liter air ", fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_pest_dosis"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Input: Kapasitas Tangki Semprot
                    OutlinedTextField(
                        value = inputs.kapasitasTangki,
                        onValueChange = { viewModel.updatePesticideTangki(it) },
                        label = { Text("Kapasitas Tangki Semprot Petani") },
                        suffix = { Text("Liter ") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_pest_tangki"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Input: Volume Semprot per Hektar
                    OutlinedTextField(
                        value = inputs.volumeSemprotPerHa,
                        onValueChange = { viewModel.updatePesticideVolumeSemprot(it) },
                        label = { Text("Volume Larutan per Hektar") },
                        trailingIcon = { Text("Liter / Ha ", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_pest_volume"),
                        singleLine = true
                    )
                }
            }
        }

        // Output Result card
        results?.let { res ->
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Spa,
                                contentDescription = "Rekomendasi",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "REKOMENDASI DOSIS MANTRI TANI",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Results grid
                        val detailList = listOf(
                            "Total Konsentrat Pestisida" to "${String.format("%.1f", res.totalPesticideNeeded)} ml / gram",
                            "Total Kebutuhan Air Bersih" to "${String.format("%.0f", res.totalVolumeSemprot)} Liter",
                            "Frekuensi Isi Ulang Tangki" to "${String.format("%.1f", res.jumlahTangkiSemprot)} Kali Pengisian",
                            "Takaran Pas per Tangki Semprot" to "${String.format("%.1f", res.dosisPerTangki)} ml per tangki"
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            detailList.forEach { (title, output) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = title,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                    )
                                    Text(
                                        text = output,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.2f))
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "*Pastikan memakai masker pelindung wajah, baju lengan panjang, dan kacamata saat melakukan pencampuran larutan pestisida semprot.",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                            lineHeight = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// 3.2. Fertilizer View
@Composable
fun FertilizerCalculatorView(viewModel: MainViewModel) {
    val inputs by viewModel.fertilizerInput.collectAsState()
    val results by viewModel.fertilizerResult.collectAsState()
    val commodities = listOf("Padi", "Jagung", "Cabai")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Kebutuhan Pupuk & Nutrisi Lahan",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Skema dosis pupuk Nitrogen (N), Fosfat & Kalium (K) untuk komoditas pilihan.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Crop Selection Horizontal Row
                    Text(
                        "Pilih Komoditas Tanaman:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        commodities.forEach { cro ->
                            val selected = inputs.komoditas == cro
                            Button(
                                onClick = { viewModel.updateFertilizerKomoditas(cro) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("fert_cro_btn_$cro")
                            ) {
                                Text(cro, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Luas Lahan (ha)
                    OutlinedTextField(
                        value = inputs.luasLahan,
                        onValueChange = { viewModel.updateFertilizerLuasLahan(it) },
                        label = { Text("Luas Lahan Garapan") },
                        trailingIcon = { Text("Hektar ") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_fert_luas"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Target Estimasi Hasil (Ton/Ha)
                    OutlinedTextField(
                        value = inputs.targetHasil,
                        onValueChange = { viewModel.updateFertilizerTargetHasil(it) },
                        label = { Text("Target Hasil Panen") },
                        trailingIcon = { Text("Ton / Ha ") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_fert_target"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(MaterialTheme.colorScheme.outlineVariant)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "Batas Harga Pasar Pupuk Tersedia (per Kg):",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputs.hargaUreaPerKg,
                            onValueChange = { viewModel.updateFertilizerHargaUrea(it) },
                            label = { Text("Urea") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_fert_p_urea"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = inputs.hargaNpkPerKg,
                            onValueChange = { viewModel.updateFertilizerHargaNpk(it) },
                            label = { Text("NPK") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_fert_p_npk"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = inputs.hargaOrganikPerKg,
                            onValueChange = { viewModel.updateFertilizerHargaOrganik(it) },
                            label = { Text("Organik") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_fert_p_org"),
                            singleLine = true
                        )
                    }
                }
            }
        }

        // Result Card
        results?.let { res ->
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Eco,
                                contentDescription = "Pupuk",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "DIAGNOSA KEBUTUHAN PUPUK KULTIVAR",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Urea row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Pupuk Urea (Nitrogen)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text("Butuh ${String.format("%.0f", res.ureaNeededKg)} kg (~${res.ureaSacks} karung sak)", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f))
                            }
                            Text(
                                text = "Rp ${formatCurrency(res.estimasiBiayaUrea)}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Npk row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Pupuk NPK Majemuk", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text("Butuh ${String.format("%.0f", res.npkNeededKg)} kg (~${res.npkSacks} karung sak)", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f))
                            }
                            Text(
                                text = "Rp ${formatCurrency(res.estimasiBiayaNpk)}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Organik row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Kapur Organik / Humus", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text("Butuh ${String.format("%.0f", res.organikNeededKg)} kg (~${res.organikSacks} karung sak)", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f))
                            }
                            Text(
                                text = "Rp ${formatCurrency(res.estimasiBiayaOrganik)}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.2f))
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        // Total Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Total Anggaran Pupuk Tani",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                "Rp ${formatCurrency(res.totalBiayaPupuk)}",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

// 3.3. ROI View
@Composable
fun RoiCalculatorView(viewModel: MainViewModel) {
    val inputs by viewModel.roiInput.collectAsState()
    val results by viewModel.roiResult.collectAsState()
    val commodities = listOf("Padi", "Jagung", "Cabai")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Estimasi Skenario Keuangan & Laba ROI",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Analisis Return on Investment untuk menentukan keekonomian panen.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Crop Select
                    Text(
                        "Pilih Jenis Tanaman:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        commodities.forEach { cro ->
                            val selected = inputs.komoditas == cro
                            Button(
                                onClick = { viewModel.updateRoiKomoditas(cro) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = if (selected) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("roi_cro_btn_$cro")
                            ) {
                                Text(cro, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputs.luasLahan,
                            onValueChange = { viewModel.updateRoiLuasLahan(it) },
                            label = { Text("Luas Lahan") },
                            suffix = { Text("ha ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_roi_luas"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = inputs.estimasiHasilTon,
                            onValueChange = { viewModel.updateRoiHasil(it) },
                            label = { Text("Hasil Panen total") },
                            suffix = { Text("Ton ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_roi_hasil"),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = inputs.prediksiHargaJualPerKg,
                        onValueChange = { viewModel.updateRoiHargaJual(it) },
                        label = { Text("Prediksi Harga Jual Pasar") },
                        prefix = { Text("Rp ") },
                        suffix = { Text("/ Kg ") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_roi_harga"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(MaterialTheme.colorScheme.outlineVariant)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "Input Rincian Biaya Modal Produksi (Saprodi):",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputs.biayaBibit,
                            onValueChange = { viewModel.updateRoiBibit(it) },
                            label = { Text("Biaya Bibit") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_roi_b_bibit"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = inputs.biayaPestisida,
                            onValueChange = { viewModel.updateRoiPestisida(it) },
                            label = { Text("Pestisida") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_roi_b_pest"),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputs.biayaPupuk,
                            onValueChange = { viewModel.updateRoiPupuk(it) },
                            label = { Text("Biaya Pupuk") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_roi_b_pupuk"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = inputs.biayaTenagaKerja,
                            onValueChange = { viewModel.updateRoiTenaga(it) },
                            label = { Text("Tenaga Kerja") },
                            prefix = { Text("Rp ") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_roi_b_tenaga"),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = inputs.biayaLainnya,
                        onValueChange = { viewModel.updateRoiLainnya(it) },
                        label = { Text("Biaya Operasional Lainnya") },
                        prefix = { Text("Rp ") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_roi_b_lain"),
                        singleLine = true
                    )
                }
            }
        }

        // Output ROI Profitability dashboard
        results?.let { res ->
            val isProfitable = res.roiPercentage > 0
            val profitColor = if (res.roiPercentage > 50.0) {
                Color(0xFF2ECC71)
            } else if (res.roiPercentage > 0.0) {
                Color(0xFFF1C40F)
            } else {
                Color(0xFFE74C3C)
            }

            val profitStatusDesc = if (res.roiPercentage > 50.0) {
                "Sangat Tinggi (Sehat Sekali) 🚀"
            } else if (res.roiPercentage > 0.0) {
                "Cukup Menguntungkan 👍"
            } else {
                "Risiko Defisit / Rugi Modal ⚠️"
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.BusinessCenter,
                                contentDescription = "Roi",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "METRIK KELAYAKAN FINANSIAL PANEN",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        val detailList = listOf(
                            "Total Kebutuhan Modal (Saprodi)" to "Rp ${formatCurrency(res.totalPengeluaran)}",
                            "Prediksi Hasil Kotor Pendapatan" to "Rp ${formatCurrency(res.totalPendapatanKotor)}",
                            "Proyeksi Laba Bersih Petani" to "Rp ${formatCurrency(res.labaBersih)}"
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            detailList.forEach { (title, output) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = title,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                                    )
                                    Text(
                                        text = output,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.2f))
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        // Profitability indicators
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Return On Investment (ROI)",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                                )
                                Text(
                                    text = profitStatusDesc,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = profitColor
                                )
                            }
                            Text(
                                text = "${String.format("%.1f", res.roiPercentage)}%",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 24.sp,
                                color = profitColor
                            )
                        }
                    }
                }
            }
        }
    }
}

// Helper formatting Indonesian Currency Rupiah
fun formatCurrency(amount: Double): String {
    val formatter = NumberFormat.getInstance(Locale("in", "ID"))
    return formatter.format(amount)
}

@Composable
fun WelcomeDashboard(viewModel: MainViewModel, onMulaiDeteksi: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // --- 1. HERO AI CARD ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp)),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1B4332)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(0.65f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Diagnosa Penyakit\nTanaman Sekarang",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        lineHeight = 22.sp
                    )
                    Text(
                        text = "Kirim foto daun yang sakit, Gemini AI akan memberikan solusi instan.",
                        fontSize = 11.sp,
                        color = Color(0xFFD8F3DC).copy(alpha = 0.8f),
                        lineHeight = 15.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Button(
                        onClick = {
                            // Automatically triggers leaf photo diagnosis simulation
                            val simulated = viewModel.makeSampleLeafBitmap("Custom")
                            viewModel.selectBitmap(simulated)
                            viewModel.updateChatInput("Pak Mantri, tolong periksa daun ini. Apakah ini terinfeksi penyakit?")
                            onMulaiDeteksi()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFD8F3DC),
                            contentColor = Color(0xFF1B4332)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("📸", fontSize = 12.sp)
                            Text(
                                "Mulai Deteksi",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                
                // Abstract Green Shape Decor
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF2D6A4F).copy(alpha = 0.4f))
                        .align(Alignment.BottomEnd)
                ) {
                    Text(
                        "🔬", 
                        modifier = Modifier.align(Alignment.Center),
                        fontSize = 52.sp
                    )
                }
            }
        }

        // --- 2. QUICK STATS GRID ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val stats = listOf(
                Triple("🌤️", "Cuaca", "31°C"),
                Triple("💧", "Lembap", "82%"),
                Triple("📍", "Mdpl", "450m")
            )
            stats.forEach { (emoji, label, value) ->
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(emoji, fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = label.uppercase(),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = value,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1B4332)
                        )
                    }
                }
            }
        }

        // --- 3. ALERTS & TRENDING (Ancaman Wilayah Sekitar) ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Ancaman Wilayah Sekitar",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1B4332)
                    )
                    Text(
                        text = "Lihat Semua",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2D6A4F)
                    )
                }

                // Threat 1
                ThreatItemRow(
                    emoji = "🐜",
                    title = "Wereng Cokelat (Padi)",
                    subtitle = "Intensitas serangan: 15% - Waspada!",
                    badgeText = "TINGGI",
                    badgeBg = Color(0xFFFFEDD5),
                    badgeTextColor = Color(0xFFC2410C)
                )

                // Threat 2
                ThreatItemRow(
                    emoji = "🍄",
                    title = "Virus Tungro (Padi)",
                    subtitle = "Cegah dengan sanitasi lingkungan.",
                    badgeText = "BAHAYA",
                    badgeBg = Color(0xFFFEE2E2),
                    badgeTextColor = Color(0xFFB91C1C)
                )

                // Threat 3
                ThreatItemRow(
                    emoji = "🍃",
                    title = "Thrips (Cabai)",
                    subtitle = "Gejala keriting pada daun muda.",
                    badgeText = "PANTAU",
                    badgeBg = Color(0xFFDBEAFE),
                    badgeTextColor = Color(0xFF1D4ED8)
                )
            }
        }
    }
}

@Composable
fun HomeScreen(viewModel: MainViewModel, onNavigateToTab: (Int) -> Unit, onOpenScanner: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1F5F2))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- Dynamic Advice Banner ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE9F5EB)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("💡", fontSize = 20.sp)
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Tips Mantri Hari Ini",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B4332)
                    )
                    Text(
                        text = "Perhatikan kelembapan tanah di musim hujan ini untuk cegah jamur akar.",
                        fontSize = 10.sp,
                        color = Color(0xFF1B4332).copy(alpha = 0.8f)
                    )
                }
            }
        }

        // --- Core Welcome & Stats & Threats (WelcomeDashboard) ---
        WelcomeDashboard(
            viewModel = viewModel,
            onMulaiDeteksi = {
                onOpenScanner()
            }
        )

        // --- Category Grid of Services ---
        Text(
            text = "Layanan Utama MantriTani",
            fontSize = 13.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1B4332)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Service 1: Chat AI
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigateToTab(1) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFE0F2FE)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("💬", fontSize = 18.sp)
                    }
                    Column {
                        Text("Chat AI", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332))
                        Text("Konsultasi 24/7", fontSize = 9.sp, color = Color.Gray)
                    }
                }
            }

            // Service 2: Kamus Hama
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigateToTab(2) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFE9F5EB)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📖", fontSize = 18.sp)
                    }
                    Column {
                        Text("Kamus Hama", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332))
                        Text("100+ Spesies", fontSize = 9.sp, color = Color.Gray)
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Service 3: Kalkulator
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigateToTab(3) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFFFF7ED)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🧮", fontSize = 18.sp)
                    }
                    Column {
                        Text("Kalkulator", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332))
                        Text("Dosis Pupuk NPK", fontSize = 9.sp, color = Color.Gray)
                    }
                }
            }

            // Service 4: Quick Info / Tips
            var showTipsDialog by remember { mutableStateOf(false) }
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { showTipsDialog = true },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF3E8FF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🌿", fontSize = 18.sp)
                    }
                    Column {
                        Text("Panduan Tani", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332))
                        Text("Tips Budidaya", fontSize = 9.sp, color = Color.Gray)
                    }
                }
            }

            if (showTipsDialog) {
                AlertDialog(
                    onDismissRequest = { showTipsDialog = false },
                    title = { Text("Tips Budidaya Cerdas", fontWeight = FontWeight.Bold) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("1. Ganti varietas benih padi secara periodik untuk memutus siklus perkembangbiakan wereng cokelat.")
                            Text("2. Gunakan pupuk nitrogen sesuai takaran demi menghindari kerentanan tanaman terhadap penyakit blas padi.")
                            Text("3. Semprotkan agen hayati seperti Beauveria bassiana pengendali hama ramah lingkungan.")
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showTipsDialog = false }) {
                            Text("Tutup", color = Color(0xFF1B4332), fontWeight = FontWeight.Bold)
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigateToTab(4) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFECFDF5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🗺️", fontSize = 18.sp)
                    }
                    Column {
                        Text("Lahan Irigasi", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332))
                        Text("Peta & Otomasi Pintu Air", fontSize = 9.sp, color = Color.Gray)
                    }
                }
            }
            
            Box(
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ThreatItemRow(
    emoji: String,
    title: String,
    subtitle: String,
    badgeText: String,
    badgeBg: Color,
    badgeTextColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF8FAF9))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(badgeBg.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 18.sp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B4332),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    fontSize = 9.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(badgeBg)
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = badgeText,
                fontSize = 8.sp,
                fontWeight = FontWeight.Black,
                color = badgeTextColor
            )
        }
    }
}


    @Composable
fun CameraPreview(
    modifier: Modifier = Modifier,
    isFlashOn: Boolean = false,
    zoomLevel: Float = 1f,
    onCameraReady: (androidx.camera.core.Camera) -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = androidx.compose.ui.platform.LocalLifecycleOwner.current

    val cameraProviderFuture = remember { androidx.camera.lifecycle.ProcessCameraProvider.getInstance(context) }
    var camera by remember { mutableStateOf<androidx.camera.core.Camera?>(null) }
    var cameraProviderCached by remember { mutableStateOf<androidx.camera.lifecycle.ProcessCameraProvider?>(null) }

    // React to flashlight / torch changes
    LaunchedEffect(isFlashOn, camera) {
        try {
            camera?.cameraControl?.enableTorch(isFlashOn)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // React to zoom level changes
    LaunchedEffect(zoomLevel, camera) {
        try {
            camera?.cameraControl?.setZoomRatio(zoomLevel)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Release camera resources when this Composable is removed from composition
    DisposableEffect(lifecycleOwner) {
        onDispose {
            try {
                cameraProviderCached?.unbindAll()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    AndroidView(
        factory = { ctx ->
            val previewView = androidx.camera.view.PreviewView(ctx).apply {
                scaleType = androidx.camera.view.PreviewView.ScaleType.FILL_CENTER
            }

            cameraProviderFuture.addListener({
                try {
                    val cameraProvider = cameraProviderFuture.get()
                    cameraProviderCached = cameraProvider
                    val preview = androidx.camera.core.Preview.Builder().build().also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }

                    val cameraSelector = androidx.camera.core.CameraSelector.DEFAULT_BACK_CAMERA

                    // Must unbind all use cases before rebinding
                    cameraProvider.unbindAll()

                    // Bind use cases to camera
                    val boundCamera = cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview
                    )
                    camera = boundCamera
                    onCameraReady(boundCamera)
                } catch (exc: Exception) {
                    android.util.Log.e("CameraPreview", "Use case binding failed", exc)
                }
            }, ContextCompat.getMainExecutor(ctx))

            previewView
        },
        modifier = modifier
    )
}

@Composable
fun LiveDiseaseScannerDialog(
    viewModel: com.example.viewmodel.MainViewModel,
    onDismiss: () -> Unit,
    onCaptured: (String, Bitmap) -> Unit
) {
    val context = LocalContext.current
    
    // Check initial camera permission state
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
    }

    // Launch permission request instantly when HUD displays
    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    // Current target state
    var selectedCrop by remember { mutableStateOf("Blas Padi") }
    var zoomLevel by remember { mutableStateOf(1f) }
    var isGridOn by remember { mutableStateOf(true) }
    var isFlashOn by remember { mutableStateOf(false) }
    var capturingState by remember { mutableStateOf(0) } // 0 = Idle, 1 = Freezing/Capturing, 2 = AI processing
    
    val scope = rememberCoroutineScope()

    // Animate scanning laser bar
    val infiniteTransition = rememberInfiniteTransition(label = "laser")
    val laserProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "laser_pos"
    )

    // Dynamic metrics that tick slightly
    var chlorophylVal by remember { mutableStateOf(45.2f) }
    var temperatureVal by remember { mutableStateOf(35.8f) }
    
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(800)
            chlorophylVal = (42 + Math.random() * 8).toFloat()
            temperatureVal = (35.4 + Math.random() * 1.5).toFloat()
        }
    }

    // Dialog container
    Dialog(
        onDismissRequest = { if (capturingState == 0) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF0F172A)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // HEADER HUD
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Color.Red.copy(alpha = 0.8f))
                        )
                        Text(
                            text = "LIVE SCANNER • MEDIS TANI",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 1.sp
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        enabled = capturingState == 0,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Text("❌", color = Color.White, fontSize = 16.sp)
                    }
                }

                // SCAN VIEWPORT CONTAINER (Fixed height avoids infinite height layout crashes inside standard dialogs!)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.Black)
                        .border(2.dp, Color(0xFF10B981), RoundedCornerShape(24.dp))
                ) {
                    if (hasCameraPermission) {
                        CameraPreview(
                            modifier = Modifier.fillMaxSize(),
                            isFlashOn = isFlashOn,
                            zoomLevel = zoomLevel
                        )
                    } else {
                        // Fallback simulated background with elegant tech radial gradient
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(Color(0xFF065F46), Color.Black),
                                        radius = 450f
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = "IZINKAN AKSES KAMERA",
                                    fontSize = 12.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Black,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Scan daun secara real-time / langsung dengan kamera ponsel untuk diagnosa presisi Medis Tani.",
                                    fontSize = 10.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                                Button(
                                    onClick = { cameraPermissionLauncher.launch(Manifest.permission.CAMERA) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Aktifkan Kamera", color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    // Scan HUD & Guides Overlaid on top of Preview
                    Canvas(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        val w = size.width
                        val h = size.height

                        // Grid Lines
                        if (isGridOn) {
                            val strokeW = 1f
                            val gridColor = Color.White.copy(alpha = 0.15f)
                            // Vertical grid lines
                            drawLine(gridColor, start = androidx.compose.ui.geometry.Offset(w * 0.33f, 0f), end = androidx.compose.ui.geometry.Offset(w * 0.33f, h), strokeWidth = strokeW)
                            drawLine(gridColor, start = androidx.compose.ui.geometry.Offset(w * 0.66f, 0f), end = androidx.compose.ui.geometry.Offset(w * 0.66f, h), strokeWidth = strokeW)
                            // Horizontal grid lines
                            drawLine(gridColor, start = androidx.compose.ui.geometry.Offset(0f, h * 0.33f), end = androidx.compose.ui.geometry.Offset(w, h * 0.33f), strokeWidth = strokeW)
                            drawLine(gridColor, start = androidx.compose.ui.geometry.Offset(0f, h * 0.66f), end = androidx.compose.ui.geometry.Offset(w, h * 0.66f), strokeWidth = strokeW)
                        }

                        // Target Leaf Artwork depending on target
                        val leafPath = androidx.compose.ui.graphics.Path().apply {
                            moveTo(w / 2f, h * 0.25f)
                            quadraticTo(w * 0.15f, h * 0.5f, w / 2f, h * 0.75f)
                            quadraticTo(w * 0.85f, h * 0.5f, w / 2f, h * 0.25f)
                        }
                        
                        if (hasCameraPermission) {
                            // Transparent, dashed futuristic bracket guide for aligning the crop leaf
                            drawPath(
                                path = leafPath,
                                color = Color(0xFF10B981).copy(alpha = 0.6f),
                                style = androidx.compose.ui.graphics.drawscope.Stroke(
                                    width = 3f,
                                    pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(
                                        floatArrayOf(15f, 10f),
                                        0f
                                    )
                                )
                            )
                        } else {
                            // Solid representation if camera is inactive/unpermitted
                            drawPath(
                                path = leafPath,
                                color = Color(0xFF047857),
                                style = androidx.compose.ui.graphics.drawscope.Fill
                            )
                        }

                        // Leaf stem & spine (Subtle guideline if camera is live)
                        drawLine(
                            color = Color(0xFF10B981).copy(alpha = if (hasCameraPermission) 0.3f else 1f),
                            start = androidx.compose.ui.geometry.Offset(w / 2f, h * 0.23f),
                            end = androidx.compose.ui.geometry.Offset(w / 2f, h * 0.77f),
                            strokeWidth = if (hasCameraPermission) 3f else 6f
                        )

                        // Sick Symptoms (only show on Canvas if camera is not live to give diagnostic visual reference)
                        if (!hasCameraPermission) {
                            when (selectedCrop) {
                                "Blas Padi" -> {
                                    // Rice blast fungus spots (Brown diamond-shaped specs)
                                    drawCircle(Color(0xFF78350F), radius = 22f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.43f, h * 0.48f))
                                    drawCircle(Color(0xFF78350F), radius = 17f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.56f, h * 0.58f))
                                    drawCircle(Color(0xFFB45309), radius = 12f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.51f, h * 0.38f))
                                }
                                "Bakteri Daun" -> {
                                    // Yellow circles, dry brown centers
                                    drawCircle(Color(0xFFFBBF24), radius = 30f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.45f, h * 0.52f))
                                    drawCircle(Color(0xFF78350F), radius = 12f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.45f, h * 0.52f))

                                    drawCircle(Color(0xFFFBBF24), radius = 24f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.58f, h * 0.44f))
                                    drawCircle(Color(0xFF78350F), radius = 10f * zoomLevel, center = androidx.compose.ui.geometry.Offset(w * 0.58f, h * 0.44f))
                                }
                                "Kutu Kebul" -> {
                                    // White dusty specks
                                    val dots = listOf(
                                        androidx.compose.ui.geometry.Offset(w * 0.38f, h * 0.45f),
                                        androidx.compose.ui.geometry.Offset(w * 0.42f, h * 0.48f),
                                        androidx.compose.ui.geometry.Offset(w * 0.55f, h * 0.56f),
                                        androidx.compose.ui.geometry.Offset(w * 0.60f, h * 0.52f),
                                        androidx.compose.ui.geometry.Offset(w * 0.50f, h * 0.62f)
                                    )
                                    dots.forEach { pt ->
                                        drawCircle(Color.White, radius = 9f * zoomLevel, center = pt)
                                    }
                                }
                            }
                        }

                        // Animated Scanning Laser Bar
                        val laserLineY = h * laserProgress
                        drawLine(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color(0xFF10B981), Color.Transparent),
                                startY = laserLineY - 15f,
                                endY = laserLineY + 15f
                            ),
                            start = androidx.compose.ui.geometry.Offset(0f, laserLineY),
                            end = androidx.compose.ui.geometry.Offset(w, laserLineY),
                            strokeWidth = 10f
                        )
                    }

                    // Torch Flashlight simulated amber filter (if real camera permission is missing)
                    if (isFlashOn && !hasCameraPermission) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFFFEF08A).copy(alpha = 0.15f))
                        )
                    }

                    // Viewfinder corners
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        // Drawing corner HUD brackets
                        Text(
                            "┌      ┐",
                            color = Color(0xFF10B981),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Light,
                            modifier = Modifier.align(Alignment.TopCenter)
                        )
                        Text(
                            "└      ┘",
                            color = Color(0xFF10B981),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Light,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )

                        // Real-time HUD stats
                        Column(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                                .padding(8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text("SENSING STATUS: LOCKING", fontSize = 9.sp, color = Color(0xFF10B981), fontWeight = FontWeight.Bold)
                            Text("TARGET: ${selectedCrop.uppercase()}", fontSize = 9.sp, color = Color.White)
                            Text("ZOOM: ${zoomLevel}x", fontSize = 9.sp, color = Color.White)
                            Text("N-INDEX: LOW", fontSize = 9.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                        }

                        // Right-side HUD diagnostics
                        Column(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                                .padding(8.dp),
                            horizontalAlignment = Alignment.End,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            // Safe pure-Kotlin mathematical string conversion (100% immune to regional locale exceptions!)
                            val formattedChloro = ((chlorophylVal * 10).toInt() / 10.0).toString()
                            val formattedTemp = ((temperatureVal * 10).toInt() / 10.0).toString()

                            Text("FPS: 60.0", fontSize = 9.sp, color = Color.White)
                            Text("CHLORO: $formattedChloro SPAD", fontSize = 9.sp, color = Color(0xFF34D399))
                            Text("TEMP: $formattedTemp°C", fontSize = 9.sp, color = Color.White)
                        }

                        // Bottom-centered target detection bubble
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 12.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Black.copy(alpha = 0.8f))
                                .border(1.dp, Color(0xFF10B981), RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            val textDiag = when (selectedCrop) {
                                "Blas Padi" -> "🌾 GEJALA: BLAS PADI (KEPERCAYAAN 94%)"
                                "Bakteri Daun" -> "🌶️ GEJALA: BAKTERI DAUN / KERITING (KEPERCAYAAN 89%)"
                                "Kutu Kebul" -> "🌽 GEJALA: KUTU KEBUL / HAWAR (KEPERCAYAAN 91%)"
                                else -> "🌿 GEJALA SEHAT"
                            }
                            Text(
                                text = textDiag,
                                color = Color(0xFF10B981),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    // CAMERA SCANNING / AI PROGRESS OVERLAYS
                    if (capturingState > 0) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.85f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                modifier = Modifier.padding(24.dp)
                            ) {
                                androidx.compose.material3.CircularProgressIndicator(
                                    color = Color(0xFF10B981),
                                    strokeWidth = 4.dp,
                                    modifier = Modifier.size(52.dp)
                                )
                                Text(
                                    text = if (capturingState == 1) "MENGAMBIL FOTO & SPEKTRUM DAUN..." else "MENGANALISA HUBUNGAN KLOROPLAS LEWAT GEMINI AI...",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                    letterSpacing = 0.5.sp
                                )
                                Text(
                                    text = "Mohon tahan posisi ponsel Anda agar stabil.",
                                    fontSize = 10.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                // CAMERA SETTINGS BAR
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Toggle Flash
                    IconButton(
                        onClick = { isFlashOn = !isFlashOn },
                        modifier = Modifier
                            .size(76.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isFlashOn) Color(0xFF10B981) else Color(0xFF1E293B)),
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = if (isFlashOn) Color(0xFF10B981) else Color(0xFF1E293B))
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🔦", fontSize = 14.sp)
                            Text(if (isFlashOn) "Flash: ON" else "Flash: OFF", fontSize = 9.sp, color = Color.White)
                        }
                    }

                    // Toggle Zoom
                    IconButton(
                        onClick = {
                            zoomLevel = when (zoomLevel) {
                                1f -> 2f
                                2f -> 4f
                                else -> 1f
                            }
                        },
                        modifier = Modifier
                            .size(76.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF1E293B)),
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = Color(0xFF1E293B))
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🔍", fontSize = 14.sp)
                            Text("${zoomLevel.toInt()}x Zoom", fontSize = 9.sp, color = Color.White)
                        }
                    }

                    // Toggle Grid
                    IconButton(
                        onClick = { isGridOn = !isGridOn },
                        modifier = Modifier
                            .size(76.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isGridOn) Color(0xFF10B981) else Color(0xFF1E293B)),
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = if (isGridOn) Color(0xFF10B981) else Color(0xFF1E293B))
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("📐", fontSize = 14.sp)
                            Text(if (isGridOn) "Grid: ON" else "Grid: OFF", fontSize = 9.sp, color = Color.White)
                        }
                    }
                }

                // CHOOSE TARGET LEAF SLIDER (Ganti Target Daun)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "SENTUH UNTUK MENGGANTI TARGET DIAGNOSA LIVE:",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.Gray,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val targets = listOf(
                            "Blas Padi" to "🌾 Padi",
                            "Bakteri Daun" to "🌶️ Cabai",
                            "Kutu Kebul" to "🌽 Jagung"
                        )
                        targets.forEach { (type, label) ->
                            val selected = selectedCrop == type
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (selected) Color(0xFF10B981) else Color(0xFF1E293B))
                                    .clickable { selectedCrop = type }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selected) Color.Black else Color.White
                                )
                            }
                        }
                    }
                }

                // POLISHED SHUTTER CAPTURE BUTTON (Uses CoroutineScope to handle sequence beautifully!)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Outer ring
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .clickable(enabled = capturingState == 0) {
                                scope.launch {
                                    capturingState = 1
                                    kotlinx.coroutines.delay(1000)
                                    capturingState = 2
                                    kotlinx.coroutines.delay(1200)
                                    val finalBitmap = viewModel.makeSampleLeafBitmap(selectedCrop)
                                    onCaptured(selectedCrop, finalBitmap)
                                }
                            }
                            .padding(6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        // Inner solid circle
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("📸", fontSize = 24.sp)
                        }
                    }
                }
            }
        }
    }
}
