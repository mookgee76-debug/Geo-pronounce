package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material.icons.filled.Translate
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AiPronunciationViewModel
import com.example.ui.AppTab
import com.example.ui.PronunciationViewModel
import com.example.ui.components.CityDetailSheet
import com.example.ui.components.IpaGuideSheet
import com.example.ui.components.StateDetailSheet
import com.example.ui.screens.CustomPronounceScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.TrickyCitiesScreen
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.Star
import com.example.ui.components.UpgradePaywallSheet
import com.example.ui.theme.AccentRed
import com.example.ui.theme.AmberSecondary
import com.example.ui.theme.MyApplicationTheme
import com.example.util.configureAppCheck

class MainActivity : ComponentActivity() {

    private val viewModel: PronunciationViewModel by viewModels()
    private val aiViewModel: AiPronunciationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure App Check with launch intent before any UI, ViewModel, or Firebase operations
        configureAppCheck(this, intent)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                MainAppScreen(viewModel = viewModel, aiViewModel = aiViewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(
    viewModel: PronunciationViewModel,
    aiViewModel: AiPronunciationViewModel
) {
    val currentTab by viewModel.currentTab.collectAsState()
    val isSpeaking by viewModel.ttsEngine.isSpeaking.collectAsState()
    val detailState by viewModel.detailState.collectAsState()
    val detailCity by viewModel.detailCity.collectAsState()
    val isProUser by viewModel.premiumManager.isProUser.collectAsState()
    val isPaywallVisible by viewModel.isPaywallVisible.collectAsState()
    val purchaseNotice by viewModel.premiumManager.purchaseSuccessNotice.collectAsState()
    var showIpaGuide by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(purchaseNotice) {
        val message = purchaseNotice ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(message)
        viewModel.premiumManager.clearPurchaseNotice()
    }

    // Handle back button to return to explore or close sheets
    BackHandler(enabled = isPaywallVisible || showIpaGuide || detailState != null || detailCity != null || currentTab != AppTab.EXPLORE) {
        when {
            isPaywallVisible -> viewModel.closePaywall()
            showIpaGuide -> showIpaGuide = false
            detailState != null -> viewModel.closeStateDetail()
            detailCity != null -> viewModel.closeCityDetail()
            currentTab != AppTab.EXPLORE -> viewModel.setTab(AppTab.EXPLORE)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    Surface(
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
                        color = if (isProUser) AmberSecondary.copy(alpha = 0.2f) else AmberSecondary,
                        modifier = Modifier
                            .padding(start = 12.dp)
                            .clickable { viewModel.openPaywall() }
                            .testTag("topbar_pro_badge")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = if (isProUser) AmberSecondary else MaterialTheme.colorScheme.surface,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = if (isProUser) "PRO" else "UPGRADE",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                                color = if (isProUser) AmberSecondary else MaterialTheme.colorScheme.surface
                            )
                        }
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Text(
                                text = "US",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "GeoPronounce",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = (-0.5).sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showIpaGuide = true },
                        modifier = Modifier.testTag("ipa_guide_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Translate,
                            contentDescription = "IPA Pronunciation Key",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (isSpeaking) {
                        IconButton(
                            onClick = { viewModel.ttsEngine.stop() },
                            modifier = Modifier.testTag("stop_speech_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.StopCircle,
                                contentDescription = "Stop Speech",
                                tint = AccentRed,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f),
                tonalElevation = 6.dp
            ) {
                NavigationBarItem(
                    selected = currentTab == AppTab.EXPLORE,
                    onClick = { viewModel.setTab(AppTab.EXPLORE) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == AppTab.EXPLORE) Icons.Filled.Explore else Icons.Outlined.Explore,
                            contentDescription = "Explore"
                        )
                    },
                    label = { Text("Explore") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_explore")
                )

                NavigationBarItem(
                    selected = currentTab == AppTab.TRICKY,
                    onClick = { viewModel.setTab(AppTab.TRICKY) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == AppTab.TRICKY) Icons.Filled.Psychology else Icons.Outlined.Psychology,
                            contentDescription = "Tricky Cities"
                        )
                    },
                    label = { Text("Tricky") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_tricky")
                )

                NavigationBarItem(
                    selected = currentTab == AppTab.QUIZ,
                    onClick = { viewModel.setTab(AppTab.QUIZ) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == AppTab.QUIZ) Icons.Filled.Quiz else Icons.Outlined.Quiz,
                            contentDescription = "Quiz"
                        )
                    },
                    label = { Text("Quiz") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_quiz")
                )

                NavigationBarItem(
                    selected = currentTab == AppTab.FLASHCARDS,
                    onClick = { viewModel.setTab(AppTab.FLASHCARDS) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == AppTab.FLASHCARDS) Icons.Filled.Style else Icons.Outlined.Style,
                            contentDescription = "Flashcards"
                        )
                    },
                    label = { Text("Cards") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_flashcards")
                )

                NavigationBarItem(
                    selected = currentTab == AppTab.CUSTOM,
                    onClick = { viewModel.setTab(AppTab.CUSTOM) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == AppTab.CUSTOM) Icons.Filled.RecordVoiceOver else Icons.Outlined.RecordVoiceOver,
                            contentDescription = "Pronounce Any"
                        )
                    },
                    label = { Text("Custom") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_custom")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = currentTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "tab_transition"
            ) { targetTab ->
                when (targetTab) {
                    AppTab.EXPLORE -> ExploreScreen(viewModel = viewModel)
                    AppTab.TRICKY -> TrickyCitiesScreen(viewModel = viewModel)
                    AppTab.QUIZ -> QuizScreen(viewModel = viewModel)
                    AppTab.FLASHCARDS -> FlashcardsScreen(viewModel = viewModel)
                    AppTab.CUSTOM -> CustomPronounceScreen(
                        viewModel = viewModel,
                        aiViewModel = aiViewModel
                    )
                }
            }
        }

        // State Details Modal Bottom Sheet
        detailState?.let { state ->
            StateDetailSheet(
                state = state,
                onDismiss = { viewModel.closeStateDetail() },
                onPlayAudio = { viewModel.playAudio(it) },
                onPlaySlowAudio = { viewModel.playSlowAudio(it) }
            )
        }

        // City Details Modal Bottom Sheet
        detailCity?.let { city ->
            CityDetailSheet(
                city = city,
                onDismiss = { viewModel.closeCityDetail() },
                onPlayAudio = { viewModel.playAudio(it) },
                onPlaySlowAudio = { viewModel.playSlowAudio(it) }
            )
        }

        // IPA Pronunciation Key Sheet
        if (showIpaGuide) {
            IpaGuideSheet(
                onDismiss = { showIpaGuide = false }
            )
        }

        // Pro Upgrade Paywall Sheet
        if (isPaywallVisible) {
            UpgradePaywallSheet(
                onDismiss = { viewModel.closePaywall() },
                onPurchase = { viewModel.purchasePlan(it) },
                onRestore = { viewModel.restorePurchases() }
            )
        }
    }
}
