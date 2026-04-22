package com.whowantstobeaqa.game.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.activity.compose.BackHandler
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whowantstobeaqa.game.model.Question
import com.whowantstobeaqa.game.ui.theme.CorrectGreen
import com.whowantstobeaqa.game.ui.theme.Gold
import com.whowantstobeaqa.game.ui.theme.IncorrectRed
import com.whowantstobeaqa.game.ui.theme.OptionBlue
import com.whowantstobeaqa.game.ui.theme.OptionSelectedBlue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.size
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.whowantstobeaqa.game.R

@Composable
fun GameScreen(
    question: Question,
    currentPrize: Int,
    selectedAnswerIndex: Int,
    isAnswerConfirmed: Boolean,
    isAnswerCorrect: Boolean,
    onAnswerSelected: (Int) -> Unit,
    onAnswerConfirmed: suspend () -> Unit,
    smokeTestAvailable: Boolean,
    askMentorAvailable: Boolean,
    onSmokeTest: () -> Unit,
    onAskMentor: () -> Unit,
    onBackToMenu: () -> Unit,
    availableOptions: List<Int> = listOf(0, 1, 2, 3),
    showToast: Boolean = false,
    toastMessage: String = "",
    currentQuestionNumber: Int = 1,
    totalQuestions: Int = 10
) {
    var showExitDialog by remember { mutableStateOf(false) }
    var showCoinFlip by remember { mutableStateOf(false) }
    var showGemSpin by remember { mutableStateOf(false) }
    
    // Handle back button press - show confirmation dialog
    BackHandler {
        showExitDialog = true
    }
    
    // Exit confirmation dialog
    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = {
                Text(
                    text = "Leave Game?",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to go back to the main menu? Your current progress will be lost.",
                    color = Color.White.copy(alpha = 0.9f)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitDialog = false
                        onBackToMenu()
                    }
                ) {
                    Text(
                        text = "Yes, Leave",
                        color = IncorrectRed,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showExitDialog = false }
                ) {
                    Text(
                        text = "Continue Playing",
                        color = Gold,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = Color.White,
            textContentColor = Color.White
        )
    }

    val coroutineScope = rememberCoroutineScope()
    
    // Animate question entry
    val questionVisible = remember { MutableTransitionState(false) }
    LaunchedEffect(question) {
        questionVisible.targetState = false
        delay(300)
        questionVisible.targetState = true
    }
    
    val scrollState = rememberScrollState()
    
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
        // Main content area
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            // Scrollable content area - takes up available space minus confirm button
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                        .verticalScroll(scrollState)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Game title
                    Text(
                        text = "QA QUEST",
                        color = Gold,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    // Question progress
                    Text(
                        text = "Question $currentQuestionNumber of $totalQuestions",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    
                    // Toast positioned above the prize
                    Toast(
                        visible = showToast,
                        message = toastMessage,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(bottom = 16.dp)
                    )
                    
                    Text(
                        text = "Rank: ${getPositionTitle(currentPrize)}",
                        color = Gold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                    
                    // Lifeline buttons
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 24.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FatesCoinButton(
                            enabled = smokeTestAvailable,
                            isFlipping = showCoinFlip,
                            onFlip = { showCoinFlip = true },
                            onFlipComplete = {
                                showCoinFlip = false
                                onSmokeTest()
                            },
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        AskMentorButton(
                            enabled = askMentorAvailable,
                            isSpinning = showGemSpin,
                            onSpin = { showGemSpin = true },
                            onSpinComplete = {
                                showGemSpin = false
                                onAskMentor()
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    
                    // Question card
                    AnimatedVisibility(
                        visibleState = questionVisible,
                        enter = fadeIn(animationSpec = tween(500)) +
                                slideInVertically(
                                    animationSpec = tween(500),
                                    initialOffsetY = { -40 }
                                )
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = question.text,
                                fontSize = 22.sp,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Options
                    val options = ('A'..'D').zip(question.options)
                    options.forEachIndexed { index, (letter, option) ->
                        AnimatedVisibility(
                            visible = questionVisible.targetState && (availableOptions.isEmpty() || availableOptions.contains(index)),
                            enter = fadeIn(animationSpec = tween(500, delayMillis = 500 + (index * 200))) +
                                    slideInVertically(
                                        animationSpec = tween(500, delayMillis = 500 + (index * 200)),
                                        initialOffsetY = { 40 }
                                    )
                        ) {
                            AnswerOption(
                                letter = letter,
                                text = option,
                                isSelected = selectedAnswerIndex == index,
                                isConfirmed = isAnswerConfirmed,
                                isCorrect = isAnswerConfirmed && index == question.correctAnswerIndex,
                                isIncorrect = isAnswerConfirmed && selectedAnswerIndex == index && !isAnswerCorrect,
                                onClick = { onAnswerSelected(index) }
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    
                    // Minimal bottom padding - just enough for scrolling comfort
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
            
            // Fixed confirm button area at the bottom
            if (selectedAnswerIndex != -1 && !isAnswerConfirmed) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.background)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = { 
                            coroutineScope.launch {
                                onAnswerConfirmed()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Gold),
                        modifier = Modifier
                            .fillMaxWidth(0.6f)
                            .height(50.dp)
                    ) {
                        Text(
                            text = "CONFIRM",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnswerOption(
    letter: Char,
    text: String,
    isSelected: Boolean,
    isConfirmed: Boolean,
    isCorrect: Boolean,
    isIncorrect: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isCorrect -> CorrectGreen
        isIncorrect -> IncorrectRed
        isSelected -> OptionSelectedBlue
        else -> OptionBlue
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !isConfirmed) { onClick() },
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        border = BorderStroke(width = if (isSelected) 2.dp else 1.dp, color = if (isSelected) Gold else Color.White)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$letter.",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun LifelineButton(
    text: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (enabled) Gold else Color.Gray,
            contentColor = Color.Black,
            disabledContainerColor = Color.Gray,
            disabledContentColor = Color.DarkGray
        ),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .height(40.dp)
            .padding(horizontal = 8.dp)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun Toast(
    visible: Boolean,
    message: String,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(300)) + 
                slideInVertically(
                    animationSpec = tween(500),
                    initialOffsetY = { it }
                ),
        exit = fadeOut(animationSpec = tween(300)) +
               slideOutVertically(
                   animationSpec = tween(500),
                   targetOffsetY = { it }
               )
    ) {
        Card(
            modifier = modifier
                .padding(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = CorrectGreen.copy(alpha = 0.9f)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = message,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
            )
        }
    }
}

private fun getPositionTitle(prize: Int): String {
    return when (prize) {
        0 -> "Newcomer"
        45000 -> "Junior QA Engineer"
        55000 -> "QA Engineer I"
        65000 -> "QA Engineer II"
        75000 -> "Senior QA Engineer"
        85000 -> "Senior QA Engineer II"
        95000 -> "Lead QA Engineer"
        110000 -> "QA Manager"
        125000 -> "Senior QA Manager"
        150000 -> "QA Director"
        200000 -> "VP of Quality"
        else -> "QA Professional"
    }
}

@Composable
fun FatesCoinButton(
    enabled: Boolean,
    isFlipping: Boolean,
    onFlip: () -> Unit,
    onFlipComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.anim_coin_flip))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        isPlaying = isFlipping,
        speed = 2.5f,
        iterations = 1,
        restartOnPlay = true
    )

    LaunchedEffect(isFlipping, progress) {
        if (isFlipping && progress >= 1f) {
            onFlipComplete()
        }
    }

    Button(
        onClick = onFlip,
        enabled = enabled && !isFlipping,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (enabled) Gold else Color.Gray,
            contentColor = Color.Black,
            disabledContainerColor = if (isFlipping) Gold else Color.Gray,
            disabledContentColor = if (isFlipping) Color.Black else Color.DarkGray
        ),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .height(40.dp)
            .padding(horizontal = 8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (isFlipping) {
                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier.size(32.dp)
                )
            } else {
                Text(
                    text = "Fate's Coin",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun AskMentorButton(
    enabled: Boolean,
    isSpinning: Boolean,
    onSpin: () -> Unit,
    onSpinComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.anim_gem_rotate))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        isPlaying = isSpinning,
        speed = 2.5f,
        iterations = 1,
        restartOnPlay = true
    )

    LaunchedEffect(isSpinning, progress) {
        if (isSpinning && progress >= 1f) {
            onSpinComplete()
        }
    }

    Button(
        onClick = onSpin,
        enabled = enabled && !isSpinning,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (enabled) Gold else Color.Gray,
            contentColor = Color.Black,
            disabledContainerColor = if (isSpinning) Gold else Color.Gray,
            disabledContentColor = if (isSpinning) Color.Black else Color.DarkGray
        ),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .height(40.dp)
            .padding(horizontal = 8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (isSpinning) {
                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier.size(32.dp)
                )
            } else {
                Text(
                    text = "Ask Mentor",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
        }
    }
}