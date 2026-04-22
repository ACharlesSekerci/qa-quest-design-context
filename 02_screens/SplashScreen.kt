package com.whowantstobeaqa.game.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close

import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.whowantstobeaqa.game.R
import com.whowantstobeaqa.game.ui.theme.Gold
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.ui.platform.LocalContext
import android.content.Intent
import android.net.Uri
import com.google.android.play.core.review.ReviewManagerFactory

@Composable
fun SplashScreen(
    onStartGame: (Set<String>?) -> Unit,
    getSavedCategories: () -> Set<String>? = { null },
    getSavedInterviewRole: () -> String? = { null },
    getSavedInterviewDifficulty: () -> String? = { null },
    getSavedInterviewLanguage: () -> String? = { null },
    getSavedCareerCategories: () -> Set<String>? = { null },
    onShowAchievements: () -> Unit = {},
    onShowLearning: () -> Unit = {},
    onStartInterview: (com.whowantstobeaqa.game.model.InterviewConfig) -> Unit = {},
    onStartCareer: (Set<String>?) -> Unit = {},
    onStartChaos: () -> Unit = {},
    achievementManager: com.whowantstobeaqa.game.managers.AchievementManager? = null,
    skipAnimations: Boolean = false
) {
    // Get context and activity at the Composable level
    val context = androidx.compose.ui.platform.LocalContext.current
    val activity = context as? android.app.Activity
    // If skipping animations, start with everything visible
    var showTitle by remember { mutableStateOf(skipAnimations) }
    var showButton by remember { mutableStateOf(skipAnimations) }
    var showLogo by remember { mutableStateOf(skipAnimations) }
    var showInfoButton by remember { mutableStateOf(skipAnimations) }
    var showInfoPopup by remember { mutableStateOf(false) }
    var showGameModePopup by remember { mutableStateOf(false) }
    var showInterviewModePopup by remember { mutableStateOf(false) }
    var showCareerModePopup by remember { mutableStateOf(false) }
    
    // Animation effects
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )
    
    // Start animations with a slight delay (only if not skipping)
    LaunchedEffect(key1 = skipAnimations) {
        if (!skipAnimations) {
            showLogo = true
            delay(500)
            showTitle = true
            delay(1000)
            showInfoButton = true
            delay(500)
            showButton = true
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0D1B2A),
                        Color(0xFF1B263B),
                        Color(0xFF0D1B2A)
                    )
                )
            )
    ) {
        // Hint button in top-right corner with proper status bar padding
        AnimatedVisibility(
            visible = showInfoButton,
            enter = fadeIn(animationSpec = tween(800)),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(16.dp)
        ) {
            Button(
                onClick = { showInfoPopup = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(40.dp)
            ) {
                Text(
                    text = "QUEST GUIDE",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        
        // Main content (centered)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 48.dp)
        ) {
            AnimatedVisibility(
                visible = showLogo,
                enter = fadeIn(animationSpec = tween(1000))
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.scale(scale)
                ) {
                    // Gold glow behind the sword
                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        Gold.copy(alpha = 0.25f),
                                        Gold.copy(alpha = 0.08f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )

                    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.anim_sword))
                    LottieAnimation(
                        composition = composition,
                        iterations = LottieConstants.IterateForever,
                        modifier = Modifier.size(120.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            AnimatedVisibility(
                visible = showTitle,
                enter = fadeIn(animationSpec = tween(1500))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "QA QUEST",
                        color = Gold,
                        fontSize = 42.sp,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.scale(scale)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Your Software Testing Adventure",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Buttons section
            AnimatedVisibility(visible = showButton) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = { showCareerModePopup = true },
                        colors = ButtonDefaults.buttonColors(containerColor = Gold),
                        modifier = Modifier.size(width = 240.dp, height = 60.dp)
                    ) {
                        Text(
                            text = "CAREER QUEST",
                            color = Color.Black,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    Button(
                        onClick = { onStartChaos() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF8C00).copy(alpha = 0.15f),
                            contentColor = Color(0xFFFF8C00)
                        ),
                        border = BorderStroke(2.dp, Color(0xFFFF8C00)),
                        modifier = Modifier.size(width = 240.dp, height = 50.dp)
                    ) {
                        Text(
                            text = "⚔️ QA in Chaos",
                            color = Color(0xFFFF8C00),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    Button(
                        onClick = { showGameModePopup = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Gold
                        ),
                        border = BorderStroke(2.dp, Gold),
                        modifier = Modifier.size(width = 240.dp, height = 50.dp)
                    ) {
                        Text(
                            text = "Quick Challenge",
                            color = Gold,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    Button(
                        onClick = { showInterviewModePopup = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Gold
                        ),
                        border = BorderStroke(2.dp, Gold),
                        modifier = Modifier.size(width = 240.dp, height = 50.dp)
                    ) {
                        Text(
                            text = "Interview Trial",
                            color = Gold,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    Button(
                        onClick = { onShowLearning() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Gold
                        ),
                        border = BorderStroke(2.dp, Gold),
                        modifier = Modifier.size(width = 240.dp, height = 50.dp)
                    ) {
                        Text(
                            text = "Study Camp",
                            color = Gold,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    Button(
                        onClick = { onShowAchievements() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Gold
                        ),
                        border = BorderStroke(2.dp, Gold),
                        modifier = Modifier.size(width = 240.dp, height = 50.dp)
                    ) {
                        Text(
                            text = "Trophies",
                            color = Gold,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                }
            }
        }
        
        // Footer links (Privacy Policy, Terms, Rate Us)
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Privacy Policy
            Text(
                text = "Privacy",
                color = Color.Gray,
                fontSize = 12.sp,
                modifier = Modifier.clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://acharlessekerci.github.io/qa-millionaire-legal/privacy-policy.html"))
                    context.startActivity(intent)
                }
            )
            
            Text(text = "|", color = Color.Gray, fontSize = 12.sp)
            
            // Terms of Service
            Text(
                text = "Terms",
                color = Color.Gray,
                fontSize = 12.sp,
                modifier = Modifier.clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://acharlessekerci.github.io/qa-millionaire-legal/terms-of-service.html"))
                    context.startActivity(intent)
                }
            )
            
            Text(text = "|", color = Color.Gray, fontSize = 12.sp)
            
            // Rate Us - In-App Review
            Text(
                text = "Rate Us",
                color = Gold,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    activity?.let { act ->
                        val reviewManager = ReviewManagerFactory.create(act)
                        val requestReviewFlow = reviewManager.requestReviewFlow()
                        requestReviewFlow.addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val reviewInfo = task.result
                                reviewManager.launchReviewFlow(act, reviewInfo)
                            } else {
                                // Fallback: Open Play Store directly
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.whowantstobeaqa.game"))
                                act.startActivity(intent)
                            }
                        }
                    }
                }
            )
        }
        
        // Info popup overlay
        if (showInfoPopup) {
            GameInfoPopup(onDismiss = { showInfoPopup = false })
        }
        
        // Game Mode selection popup
        if (showGameModePopup) {
            GameModeSelectionPopup(
                onDismiss = { showGameModePopup = false },
                onModeSelected = { selectedTags ->
                    showGameModePopup = false
                    onStartGame(selectedTags)
                },
                savedCategories = getSavedCategories()
            )
        }
        
        // Interview Practice mode selection popup
        if (showInterviewModePopup) {
            InterviewModeSelectionPopup(
                onDismiss = { showInterviewModePopup = false },
                onStartInterview = { config ->
                    showInterviewModePopup = false
                    onStartInterview(config)
                },
                savedRole = getSavedInterviewRole(),
                savedDifficulty = getSavedInterviewDifficulty(),
                savedLanguage = getSavedInterviewLanguage()
            )
        }
        
        // Career Mode selection popup
        if (showCareerModePopup) {
            CareerModeSelectionPopup(
                onDismiss = { showCareerModePopup = false },
                onStartCareer = { selectedCategories ->
                    showCareerModePopup = false
                    onStartCareer(selectedCategories)
                },
                savedCategories = getSavedCareerCategories()
            )
        }
    }
}

@Composable
fun GameInfoPopup(onDismiss: () -> Unit) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF0D1B2A) // Dark blue background
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Header with close button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Quest Guide",
                        color = Gold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Scrollable content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    InfoSection(
                        title = "Welcome, Adventurer",
                        content = "You stand at the gates of QA Quest — an adventure through the vast world of software testing. 30+ realms of knowledge await. Your mission: conquer them all and rise to the top."
                    )
                    
                    InfoSection(
                        title = "Career Quest — The Main Journey",
                        content = """
                            Your path from recruit to legend:
                            
                            Junior QA → Mid QA → Senior QA → QA Lead → QA Manager → QA Director
                            
                            - Face 6 questions at each rank
                            - Answer 4 of 6 correctly to earn your promotion
                            - Manager & Director ranks demand 5 of 6 — only the best advance
                            - A wrong answer won't end your journey — but it could cost you the promotion
                            - Choose your quest tools carefully — once used, they're gone for the entire climb
                        """.trimIndent()
                    )
                    
                    InfoSection(
                        title = "Quick Challenge — Side Quest",
                        content = """
                            Not ready for the full journey? Take a quick detour.
                            
                            - Pick one or more topics to focus on
                            - Face 10 questions of increasing difficulty
                            - But beware — one wrong answer and the challenge is over
                            - Perfect for sharpening a specific skill before the real quest
                        """.trimIndent()
                    )
                    
                    InfoSection(
                        title = "Interview Trial — The Proving Grounds",
                        content = """
                            The ultimate test of your abilities.
                            
                            - Choose your target role: QA Engineer, SDET, Automation Lead, or Test Manager
                            - Face timed questions — the clock is your enemy
                            - Select your difficulty: Entry, Mid, or Senior level
                            - Score 70% or higher to earn the coveted Job Offer
                            - Fail, and you can always try again — every champion falls before they rise
                        """.trimIndent()
                    )
                    
                    QAToolsSection()
                    
                    InfoSection(
                        title = "Study Camp — Train Between Battles",
                        content = "Every wrong answer is a lesson. Visit Study Camp to review your mistakes, understand the correct answers, and come back stronger for your next quest."
                    )
                    
                    InfoSection(
                        title = "Wisdom for the Road",
                        content = """
                            - Read every question carefully — in QA, the details matter most
                            - Don't waste your quest tools on easy questions — save them for when it counts
                            - Visit Study Camp often — the best QA champions never stop learning
                            - Mix different topics in Quick Challenge to discover your weak spots
                            
                            And remember... Will of "D" Still Alive and With You
                        """.trimIndent()
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Got it button with extra bottom padding to avoid phone navigation area
                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = Gold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(
                            text = "LET'S GO!",
                            color = Color.Black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    // Extra bottom padding to ensure button is always accessible
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun InfoSection(title: String, content: String) {
    Column(modifier = Modifier.padding(bottom = 20.dp)) {
        Text(
            text = title,
            color = Gold,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = content,
            color = Color.White,
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
    }
}

@Composable
fun QAToolsSection() {
    Column(modifier = Modifier.padding(bottom = 20.dp)) {
        Text(
            text = "Quest Tools — Your Arsenal",
            color = Gold,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Every adventurer carries tools. Use them wisely — each can only be used ONCE per quest.",
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 13.sp,
            lineHeight = 18.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        Column {
            Button(
                onClick = { },
                enabled = true,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .height(40.dp)
                    .padding(bottom = 4.dp)
            ) {
                Text(
                    text = "Fate's Coin",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            Text(
                text = "Flip Fate's Coin — instantly eliminates 2 wrong answers, narrowing your odds to 50/50.",
                color = Color.White,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            Button(
                onClick = { },
                enabled = true,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .height(40.dp)
                    .padding(bottom = 4.dp)
            ) {
                Text(
                    text = "Ask Mentor",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            Text(
                text = "Call on your Mentor for guidance — they'll highlight the answer they believe is correct. Trust their experience, but remember — even mentors can be wrong sometimes.",
                color = Color.White,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun GameModeSelectionPopup(
    onDismiss: () -> Unit,
    onModeSelected: (Set<String>) -> Unit,
    savedCategories: Set<String>? = null
) {
    var selectedTags by remember { 
        mutableStateOf(savedCategories ?: emptySet()) 
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF0D1B2A) // Dark blue background
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Choose Your Challenge",
                        color = Gold,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))

                val toggleTag = { tag: String ->
                    selectedTags = if (selectedTags.contains(tag)) {
                        selectedTags - tag
                    } else {
                        selectedTags + tag
                    }
                }

                CareerCategorySection(
                    title = "Programming",
                    categories = listOf(
                        "java" to "Java", "python" to "Python", "sql" to "SQL",
                        "javascript" to "JavaScript", "csharp" to "C#",
                        "kotlin" to "Kotlin", "swift" to "Swift"
                    ),
                    selectedCategories = selectedTags,
                    onCategoryToggle = toggleTag
                )

                Spacer(modifier = Modifier.height(12.dp))

                CareerCategorySection(
                    title = "Testing Tools",
                    categories = listOf(
                        "selenium" to "Selenium", "postman" to "Postman",
                        "git" to "Git", "jira" to "Jira",
                        "junit" to "JUnit", "testng" to "TestNG"
                    ),
                    selectedCategories = selectedTags,
                    onCategoryToggle = toggleTag
                )

                Spacer(modifier = Modifier.height(12.dp))

                CareerCategorySection(
                    title = "Automation Frameworks",
                    categories = listOf(
                        "cypress" to "Cypress", "playwright" to "Playwright",
                        "appium" to "Appium", "cucumber" to "Cucumber"
                    ),
                    selectedCategories = selectedTags,
                    onCategoryToggle = toggleTag
                )

                Spacer(modifier = Modifier.height(12.dp))

                CareerCategorySection(
                    title = "DevOps & Cloud",
                    categories = listOf(
                        "docker" to "Docker", "kubernetes" to "Kubernetes",
                        "jenkins" to "Jenkins", "aws" to "AWS",
                        "cicd" to "CI/CD"
                    ),
                    selectedCategories = selectedTags,
                    onCategoryToggle = toggleTag
                )

                Spacer(modifier = Modifier.height(12.dp))

                CareerCategorySection(
                    title = "Specialized Testing",
                    categories = listOf(
                        "manual-testing" to "Manual Testing",
                        "api-testing" to "API Testing", "performance-testing" to "Performance",
                        "security-testing" to "Security", "graphql" to "GraphQL"
                    ),
                    selectedCategories = selectedTags,
                    onCategoryToggle = toggleTag
                )

                Spacer(modifier = Modifier.height(12.dp))

                CareerCategorySection(
                    title = "Knowledge & More",
                    categories = listOf(
                        "istqb" to "ISTQB", "agile" to "Agile QA",
                        "salesforce" to "Salesforce",
                        "mongodb" to "MongoDB", "linux" to "Linux",
                        "networking" to "Networking"
                    ),
                    selectedCategories = selectedTags,
                    onCategoryToggle = toggleTag
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Mix and match topics to build your custom quest!",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { 
                        if (selectedTags.isNotEmpty()) {
                            onModeSelected(selectedTags)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedTags.isNotEmpty()) Gold else Color.Gray,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = selectedTags.isNotEmpty()
                ) {
                    Text(
                        text = if (selectedTags.isEmpty()) "SELECT CATEGORIES" else "BEGIN CHALLENGE",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selectedTags.isNotEmpty()) Color.Black else Color.White.copy(alpha = 0.7f)
                    )
                }

                Spacer(modifier = Modifier.height(64.dp))
            }
        }
    }
}

/**
 * Interview Practice Mode Selection Popup
 * Allows users to select their target role and difficulty level
 */
@Composable
fun InterviewModeSelectionPopup(
    onDismiss: () -> Unit,
    onStartInterview: (com.whowantstobeaqa.game.model.InterviewConfig) -> Unit,
    savedRole: String? = null,
    savedDifficulty: String? = null,
    savedLanguage: String? = null
) {
    val initialRole = savedRole?.let { name ->
        try { com.whowantstobeaqa.game.model.InterviewRole.valueOf(name) } catch (_: Exception) { null }
    } ?: com.whowantstobeaqa.game.model.InterviewRole.MANUAL_TESTER

    val initialDifficulty = savedDifficulty?.let { name ->
        try { com.whowantstobeaqa.game.model.InterviewDifficulty.valueOf(name) } catch (_: Exception) { null }
    } ?: com.whowantstobeaqa.game.model.InterviewDifficulty.EASY

    val initialLanguage = savedLanguage?.let { name ->
        try { com.whowantstobeaqa.game.model.CodingLanguage.valueOf(name) } catch (_: Exception) { null }
    }

    var selectedRole by remember { mutableStateOf(initialRole) }
    var selectedDifficulty by remember { mutableStateOf(initialDifficulty) }
    var selectedCodingLanguage by remember { mutableStateOf(initialLanguage) }
    
    // Check if role requires coding language and get available options
    val tempConfig = com.whowantstobeaqa.game.model.InterviewConfig(selectedRole, selectedDifficulty)
    val requiresCoding = tempConfig.requiresCodingLanguage
    val availableLanguages = tempConfig.availableCodingLanguages
    
    // Auto-select first available language when role changes
    LaunchedEffect(selectedRole) {
        if (requiresCoding && availableLanguages.isNotEmpty()) {
            if (selectedCodingLanguage == null || selectedCodingLanguage !in availableLanguages) {
                selectedCodingLanguage = availableLanguages.first()
            }
        } else {
            selectedCodingLanguage = null
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF0D1B2A) // Dark blue background
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Interview Trial",
                        color = Gold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Face a real technical interview challenge!",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Role Selection Section
                InterviewRoleSection(
                    selectedRole = selectedRole,
                    onRoleSelected = { selectedRole = it }
                )
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Difficulty Selection Section
                InterviewDifficultySection(
                    selectedDifficulty = selectedDifficulty,
                    onDifficultySelected = { selectedDifficulty = it }
                )
                
                // Coding Language Selection (only if role requires it)
                if (requiresCoding && availableLanguages.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    InterviewCodingLanguageSection(
                        availableLanguages = availableLanguages,
                        selectedLanguage = selectedCodingLanguage,
                        onLanguageSelected = { selectedCodingLanguage = it }
                    )
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Interview Details Card
                InterviewDetailsCard(
                    role = selectedRole,
                    difficulty = selectedDifficulty,
                    codingLanguage = selectedCodingLanguage
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Start Interview button
                Button(
                    onClick = {
                        val config = com.whowantstobeaqa.game.model.InterviewConfig(
                            role = selectedRole,
                            difficulty = selectedDifficulty,
                            codingLanguage = selectedCodingLanguage
                        )
                        onStartInterview(config)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = "BEGIN TRIAL",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = "Score 70%+ to earn the Job Offer!",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun InterviewRoleSection(
    selectedRole: com.whowantstobeaqa.game.model.InterviewRole,
    onRoleSelected: (com.whowantstobeaqa.game.model.InterviewRole) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        border = BorderStroke(1.dp, Gold.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            // Section header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "[ROLE]",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = "Select Position",
                    color = Gold,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            // Role options
            Column(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            ) {
                com.whowantstobeaqa.game.model.InterviewRole.entries.forEach { role ->
                    InterviewRoleRow(
                        role = role,
                        isSelected = selectedRole == role,
                        onSelect = { onRoleSelected(role) }
                    )
                    if (role != com.whowantstobeaqa.game.model.InterviewRole.entries.last()) {
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun InterviewRoleRow(
    role: com.whowantstobeaqa.game.model.InterviewRole,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(vertical = 8.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = role.displayName,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = role.description,
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 11.sp
            )
        }
        
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(
                selectedColor = Gold,
                unselectedColor = Color.White
            )
        )
    }
}

@Composable
fun InterviewDifficultySection(
    selectedDifficulty: com.whowantstobeaqa.game.model.InterviewDifficulty,
    onDifficultySelected: (com.whowantstobeaqa.game.model.InterviewDifficulty) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        border = BorderStroke(1.dp, Gold.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            // Section header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "[LVL]",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = "Select Difficulty",
                    color = Gold,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            // Difficulty options
            Column(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            ) {
                com.whowantstobeaqa.game.model.InterviewDifficulty.entries.forEach { difficulty ->
                    InterviewDifficultyRow(
                        difficulty = difficulty,
                        isSelected = selectedDifficulty == difficulty,
                        onSelect = { onDifficultySelected(difficulty) }
                    )
                    if (difficulty != com.whowantstobeaqa.game.model.InterviewDifficulty.entries.last()) {
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun InterviewDifficultyRow(
    difficulty: com.whowantstobeaqa.game.model.InterviewDifficulty,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    val difficultyColor = when (difficulty) {
        com.whowantstobeaqa.game.model.InterviewDifficulty.EASY -> Color(0xFF4CAF50) // Green
        com.whowantstobeaqa.game.model.InterviewDifficulty.MEDIUM -> Color(0xFFFF9800) // Orange
        com.whowantstobeaqa.game.model.InterviewDifficulty.HARD -> Color(0xFFF44336) // Red
    }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(vertical = 8.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Difficulty indicator
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(difficultyColor, CircleShape)
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = difficulty.displayName,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = difficulty.description,
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 11.sp
            )
        }
        
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(
                selectedColor = Gold,
                unselectedColor = Color.White
            )
        )
    }
}

@Composable
fun InterviewCodingLanguageSection(
    availableLanguages: List<com.whowantstobeaqa.game.model.CodingLanguage>,
    selectedLanguage: com.whowantstobeaqa.game.model.CodingLanguage?,
    onLanguageSelected: (com.whowantstobeaqa.game.model.CodingLanguage) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        border = BorderStroke(1.dp, Gold.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            // Section header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "[</>]",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = "Select Language",
                    color = Gold,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Text(
                text = "Which programming language will you use?",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Language options
            Column(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            ) {
                availableLanguages.forEach { language ->
                    InterviewLanguageRow(
                        language = language,
                        isSelected = selectedLanguage == language,
                        onSelect = { onLanguageSelected(language) }
                    )
                    if (language != availableLanguages.last()) {
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun InterviewLanguageRow(
    language: com.whowantstobeaqa.game.model.CodingLanguage,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    val languageColor = when (language) {
        com.whowantstobeaqa.game.model.CodingLanguage.JAVA -> Color(0xFFE76F00) // Java orange
        com.whowantstobeaqa.game.model.CodingLanguage.PYTHON -> Color(0xFF3776AB) // Python blue
        com.whowantstobeaqa.game.model.CodingLanguage.JAVASCRIPT -> Color(0xFFF7DF1E) // JS yellow
        com.whowantstobeaqa.game.model.CodingLanguage.CSHARP -> Color(0xFF68217A) // C# purple
        com.whowantstobeaqa.game.model.CodingLanguage.KOTLIN -> Color(0xFF7F52FF) // Kotlin purple
        com.whowantstobeaqa.game.model.CodingLanguage.SWIFT -> Color(0xFFFA7343) // Swift orange
    }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(vertical = 8.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Language indicator
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(languageColor, CircleShape)
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Text(
            text = language.displayName,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(
                selectedColor = Gold,
                unselectedColor = Color.White
            )
        )
    }
}

@Composable
fun InterviewDetailsCard(
    role: com.whowantstobeaqa.game.model.InterviewRole,
    difficulty: com.whowantstobeaqa.game.model.InterviewDifficulty,
    codingLanguage: com.whowantstobeaqa.game.model.CodingLanguage? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Gold.copy(alpha = 0.1f)
        ),
        border = BorderStroke(1.dp, Gold.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Interview Details",
                color = Gold,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InterviewDetailItem(
                    label = "Questions",
                    value = "${difficulty.totalQuestions}"
                )
                InterviewDetailItem(
                    label = "Time/Question",
                    value = "${difficulty.timePerQuestionSeconds}s"
                )
                InterviewDetailItem(
                    label = "Pass Rate",
                    value = "${difficulty.passThresholdPercent}%"
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "Position: ${role.displayName}",
                color = Color.White,
                fontSize = 13.sp
            )
            if (codingLanguage != null) {
                Text(
                    text = "Language: ${codingLanguage.displayName}",
                    color = Color.White,
                    fontSize = 13.sp
                )
            }
            Text(
                text = "Difficulty: ${difficulty.displayName}",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun InterviewDetailItem(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = Gold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 11.sp
        )
    }
}

/**
 * Career Mode Selection Popup
 * Allows users to select categories for the QA Career Ladder mode
 */
@Composable
fun CareerModeSelectionPopup(
    onDismiss: () -> Unit,
    onStartCareer: (Set<String>?) -> Unit,
    savedCategories: Set<String>? = null
) {
    // Category sections similar to GameModeSelectionPopup
    val programmingCategories = listOf(
        "java" to "Java",
        "python" to "Python",
        "sql" to "SQL",
        "javascript" to "JavaScript",
        "csharp" to "C#",
        "kotlin" to "Kotlin",
        "swift" to "Swift"
    )
    
    val testingCategories = listOf(
        "selenium" to "Selenium",
        "cypress" to "Cypress",
        "playwright" to "Playwright",
        "appium" to "Appium",
        "postman" to "Postman",
        "cucumber" to "Cucumber",
        "junit" to "JUnit",
        "testng" to "TestNG"
    )

    val specializedCategories = listOf(
        "manual-testing" to "Manual Testing",
        "api-testing" to "API Testing",
        "performance-testing" to "Performance Testing",
        "security-testing" to "Security Testing",
        "graphql" to "GraphQL"
    )

    val devopsCategories = listOf(
        "docker" to "Docker",
        "kubernetes" to "Kubernetes",
        "jenkins" to "Jenkins",
        "aws" to "AWS",
        "cicd" to "CI/CD",
        "git" to "Git"
    )
    
    val fundamentalCategories = listOf(
        "istqb" to "ISTQB Foundation",
        "agile" to "Agile & Scrum",
        "salesforce" to "Salesforce",
        "mongodb" to "MongoDB",
        "linux" to "Linux",
        "networking" to "Networking"
    )
    
    var selectedCategories by remember { 
        mutableStateOf(savedCategories ?: emptySet())
    }
    
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(16.dp)
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1B263B)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Career Quest",
                        color = Gold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.align(Alignment.Center)
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.align(Alignment.CenterEnd)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Rise Through the QA Ranks!",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Text(
                    text = "Junior -> Mid -> Senior -> Lead -> Manager -> Director",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Programming section
                CareerCategorySection(
                    title = "Programming",
                    categories = programmingCategories,
                    selectedCategories = selectedCategories,
                    onCategoryToggle = { category ->
                        selectedCategories = if (selectedCategories.contains(category)) {
                            selectedCategories - category
                        } else {
                            selectedCategories + category
                        }
                    }
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Testing Tools section
                CareerCategorySection(
                    title = "Testing Tools",
                    categories = testingCategories,
                    selectedCategories = selectedCategories,
                    onCategoryToggle = { category ->
                        selectedCategories = if (selectedCategories.contains(category)) {
                            selectedCategories - category
                        } else {
                            selectedCategories + category
                        }
                    }
                )
                
                Spacer(modifier = Modifier.height(12.dp))

                // Specialized Testing section
                CareerCategorySection(
                    title = "Specialized Testing",
                    categories = specializedCategories,
                    selectedCategories = selectedCategories,
                    onCategoryToggle = { category ->
                        selectedCategories = if (selectedCategories.contains(category)) {
                            selectedCategories - category
                        } else {
                            selectedCategories + category
                        }
                    }
                )
                
                Spacer(modifier = Modifier.height(12.dp))

                // DevOps & Cloud section
                CareerCategorySection(
                    title = "DevOps & Cloud",
                    categories = devopsCategories,
                    selectedCategories = selectedCategories,
                    onCategoryToggle = { category ->
                        selectedCategories = if (selectedCategories.contains(category)) {
                            selectedCategories - category
                        } else {
                            selectedCategories + category
                        }
                    }
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Knowledge & More section
                CareerCategorySection(
                    title = "Knowledge & More",
                    categories = fundamentalCategories,
                    selectedCategories = selectedCategories,
                    onCategoryToggle = { category ->
                        selectedCategories = if (selectedCategories.contains(category)) {
                            selectedCategories - category
                        } else {
                            selectedCategories + category
                        }
                    }
                )
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Info text
                Text(
                    text = "6 questions per rank | Pass 4/6 to advance",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Start Career button
                Button(
                    onClick = { 
                        // Extra safeguard - only start if categories are selected
                        if (selectedCategories.isNotEmpty()) {
                            onStartCareer(selectedCategories)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategories.isNotEmpty()) Gold else Color.Gray,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = selectedCategories.isNotEmpty()
                ) {
                    Text(
                        text = if (selectedCategories.isEmpty()) "SELECT CATEGORIES" else "BEGIN QUEST",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selectedCategories.isNotEmpty()) Color.Black else Color.White.copy(alpha = 0.7f)
                    )
                }
                
                // Extra bottom padding to ensure button is above phone navigation area
                Spacer(modifier = Modifier.height(64.dp))
            }
        }
    }
}

@Composable
fun CareerCategorySection(
    title: String,
    categories: List<Pair<String, String>>,
    selectedCategories: Set<String>,
    onCategoryToggle: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            color = Gold,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        // Create rows of 3 categories
        categories.chunked(3).forEach { rowCategories ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowCategories.forEach { (id, name) ->
                    val isSelected = selectedCategories.contains(id)
                    
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onCategoryToggle(id) },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Gold.copy(alpha = 0.2f) else Color(0xFF2A3A4A)
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) Gold else Color.White.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = name,
                            color = if (isSelected) Gold else Color.White,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            textAlign = TextAlign.Center,
                            lineHeight = 14.sp,
                            modifier = Modifier
                                .padding(vertical = 8.dp, horizontal = 4.dp)
                                .fillMaxWidth()
                        )
                    }
                }
                
                // Fill remaining space if row has less than 3 items
                repeat(3 - rowCategories.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}