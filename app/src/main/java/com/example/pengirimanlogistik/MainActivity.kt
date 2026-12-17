package com.example.pengirimanlogistik

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.Locale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val HeaderMaxHeight = 196.dp
private val HeaderMinHeight = 96.dp
private val HeaderMaxCurve = 32.dp
private val HeaderTabOverlap = 4.dp
private val HeaderTabTopPadding = 6.dp

class BottomCurveShape(private val curveHeightPx: Float) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            if (curveHeightPx <= 0.5f) {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            } else {
                val h = curveHeightPx.coerceAtMost(size.height / 2f)
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width, size.height - h)
                cubicTo(
                    size.width * 0.72f,
                    size.height + (h / 3f),
                    size.width * 0.28f,
                    size.height + (h / 3f),
                    0f,
                    size.height - h
                )
                close()
            }
        }
        return Outline.Generic(path)
    }
}

data class AgentOrder(
    val orderId: String,
    val category: String,
    val orderTime: String,
    val pickupTime: String,
    val weather: String,
    val traffic: String,
    val vehicleRequired: String,
    val area: String,
    val deliveryDuration: Int,
    val priorityScore: Int,
    val storeLat: Double,
    val storeLon: Double,
    val dropLat: Double,
    val dropLon: Double
)

data class HasilUjiKnapsack(
    val inputSize: Int,
    val kapasitasW: Int,
    val waktuIteratif: Double? = null,
    val waktuRekursif: Double? = null,
    val rekursifStackOverflow: Boolean = false,
    val skorOptimal: Int = 0
)

enum class ModeAlgoritma(val label: String) {
    ITERATIF("Iteratif"),
    REKURSIF("Rekursif"),
    KEDUANYA("Keduanya")
}

fun calculateDistance(
    lat1: Double,
    lon1: Double,
    lat2: Double,
    lon2: Double
): Double {
    val r = 6371.0
    val dLat = Math.toRadians(lat2 - lat1)
    val dLon = Math.toRadians(lon2 - lon1)

    val a =
        kotlin.math.sin(dLat / 2) * kotlin.math.sin(dLat / 2) +
                kotlin.math.cos(Math.toRadians(lat1)) *
                kotlin.math.cos(Math.toRadians(lat2)) *
                kotlin.math.sin(dLon / 2) * kotlin.math.sin(dLon / 2)

    val c = 2 * kotlin.math.atan2(
        kotlin.math.sqrt(a),
        kotlin.math.sqrt(1.0 - a)
    )

    return r * c
}

fun loadAgentData(context: Context): List<AgentOrder> {
    val orderList = mutableListOf<AgentOrder>()
    val inputStream =
        context.resources.openRawResource(R.raw.amazon_delivery)

    val reader = BufferedReader(InputStreamReader(inputStream))
    reader.readLine()

    reader.forEachLine { baris ->
        val kolom = baris.split(",")

        if (kolom.size >= 16) {
            val storeLat = kolom[3].trim().toDoubleOrNull() ?: 0.0
            val storeLon = kolom[4].trim().toDoubleOrNull() ?: 0.0
            val dropLat = kolom[5].trim().toDoubleOrNull() ?: 0.0
            val dropLon = kolom[6].trim().toDoubleOrNull() ?: 0.0

            val distance = calculateDistance(
                storeLat,
                storeLon,
                dropLat,
                dropLon
            )

            val orderTimeStr = kolom[8].trim()
            val pickupTimeStr = kolom[9].trim()

            val orderTime =
                if (orderTimeStr.isEmpty() ||
                    orderTimeStr.equals("NaN", ignoreCase = true)
                ) "-" else orderTimeStr

            val pickupTime =
                if (pickupTimeStr.isEmpty() ||
                    pickupTimeStr.equals("NaN", ignoreCase = true)
                ) "-" else pickupTimeStr

            val deliveryOrig = kolom[14].trim().toIntOrNull() ?: 60

            val timeScore = maxOf(0, 100 - deliveryOrig)
            val distanceScore = maxOf(0, 100 - (distance * 5).toInt())
            val priority = maxOf(1, (timeScore + distanceScore) / 2)

            val rawArea = kolom[13].trim()

            val area =
                if (rawArea.isEmpty() ||
                    rawArea.equals("NaN", ignoreCase = true)
                ) "Other" else rawArea

            orderList.add(
                AgentOrder(
                    orderId = kolom[0].trim(),
                    weather = kolom[10].trim(),
                    traffic = kolom[11].trim(),
                    vehicleRequired = kolom[12].trim(),
                    area = area,
                    category = kolom[15].trim(),
                    orderTime = orderTime,
                    pickupTime = pickupTime,
                    deliveryDuration = deliveryOrig,
                    priorityScore = priority,
                    storeLat = storeLat,
                    storeLon = storeLon,
                    dropLat = dropLat,
                    dropLon = dropLon
                )
            )
        }
    }

    return orderList
}

fun solveKnapsackAgent(
    packages: List<AgentOrder>,
    maxTime: Int
): List<AgentOrder> {
    val n = packages.size

    if (n == 0 || maxTime <= 0) return emptyList()

    val dp = IntArray(maxTime + 1)
    val keep = Array(n + 1) {
        BooleanArray(maxTime + 1)
    }

    for (i in 1..n) {
        val weight = packages[i - 1].deliveryDuration
        val value = packages[i - 1].priorityScore

        for (w in maxTime downTo weight) {
            if (dp[w - weight] + value > dp[w]) {
                dp[w] = dp[w - weight] + value
                keep[i][w] = true
            }
        }
    }

    val selected = mutableListOf<AgentOrder>()
    var w = maxTime

    for (i in n downTo 1) {
        if (keep[i][w]) {
            val item = packages[i - 1]
            selected.add(item)
            w -= item.deliveryDuration
        }
    }

    return selected
}

fun solveKnapsackRecursiveMemo(
    weights: IntArray,
    values: IntArray,
    i: Int,
    rem: Int,
    memo: Array<IntArray>,
    counter: IntArray,
    isStillActive: () -> Boolean
): Int {
    if (i == 0 || rem == 0) return 0
    if (memo[i][rem] != -1) return memo[i][rem]

    counter[0]++
    if ((counter[0] and 0x3FFF) == 0 && !isStillActive()) {
        throw CancellationException("Pengujian dihentikan pengguna")
    }

    val weight = weights[i - 1]
    val value = values[i - 1]

    val tanpaItem = solveKnapsackRecursiveMemo(
        weights,
        values,
        i - 1,
        rem,
        memo,
        counter,
        isStillActive
    )

    var denganItem = 0
    if (weight <= rem) {
        denganItem = solveKnapsackRecursiveMemo(
            weights,
            values,
            i - 1,
            rem - weight,
            memo,
            counter,
            isStillActive
        ) + value
    }

    val hasil = if (denganItem > tanpaItem) denganItem else tanpaItem
    memo[i][rem] = hasil
    return hasil
}

fun ukurWaktuEksekusiMs(blokKode: () -> Unit): Double {
    val mulai = System.nanoTime()
    blokKode()
    val selesai = System.nanoTime()
    return (selesai - mulai) / 1_000_000.0
}

enum class AppScreen {
    ANTREAN,
    ANALISIS,
    RIWAYAT
}

val BrandYellow = Color(0xFFFFCA28)
val TextBlack = Color(0xFF1E1E1E)
val TextGray = Color(0xFF757575)
val BgLight = Color(0xFFF5F6F8)
val SoftYellow = Color(0xFFFFF9C4)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = MaterialTheme.colorScheme.copy(
                    primary = BrandYellow,
                    onPrimary = TextBlack,
                    secondary = TextBlack,
                    background = BgLight
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var isLoggedIn by remember {
                        mutableStateOf(false)
                    }

                    if (isLoggedIn) {
                        AgentDashboardScreen(
                            onLogout = {
                                isLoggedIn = false
                            }
                        )
                    } else {
                        LoginScreen(
                            onLoginSuccess = {
                                isLoggedIn = true
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {

    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgLight)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(SoftYellow),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Rounded.ShoppingCart,
                        contentDescription = null,
                        tint = TextBlack,
                        modifier = Modifier.size(38.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Pengiriman Logistik",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextBlack
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    "Silakan masuk ke akun Anda",
                    color = TextGray
                )

                Spacer(modifier = Modifier.height(28.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Username")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = {
                            focusManager.moveFocus(FocusDirection.Down)
                        }
                    ),
                    leadingIcon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrandYellow,
                        focusedLabelColor = TextBlack
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Password")
                    },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            keyboardController?.hide()
                            focusManager.clearFocus()
                        }
                    ),
                    leadingIcon = {
                        Icon(
                            Icons.Default.Lock,
                            contentDescription = null
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrandYellow,
                        focusedLabelColor = TextBlack
                    )
                )

                if (errorMessage.isNotBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        errorMessage,
                        color = Color(0xFFD32F2F),
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        keyboardController?.hide()
                        focusManager.clearFocus()
                        if (
                            username.trim() == "admin" &&
                            password == "admin123"
                        ) {
                            errorMessage = ""
                            onLoginSuccess()
                        } else {
                            errorMessage =
                                "Username atau password salah."
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandYellow,
                        contentColor = TextBlack
                    )
                ) {
                    Text(
                        "Masuk",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun TombolKeluar(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.94f),
        shadowElevation = 3.dp,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Logout,
                contentDescription = "Keluar",
                tint = TextBlack,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Keluar",
                color = TextBlack,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun HeaderOperasionalGudang(
    areas: List<String>,
    selectedTabIndex: Int,
    collapseFraction: Float,
    onTabSelected: (Int) -> Unit
) {
    val density = LocalDensity.current
    val currentImageHeight = HeaderMaxHeight - (HeaderMaxHeight - HeaderMinHeight) * collapseFraction
    val currentCurveDp = HeaderMaxCurve * (1f - collapseFraction)
    val currentCurvePx = with(density) { currentCurveDp.toPx() }
    val fadeStart = 0.45f + (0.30f * collapseFraction)
    val fadeMid = 0.78f + (0.12f * collapseFraction)
    val fadeAlphaScale = 1f - (0.55f * collapseFraction)
    val tabScrollState = rememberScrollState()

    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .statusBarsPadding()
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            if (areas.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = (currentImageHeight - currentCurveDp - HeaderTabOverlap)
                                .coerceAtLeast(0.dp)
                        ),
                    shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp),
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                top = currentCurveDp + HeaderTabOverlap + HeaderTabTopPadding,
                                bottom = 10.dp
                            )
                    ) {
                        val minRowWidth = maxWidth
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(tabScrollState)
                                .widthIn(min = minRowWidth)
                                .padding(horizontal = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(
                                6.dp,
                                Alignment.CenterHorizontally
                            ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            areas.forEachIndexed { index, areaName ->
                                val isSelected = selectedTabIndex == index
                                Surface(
                                    onClick = { onTabSelected(index) },
                                    shape = RoundedCornerShape(50),
                                    color = if (isSelected) BrandYellow else BgLight,
                                    border = if (isSelected) null else BorderStroke(
                                        1.dp,
                                        Color(0xFFE2E8F0)
                                    )
                                ) {
                                    Text(
                                        text = areaName,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) TextBlack else TextGray,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 7.dp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(currentImageHeight)
                    .clip(BottomCurveShape(currentCurvePx))
                    .background(Color.White)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bg_operasional_gudang),
                    contentDescription = "Operasional Gudang",
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.0f to Color.Transparent,
                                fadeStart to Color.Transparent,
                                fadeMid to Color(0xFF1E1E1E).copy(alpha = 0.20f * fadeAlphaScale),
                                1.0f to Color(0xFF1E1E1E).copy(alpha = 0.48f * fadeAlphaScale)
                            )
                        )
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgentDashboardScreen(onLogout: () -> Unit) {

    val context = LocalContext.current

    val allOrders = remember {
        loadAgentData(context)
    }

    val ordersByArea = remember(allOrders) {
        allOrders.groupBy { it.area }
    }

    val areas = remember(ordersByArea) {
        ordersByArea.keys.toList().sorted()
    }

    var selectedTabIndex by remember {
        mutableIntStateOf(0)
    }

    var dispatchedOrders by remember {
        mutableStateOf(listOf<String>())
    }

    var currentScreen by remember {
        mutableStateOf(AppScreen.ANTREAN)
    }

    var shiftCapacity by remember {
        mutableFloatStateOf(600f)
    }

    var searchQuery by remember {
        mutableStateOf("")
    }

    val selectedArea = areas.getOrNull(selectedTabIndex) ?: ""

    val currentAreaOrders =
        ordersByArea[selectedArea] ?: emptyList()

    val areaTotalOrders = currentAreaOrders.size

    val areaDispatchedCount =
        currentAreaOrders.count {
            it.orderId in dispatchedOrders
        }

    val areaPendingCount =
        areaTotalOrders - areaDispatchedCount

    val pendingOrders = remember(
        currentAreaOrders,
        dispatchedOrders
    ) {
        currentAreaOrders.filter {
            it.orderId !in dispatchedOrders
        }
    }

    val optimalBatch = remember(
        pendingOrders,
        shiftCapacity
    ) {
        solveKnapsackAgent(
            pendingOrders,
            shiftCapacity.toInt()
        ).sortedByDescending {
            it.priorityScore
        }
    }

    val displayedOrders =
        if (searchQuery.isBlank()) {
            optimalBatch
        } else {
            pendingOrders.filter {
                it.orderId.contains(
                    searchQuery,
                    ignoreCase = true
                )
            }
        }

    val dispatchedAreaOrders = remember(
        currentAreaOrders,
        dispatchedOrders
    ) {
        val orderMap = currentAreaOrders.associateBy { it.orderId }
        dispatchedOrders.asReversed().mapNotNull { orderMap[it] }
    }

    val density = LocalDensity.current
    val collapseRangePx = with(density) { (HeaderMaxHeight - HeaderMinHeight).toPx() }
    var headerOffsetPx by remember { mutableFloatStateOf(0f) }
    val collapseFraction = if (collapseRangePx > 0f) {
        (-headerOffsetPx / collapseRangePx).coerceIn(0f, 1f)
    } else {
        0f
    }

    val antreanListState = rememberLazyListState()
    val riwayatListState = rememberLazyListState()
    val activeListState =
        if (currentScreen == AppScreen.ANTREAN) antreanListState else riwayatListState

    val nestedScrollConnection = remember(collapseRangePx, activeListState) {
        object : NestedScrollConnection {
            override fun onPreScroll(
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val delta = available.y
                if (delta < 0f && headerOffsetPx > -collapseRangePx) {
                    val prev = headerOffsetPx
                    headerOffsetPx = (headerOffsetPx + delta).coerceIn(-collapseRangePx, 0f)
                    return Offset(0f, headerOffsetPx - prev)
                }
                if (
                    delta > 0f &&
                    headerOffsetPx < 0f &&
                    activeListState.firstVisibleItemIndex == 0 &&
                    activeListState.firstVisibleItemScrollOffset == 0
                ) {
                    val prev = headerOffsetPx
                    headerOffsetPx = (headerOffsetPx + delta).coerceIn(-collapseRangePx, 0f)
                    return Offset(0f, headerOffsetPx - prev)
                }
                return Offset.Zero
            }
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                NavigationBarItem(
                    selected = currentScreen == AppScreen.ANTREAN,
                    onClick = {
                        currentScreen = AppScreen.ANTREAN
                        headerOffsetPx = 0f
                    },
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Penugasan"
                        )
                    },
                    label = {
                        Text(
                            text = "Penugasan",
                            fontSize = 11.sp,
                            maxLines = 1,
                            softWrap = false
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BrandYellow,
                        selectedTextColor = TextBlack,
                        indicatorColor = SoftYellow
                    )
                )

                NavigationBarItem(
                    selected = currentScreen == AppScreen.ANALISIS,
                    onClick = {
                        currentScreen = AppScreen.ANALISIS
                    },
                    icon = {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = "Analisis AKA"
                        )
                    },
                    label = {
                        Text(
                            text = "Analisis AKA",
                            fontSize = 11.sp,
                            maxLines = 1,
                            softWrap = false
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BrandYellow,
                        selectedTextColor = TextBlack,
                        indicatorColor = SoftYellow
                    )
                )

                NavigationBarItem(
                    selected = currentScreen == AppScreen.RIWAYAT,
                    onClick = {
                        currentScreen = AppScreen.RIWAYAT
                        headerOffsetPx = 0f
                    },
                    icon = {
                        Icon(
                            Icons.AutoMirrored.Filled.List,
                            contentDescription = "Riwayat"
                        )
                    },
                    label = {
                        Text(
                            text = "Riwayat",
                            fontSize = 11.sp,
                            maxLines = 1,
                            softWrap = false
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BrandYellow,
                        selectedTextColor = TextBlack,
                        indicatorColor = SoftYellow
                    )
                )
            }
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BgLight)
                .padding(bottom = paddingValues.calculateBottomPadding())
        ) {
            if (currentScreen == AppScreen.ANALISIS) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                            .statusBarsPadding()
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(72.dp)
                            .background(Color.White)
                    ) {
                        Text(
                            text = "Analisis Kompleksitas",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextBlack,
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(start = 16.dp, end = 108.dp)
                        )
                    }

                    HorizontalDivider(color = Color(0xFFE2E8F0))

                    AnalisisKompleksitasScreen(
                        datasetPaket = allOrders,
                        kapasitasDefault = shiftCapacity.toInt(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .nestedScroll(nestedScrollConnection)
                ) {
                    HeaderOperasionalGudang(
                        areas = areas,
                        selectedTabIndex = selectedTabIndex,
                        collapseFraction = collapseFraction,
                        onTabSelected = { index ->
                            selectedTabIndex = index
                            searchQuery = ""
                            headerOffsetPx = 0f
                        }
                    )

                    when (currentScreen) {
                        AppScreen.ANTREAN -> {
                            LazyColumn(
                                state = antreanListState,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f),
                                contentPadding = PaddingValues(
                                    start = 16.dp,
                                    end = 16.dp,
                                    top = 10.dp,
                                    bottom = 20.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                item {
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(14.dp),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                        colors = CardDefaults.cardColors(containerColor = Color.White)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(
                                                horizontal = 14.dp,
                                                vertical = 10.dp
                                            )
                                        ) {
                                            Text(
                                                "Ringkasan Area: $selectedArea",
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = TextBlack
                                            )

                                            Spacer(modifier = Modifier.height(8.dp))

                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                DashboardMetric("Total", "$areaTotalOrders", TextBlack)
                                                DashboardMetric("Antrean", "$areaPendingCount", Color(0xFFD32F2F))
                                                DashboardMetric("Diantarkan", "$areaDispatchedCount", Color(0xFF388E3C))
                                            }
                                        }
                                    }
                                }

                                item {
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = CardDefaults.cardColors(containerColor = SoftYellow)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(
                                                horizontal = 14.dp,
                                                vertical = 8.dp
                                            )
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    "Batas Waktu Shift",
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = TextBlack
                                                )
                                                Text(
                                                    "${shiftCapacity.toInt()} Menit",
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = TextBlack
                                                )
                                            }

                                            Spacer(modifier = Modifier.height(2.dp))

                                            Slider(
                                                value = shiftCapacity,
                                                onValueChange = { shiftCapacity = it },
                                                valueRange = 120f..1440f,
                                                steps = 10,
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(26.dp),
                                                colors = SliderDefaults.colors(
                                                    thumbColor = BrandYellow,
                                                    activeTrackColor = BrandYellow,
                                                    inactiveTrackColor = Color.White
                                                )
                                            )
                                        }
                                    }
                                }

                                item {
                                    var isSearchFocused by remember { mutableStateOf(false) }

                                    BasicTextField(
                                        value = searchQuery,
                                        onValueChange = { searchQuery = it },
                                        singleLine = true,
                                        textStyle = TextStyle(
                                            color = TextBlack,
                                            fontSize = 13.sp
                                        ),
                                        cursorBrush = SolidColor(TextBlack),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .onFocusChanged { isSearchFocused = it.isFocused },
                                        decorationBox = { innerTextField ->
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(40.dp)
                                                    .background(Color.White, RoundedCornerShape(12.dp))
                                                    .border(
                                                        width = if (isSearchFocused) 1.5.dp else 1.dp,
                                                        color = if (isSearchFocused) BrandYellow else Color(0xFFCBD5E1),
                                                        shape = RoundedCornerShape(12.dp)
                                                    )
                                                    .padding(horizontal = 12.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Search,
                                                    contentDescription = "Search Icon",
                                                    tint = TextGray,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Box(
                                                    modifier = Modifier.weight(1f),
                                                    contentAlignment = Alignment.CenterStart
                                                ) {
                                                    if (searchQuery.isEmpty()) {
                                                        Text(
                                                            text = "Cari Order ID di Area Ini...",
                                                            fontSize = 12.sp,
                                                            color = TextGray,
                                                            maxLines = 1
                                                        )
                                                    }
                                                    innerTextField()
                                                }
                                            }
                                        }
                                    )
                                }

                                if (
                                    displayedOrders.isEmpty() &&
                                    areaPendingCount > 0 &&
                                    searchQuery.isNotBlank()
                                ) {
                                    item {
                                        Text(
                                            "Order ID '$searchQuery' tidak ditemukan di antrean.",
                                            color = Color(0xFFD32F2F),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                } else if (
                                    displayedOrders.isEmpty() &&
                                    areaTotalOrders > 0
                                ) {
                                    item {
                                        Text(
                                            "Semua paket di area $selectedArea telah ditugaskan!",
                                            color = TextBlack,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                items(
                                    displayedOrders,
                                    key = { it.orderId }
                                ) { order ->
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(20.dp),
                                        elevation = CardDefaults.cardElevation(
                                            defaultElevation = 2.dp
                                        ),
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color.White
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(20.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Column(
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Text(
                                                        text = "Order #${order.orderId}",
                                                        style = MaterialTheme.typography.titleMedium,
                                                        fontWeight = FontWeight.ExtraBold,
                                                        color = TextBlack
                                                    )

                                                    Text(
                                                        text = "${order.category} • ${order.deliveryDuration} mnt",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )

                                                    Text(
                                                        text = "Lalu Lintas: ${order.traffic}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )
                                                }

                                                Box(
                                                    modifier = Modifier
                                                        .background(
                                                            BrandYellow,
                                                            RoundedCornerShape(12.dp)
                                                        )
                                                        .padding(
                                                            horizontal = 12.dp,
                                                            vertical = 6.dp
                                                        )
                                                ) {
                                                    Text(
                                                        "Prioritas: ${order.priorityScore}",
                                                        style = MaterialTheme.typography.labelMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = TextBlack
                                                    )
                                                }
                                            }

                                            HorizontalDivider(
                                                modifier = Modifier.padding(vertical = 16.dp),
                                                color = BgLight
                                            )

                                            Row(
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Icon(
                                                    Icons.Rounded.ShoppingCart,
                                                    contentDescription = "Toko",
                                                    tint = BrandYellow,
                                                    modifier = Modifier
                                                        .size(20.dp)
                                                        .padding(top = 2.dp)
                                                )

                                                Spacer(modifier = Modifier.width(8.dp))

                                                Column {
                                                    Text(
                                                        "Lokasi Penjual",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        fontWeight = FontWeight.Bold,
                                                        color = TextBlack
                                                    )

                                                    Text(
                                                        String.format(
                                                            Locale.US,
                                                            "%.5f, %.5f",
                                                            order.storeLat,
                                                            order.storeLon
                                                        ),
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(16.dp))

                                            Row(
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Icon(
                                                    Icons.Rounded.Place,
                                                    contentDescription = "Pembeli",
                                                    tint = TextBlack,
                                                    modifier = Modifier
                                                        .size(20.dp)
                                                        .padding(top = 2.dp)
                                                )

                                                Spacer(modifier = Modifier.width(8.dp))

                                                Column {
                                                    Text(
                                                        "Lokasi Pembeli",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        fontWeight = FontWeight.Bold,
                                                        color = TextBlack
                                                    )

                                                    Text(
                                                        String.format(
                                                            Locale.US,
                                                            "%.5f, %.5f",
                                                            order.dropLat,
                                                            order.dropLon
                                                        ),
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )
                                                }
                                            }

                                            HorizontalDivider(
                                                modifier = Modifier.padding(vertical = 16.dp),
                                                color = BgLight
                                            )

                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Column {
                                                    Text(
                                                        text = "Cuaca: ${order.weather}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )

                                                    Text(
                                                        text = "Order: ${order.orderTime}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )
                                                }

                                                Column(
                                                    horizontalAlignment = Alignment.End
                                                ) {
                                                    Text(
                                                        text = "Kendaraan: ${order.vehicleRequired}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )

                                                    Text(
                                                        text = "Pickup: ${order.pickupTime}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = TextGray
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(20.dp))

                                            Button(
                                                onClick = {
                                                    if (order.orderId !in dispatchedOrders) {
                                                        dispatchedOrders =
                                                            dispatchedOrders + order.orderId
                                                    }

                                                    searchQuery = ""
                                                },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(52.dp),
                                                shape = RoundedCornerShape(16.dp),
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = BrandYellow
                                                )
                                            ) {
                                                Text(
                                                    "Tugaskan ke Kurir",
                                                    color = TextBlack,
                                                    fontWeight = FontWeight.Bold,
                                                    style = MaterialTheme.typography.titleMedium
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        AppScreen.RIWAYAT -> {
                            LazyColumn(
                                state = riwayatListState,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f),
                                contentPadding = PaddingValues(
                                    start = 16.dp,
                                    end = 16.dp,
                                    top = 10.dp,
                                    bottom = 20.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                item {
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(14.dp),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                        colors = CardDefaults.cardColors(containerColor = Color.White)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(
                                                horizontal = 14.dp,
                                                vertical = 10.dp
                                            )
                                        ) {
                                            Text(
                                                "Riwayat Penugasan: $selectedArea",
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = TextBlack
                                            )

                                            Spacer(modifier = Modifier.height(8.dp))

                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceAround
                                            ) {
                                                DashboardMetric(
                                                    "Paket Ditugaskan",
                                                    "${dispatchedAreaOrders.size}",
                                                    Color(0xFF388E3C)
                                                )
                                                DashboardMetric(
                                                    "Total Estimasi",
                                                    "${dispatchedAreaOrders.sumOf { it.deliveryDuration }} mnt",
                                                    TextBlack
                                                )
                                            }
                                        }
                                    }
                                }

                                if (dispatchedAreaOrders.isEmpty()) {
                                    item {
                                        Card(
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(16.dp),
                                            colors = CardDefaults.cardColors(
                                                containerColor = SoftYellow
                                            )
                                        ) {
                                            val annotatedString = buildAnnotatedString {
                                                append(
                                                    "BELUM ADA PAKET YANG DITUGASKAN KE KURIR DI AREA INI. SILAKAN KEMBALI KE TAB "
                                                )

                                                pushStringAnnotation(
                                                    tag = "nav_penugasan",
                                                    annotation = "nav_penugasan"
                                                )

                                                withStyle(
                                                    style = SpanStyle(
                                                        fontWeight = FontWeight.ExtraBold,
                                                        color = TextBlack
                                                    )
                                                ) {
                                                    append("PENUGASAN")
                                                }

                                                pop()

                                                append(
                                                    " UNTUK MENUGASKAN PAKET KE KURIR."
                                                )
                                            }

                                            ClickableText(
                                                text = annotatedString,
                                                style = MaterialTheme.typography.bodyMedium.copy(
                                                    color = TextBlack,
                                                    fontWeight = FontWeight.Medium
                                                ),
                                                modifier = Modifier.padding(20.dp),
                                                onClick = { offset ->
                                                    annotatedString
                                                        .getStringAnnotations(
                                                            tag = "nav_penugasan",
                                                            start = offset,
                                                            end = offset
                                                        )
                                                        .firstOrNull()
                                                        ?.let {
                                                            currentScreen = AppScreen.ANTREAN
                                                            headerOffsetPx = 0f
                                                        }
                                                }
                                            )
                                        }
                                    }
                                } else {
                                    items(
                                        dispatchedAreaOrders,
                                        key = { it.orderId }
                                    ) { order ->
                                        Card(
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(20.dp),
                                            elevation = CardDefaults.cardElevation(
                                                defaultElevation = 2.dp
                                            ),
                                            colors = CardDefaults.cardColors(
                                                containerColor = Color.White
                                            )
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(20.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Column(
                                                        modifier = Modifier.weight(1f)
                                                    ) {
                                                        Text(
                                                            text = "Order #${order.orderId}",
                                                            style = MaterialTheme.typography.titleMedium,
                                                            fontWeight = FontWeight.ExtraBold,
                                                            color = TextBlack
                                                        )

                                                        Text(
                                                            text = "${order.category} • ${order.deliveryDuration} mnt • Prioritas ${order.priorityScore}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )

                                                        Text(
                                                            text = "Lalu Lintas: ${order.traffic}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )
                                                    }

                                                    Box(
                                                        modifier = Modifier
                                                            .background(
                                                                Color(0xFFE8F5E9),
                                                                RoundedCornerShape(12.dp)
                                                            )
                                                            .padding(
                                                                horizontal = 12.dp,
                                                                vertical = 6.dp
                                                            )
                                                    ) {
                                                        Text(
                                                            "Ditugaskan",
                                                            style = MaterialTheme.typography.labelMedium,
                                                            fontWeight = FontWeight.Bold,
                                                            color = Color(0xFF388E3C)
                                                        )
                                                    }
                                                }

                                                HorizontalDivider(
                                                    modifier = Modifier.padding(vertical = 16.dp),
                                                    color = BgLight
                                                )

                                                Row(
                                                    verticalAlignment = Alignment.Top
                                                ) {
                                                    Icon(
                                                        Icons.Rounded.ShoppingCart,
                                                        contentDescription = "Toko",
                                                        tint = BrandYellow,
                                                        modifier = Modifier
                                                            .size(20.dp)
                                                            .padding(top = 2.dp)
                                                    )

                                                    Spacer(modifier = Modifier.width(8.dp))

                                                    Column {
                                                        Text(
                                                            "Lokasi Penjual",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            fontWeight = FontWeight.Bold,
                                                            color = TextBlack
                                                        )

                                                        Text(
                                                            String.format(
                                                                Locale.US,
                                                                "%.5f, %.5f",
                                                                order.storeLat,
                                                                order.storeLon
                                                            ),
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )
                                                    }
                                                }

                                                Spacer(modifier = Modifier.height(16.dp))

                                                Row(
                                                    verticalAlignment = Alignment.Top
                                                ) {
                                                    Icon(
                                                        Icons.Rounded.Place,
                                                        contentDescription = "Pembeli",
                                                        tint = TextBlack,
                                                        modifier = Modifier
                                                            .size(20.dp)
                                                            .padding(top = 2.dp)
                                                    )

                                                    Spacer(modifier = Modifier.width(8.dp))

                                                    Column {
                                                        Text(
                                                            "Lokasi Pembeli",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            fontWeight = FontWeight.Bold,
                                                            color = TextBlack
                                                        )

                                                        Text(
                                                            String.format(
                                                                Locale.US,
                                                                "%.5f, %.5f",
                                                                order.dropLat,
                                                                order.dropLon
                                                            ),
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )
                                                    }
                                                }

                                                HorizontalDivider(
                                                    modifier = Modifier.padding(vertical = 16.dp),
                                                    color = BgLight
                                                )

                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Column {
                                                        Text(
                                                            text = "Cuaca: ${order.weather}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )

                                                        Text(
                                                            text = "Order: ${order.orderTime}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )
                                                    }

                                                    Column(
                                                        horizontalAlignment = Alignment.End
                                                    ) {
                                                        Text(
                                                            text = "Kendaraan: ${order.vehicleRequired}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )

                                                        Text(
                                                            text = "Pickup: ${order.pickupTime}",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = TextGray
                                                        )
                                                    }
                                                }

                                                Spacer(modifier = Modifier.height(16.dp))

                                                OutlinedButton(
                                                    onClick = {
                                                        dispatchedOrders =
                                                            dispatchedOrders - order.orderId
                                                    },
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .height(44.dp),
                                                    shape = RoundedCornerShape(14.dp)
                                                ) {
                                                    Text(
                                                        "Batalkan Penugasan",
                                                        color = Color(0xFFD32F2F),
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        AppScreen.ANALISIS -> Unit
                    }
                }
            }

            TombolKeluar(
                onClick = onLogout,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(top = 12.dp, end = 12.dp)
            )
        }
    }
}

@Composable
fun AnalisisKompleksitasScreen(
    datasetPaket: List<AgentOrder>,
    kapasitasDefault: Int,
    modifier: Modifier = Modifier
) {
    var inputSizeText by remember { mutableStateOf("152") }
    var kapasitasText by remember { mutableStateOf(kapasitasDefault.toString()) }
    var modeTerpilih by remember { mutableStateOf(ModeAlgoritma.KEDUANYA) }
    var pesanError by remember { mutableStateOf("") }
    var sedangMenguji by remember { mutableStateOf(false) }
    var jobPengujian by remember { mutableStateOf<Job?>(null) }
    val daftarHasil = remember { mutableStateListOf<HasilUjiKnapsack>() }
    val coroutineScope = rememberCoroutineScope()

    val warnaIteratif = Color(0xFF1E3A8A)
    val warnaRekursif = Color(0xFFD97706)
    val presetUkuran = listOf(152, 300, 500, 1000, 2500)
    val presetKapasitas = listOf(120, 300, 600, 960, 1440)

    DisposableEffect(Unit) {
        onDispose {
            jobPengujian?.cancel()
        }
    }

    fun jalankanPengujian(n: Int, w: Int) {
        if (sedangMenguji) return

        if (n <= 0 || n > datasetPaket.size) {
            pesanError = "Masukkan N antara 1 hingga ${datasetPaket.size}"
            return
        }
        if (w <= 0 || w > 10000) {
            pesanError = "Masukkan kapasitas W antara 1 hingga 10000 menit"
            return
        }

        pesanError = ""
        sedangMenguji = true
        val modeSaatIni = modeTerpilih
        val sampel = datasetPaket.take(n)

        jobPengujian = coroutineScope.launch {
            try {
                val hasil = withContext(Dispatchers.Default) {
                    var skor = 0
                    var overflowTerjadi = false

                    val iterMs = if (modeSaatIni == ModeAlgoritma.ITERATIF || modeSaatIni == ModeAlgoritma.KEDUANYA) {
                        ukurWaktuEksekusiMs {
                            val terpilih = solveKnapsackAgent(sampel, w)
                            skor = terpilih.sumOf { it.priorityScore }
                        }
                    } else null

                    val rekMs = if (modeSaatIni == ModeAlgoritma.REKURSIF || modeSaatIni == ModeAlgoritma.KEDUANYA) {
                        val weights = IntArray(sampel.size) { sampel[it].deliveryDuration }
                        val values = IntArray(sampel.size) { sampel[it].priorityScore }
                        val counter = IntArray(1)

                        try {
                            ukurWaktuEksekusiMs {
                                val memo = Array(sampel.size + 1) { IntArray(w + 1) { -1 } }
                                skor = solveKnapsackRecursiveMemo(
                                    weights = weights,
                                    values = values,
                                    i = sampel.size,
                                    rem = w,
                                    memo = memo,
                                    counter = counter,
                                    isStillActive = { isActive }
                                )
                            }
                        } catch (_: StackOverflowError) {
                            overflowTerjadi = true
                            if (skor == 0) {
                                skor = solveKnapsackAgent(sampel, w).sumOf { it.priorityScore }
                            }
                            null
                        } catch (_: OutOfMemoryError) {
                            overflowTerjadi = true
                            null
                        }
                    } else null

                    HasilUjiKnapsack(
                        inputSize = n,
                        kapasitasW = w,
                        waktuIteratif = iterMs,
                        waktuRekursif = rekMs,
                        rekursifStackOverflow = overflowTerjadi,
                        skorOptimal = skor
                    )
                }

                val indexLama = daftarHasil.indexOfFirst { it.inputSize == n && it.kapasitasW == w }
                if (indexLama >= 0) {
                    val lama = daftarHasil[indexLama]
                    daftarHasil[indexLama] = HasilUjiKnapsack(
                        inputSize = n,
                        kapasitasW = w,
                        waktuIteratif = hasil.waktuIteratif ?: lama.waktuIteratif,
                        waktuRekursif = if (modeSaatIni == ModeAlgoritma.ITERATIF) lama.waktuRekursif else hasil.waktuRekursif,
                        rekursifStackOverflow = if (modeSaatIni == ModeAlgoritma.ITERATIF) lama.rekursifStackOverflow else hasil.rekursifStackOverflow,
                        skorOptimal = hasil.skorOptimal
                    )
                } else {
                    daftarHasil.add(hasil)
                    daftarHasil.sortWith(compareBy({ it.inputSize }, { it.kapasitasW }))
                }

                if (hasil.rekursifStackOverflow) {
                    pesanError = "Rekursif Memo memicu StackOverflow pada n=$n karena kedalaman call stack, hasil iteratif tetap dicatat."
                }
            } catch (_: CancellationException) {
                pesanError = "Pengujian dibatalkan."
            } finally {
                sedangMenguji = false
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Uji Kompleksitas 0/1 Knapsack",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextBlack
                    )
                    Text(
                        text = "Iteratif DP O(n·W) vs Rekursif Memo O(n·W)",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextGray
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "1. Pilih Algoritma",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        ModeAlgoritma.entries.forEach { mode ->
                            FilterChip(
                                selected = modeTerpilih == mode,
                                onClick = { if (!sedangMenguji) modeTerpilih = mode },
                                label = {
                                    Text(
                                        text = mode.label,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "2. Ukuran Masukan Paket (n)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = inputSizeText,
                        onValueChange = {
                            inputSizeText = it
                            pesanError = ""
                        },
                        label = { Text("Jumlah Paket (n)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BrandYellow,
                            focusedLabelColor = TextBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        presetUkuran.forEach { presetN ->
                            OutlinedButton(
                                onClick = {
                                    inputSizeText = presetN.toString()
                                    val wVal = kapasitasText.toIntOrNull() ?: kapasitasDefault
                                    jalankanPengujian(presetN, wVal)
                                },
                                enabled = !sedangMenguji,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 2.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "n=$presetN",
                                    fontSize = 10.sp,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "3. Kapasitas Waktu Shift (W Menit)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = kapasitasText,
                        onValueChange = {
                            kapasitasText = it
                            pesanError = ""
                        },
                        label = { Text("Kapasitas Waktu (W)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BrandYellow,
                            focusedLabelColor = TextBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        presetKapasitas.forEach { presetW ->
                            OutlinedButton(
                                onClick = {
                                    kapasitasText = presetW.toString()
                                    val nVal = inputSizeText.toIntOrNull() ?: 152
                                    jalankanPengujian(nVal, presetW)
                                },
                                enabled = !sedangMenguji,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 2.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "W=$presetW",
                                    fontSize = 10.sp,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }

                    if (pesanError.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = pesanError,
                            color = Color(0xFFD32F2F),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (sedangMenguji) {
                            Button(
                                onClick = {
                                    jobPengujian?.cancel()
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFD32F2F),
                                    contentColor = Color.White
                                )
                            ) {
                                Text("Hentikan", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Button(
                                onClick = {
                                    val n = inputSizeText.toIntOrNull()
                                    val w = kapasitasText.toIntOrNull()
                                    if (n == null || w == null) {
                                        pesanError = "Masukkan angka bulat yang valid untuk n dan W"
                                    } else {
                                        jalankanPengujian(n, w)
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BrandYellow,
                                    contentColor = TextBlack
                                )
                            ) {
                                Text("Jalankan Uji", fontWeight = FontWeight.Bold)
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                jobPengujian?.cancel()
                                daftarHasil.clear()
                                pesanError = ""
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Reset")
                        }
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Tabel Perbandingan Running Time",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TabelPerbandinganKnapsack(daftarHasil)
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Grafik Running Time",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    GrafikRunningTimeKnapsack(
                        data = daftarHasil,
                        warnaIteratif = warnaIteratif,
                        warnaRekursif = warnaRekursif
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun TabelPerbandinganKnapsack(data: List<HasilUjiKnapsack>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp))
            .clip(RoundedCornerShape(10.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SoftYellow)
                .padding(10.dp)
        ) {
            Text("n", Modifier.weight(0.14f), fontWeight = FontWeight.Bold, color = TextBlack, maxLines = 1, softWrap = false)
            Text("W", Modifier.weight(0.16f), fontWeight = FontWeight.Bold, color = TextBlack, maxLines = 1, softWrap = false)
            Text("Iteratif", Modifier.weight(0.24f), fontWeight = FontWeight.Bold, textAlign = TextAlign.End, color = TextBlack, maxLines = 1, softWrap = false)
            Text("Rekursif", Modifier.weight(0.24f), fontWeight = FontWeight.Bold, textAlign = TextAlign.End, color = TextBlack, maxLines = 1, softWrap = false)
            Text("Rasio", Modifier.weight(0.22f), fontWeight = FontWeight.Bold, textAlign = TextAlign.End, color = TextBlack, maxLines = 1, softWrap = false)
        }

        if (data.isEmpty()) {
            Text(
                text = "Tekan preset n atau W untuk mulai menguji",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodySmall,
                color = TextGray
            )
        } else {
            data.forEach { item ->
                val teksIter = item.waktuIteratif?.let { String.format(Locale.US, "%.2f", it) } ?: "-"
                val teksRek = when {
                    item.rekursifStackOverflow -> "Overflow"
                    item.waktuRekursif != null -> String.format(Locale.US, "%.2f", item.waktuRekursif)
                    else -> "-"
                }
                val teksRasio = if (
                    item.waktuIteratif != null &&
                    item.waktuIteratif > 0.0 &&
                    item.waktuRekursif != null
                ) {
                    String.format(Locale.US, "%.2fx", item.waktuRekursif / item.waktuIteratif)
                } else {
                    "-"
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Text(item.inputSize.toString(), Modifier.weight(0.14f), color = TextBlack, maxLines = 1, softWrap = false)
                    Text(item.kapasitasW.toString(), Modifier.weight(0.16f), color = TextBlack, maxLines = 1, softWrap = false)
                    Text(teksIter, Modifier.weight(0.24f), textAlign = TextAlign.End, color = TextBlack, maxLines = 1, softWrap = false)
                    Text(
                        text = teksRek,
                        modifier = Modifier.weight(0.24f),
                        textAlign = TextAlign.End,
                        color = if (item.rekursifStackOverflow) Color(0xFFD32F2F) else TextBlack,
                        maxLines = 1,
                        softWrap = false
                    )
                    Text(
                        text = teksRasio,
                        modifier = Modifier.weight(0.22f),
                        textAlign = TextAlign.End,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Composable
fun GrafikRunningTimeKnapsack(
    data: List<HasilUjiKnapsack>,
    warnaIteratif: Color,
    warnaRekursif: Color
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var panOffset by remember { mutableStateOf(Offset.Zero) }
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }

    fun ubahZoom(targetScale: Float) {
        val clampedScale = targetScale.coerceIn(1f, 50f)
        val paddingKiri = 16f
        val paddingBawah = 16f
        val lebarArea = (canvasSize.width - paddingKiri).coerceAtLeast(1f)
        val tinggiArea = (canvasSize.height - paddingBawah).coerceAtLeast(1f)
        val maxPanX = lebarArea * (clampedScale - 1f)
        val maxPanY = tinggiArea * (clampedScale - 1f)

        scale = clampedScale
        panOffset = if (clampedScale == 1f) {
            Offset.Zero
        } else {
            Offset(
                x = panOffset.x.coerceIn(-maxPanX, 0f),
                y = panOffset.y.coerceIn(0f, maxPanY)
            )
        }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LegendaGrafikItem(warna = warnaIteratif, label = "Iteratif O(n·W)")
            LegendaGrafikItem(warna = warnaRekursif, label = "Rekursif Memo O(n·W)")
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (data.isEmpty()) {
            if (scale != 1f || panOffset != Offset.Zero) {
                scale = 1f
                panOffset = Offset.Zero
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(color = BgLight, shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Belum ada data grafik",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGray
                )
            }
            return
        }

        val maxWaktu = data.maxOf {
            maxOf(it.waktuIteratif ?: 0.0, it.waktuRekursif ?: 0.0)
        }.coerceAtLeast(0.0001)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Maks tampil: ${String.format(Locale.US, "%.2f", maxWaktu / scale)} ms",
                style = MaterialTheme.typography.labelSmall,
                color = TextGray
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { ubahZoom(scale / 1.5f) },
                    enabled = scale > 1f,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    modifier = Modifier.height(30.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("-", fontWeight = FontWeight.Bold, color = TextBlack)
                }

                OutlinedButton(
                    onClick = { ubahZoom(1f) },
                    enabled = scale > 1f,
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    modifier = Modifier.height(30.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${String.format(Locale.US, "%.1f", scale)}x",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextBlack
                    )
                }

                OutlinedButton(
                    onClick = { ubahZoom(scale * 1.5f) },
                    enabled = scale < 50f,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    modifier = Modifier.height(30.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("+", fontWeight = FontWeight.Bold, color = TextBlack)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clipToBounds()
                .onSizeChanged { canvasSize = it }
                .pointerInput(canvasSize) {
                    val paddingKiri = 16f
                    val paddingBawah = 16f
                    val lebarArea = (canvasSize.width - paddingKiri).coerceAtLeast(1f)
                    val tinggiArea = (canvasSize.height - paddingBawah).coerceAtLeast(1f)

                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false)
                        do {
                            val event = awaitPointerEvent()
                            val zoomChange = event.calculateZoom()
                            val panChange = event.calculatePan()
                            val pointerCount = event.changes.count { it.pressed }

                            if (pointerCount > 1 || scale > 1f) {
                                val newScale = (scale * zoomChange).coerceIn(1f, 50f)
                                val maxPanX = lebarArea * (newScale - 1f)
                                val maxPanY = tinggiArea * (newScale - 1f)

                                scale = newScale
                                panOffset = if (newScale == 1f) {
                                    Offset.Zero
                                } else {
                                    Offset(
                                        x = (panOffset.x + panChange.x).coerceIn(-maxPanX, 0f),
                                        y = (panOffset.y + panChange.y).coerceIn(0f, maxPanY)
                                    )
                                }
                                event.changes.forEach {
                                    if (it.positionChanged()) it.consume()
                                }
                            }
                        } while (event.changes.any { it.pressed })
                    }
                }
        ) {
            val paddingKiri = 16f
            val paddingBawah = 16f
            val lebarArea = size.width - paddingKiri
            val tinggiArea = size.height - paddingBawah

            val jarakX = if (data.size > 1) lebarArea / (data.size - 1) else lebarArea / 2f

            fun gambarKurva(ambilNilai: (HasilUjiKnapsack) -> Double?, warna: Color) {
                val path = Path()
                var titikAwal = true

                data.forEachIndexed { index, item ->
                    val nilai = ambilNilai(item) ?: return@forEachIndexed
                    val baseX = if (data.size > 1) paddingKiri + (index * jarakX) else paddingKiri + jarakX
                    val baseY = tinggiArea - ((nilai / maxWaktu).toFloat() * (tinggiArea - 16f))

                    val x = paddingKiri + ((baseX - paddingKiri) * scale) + panOffset.x
                    val y = tinggiArea - ((tinggiArea - baseY) * scale) + panOffset.y

                    if (titikAwal) {
                        path.moveTo(x, y)
                        titikAwal = false
                    } else {
                        path.lineTo(x, y)
                    }

                    drawCircle(
                        color = warna,
                        radius = 8f,
                        center = Offset(x, y)
                    )
                }

                drawPath(
                    path = path,
                    color = warna,
                    style = Stroke(width = 5f, cap = StrokeCap.Round)
                )
            }

            gambarKurva({ it.waktuIteratif }, warnaIteratif)
            gambarKurva({ it.waktuRekursif }, warnaRekursif)

            drawLine(
                color = Color.LightGray,
                start = Offset(paddingKiri, 0f),
                end = Offset(paddingKiri, tinggiArea),
                strokeWidth = 3f
            )
            drawLine(
                color = Color.LightGray,
                start = Offset(paddingKiri, tinggiArea),
                end = Offset(size.width, tinggiArea),
                strokeWidth = 3f
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.forEach { item ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "n=${item.inputSize}",
                        fontSize = 10.sp,
                        maxLines = 1,
                        softWrap = false,
                        color = TextBlack
                    )
                    Text(
                        text = "W=${item.kapasitasW}",
                        fontSize = 10.sp,
                        maxLines = 1,
                        softWrap = false,
                        color = TextGray
                    )
                }
            }
        }
    }
}

@Composable
fun LegendaGrafikItem(warna: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(warna, CircleShape)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = TextBlack)
    }
}

@Composable
fun DashboardMetric(
    label: String,
    value: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            fontSize = 10.sp,
            color = TextGray
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.ExtraBold,
            color = color
        )
    }
}