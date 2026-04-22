package com.whowantstobeaqa.game.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whowantstobeaqa.game.model.Question
import com.whowantstobeaqa.game.ui.theme.Gold
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding

@Composable
fun LoseScreen(
    safePointAmount: Int,
    onPlayAgain: () -> Unit,
    onBackToMenu: () -> Unit,
    failedQuestion: Question? = null
) {
    var showContent by remember { mutableStateOf(false) }
    var showMessage by remember { mutableStateOf(false) }
    var showAmount by remember { mutableStateOf(false) }
    var showCorrectAnswer by remember { mutableStateOf(false) }
    var showButtons by remember { mutableStateOf(false) }

    LaunchedEffect(key1 = true) {
        showContent = true
        delay(300)

        if (failedQuestion != null) {
            showCorrectAnswer = true
            delay(2500)
        }

        showMessage = true
        delay(1000)

        showAmount = true
        delay(1500)

        showButtons = true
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
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = showContent,
            enter = fadeIn(animationSpec = tween(1000))
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(24.dp)
            ) {
                AnimatedVisibility(
                    visible = showMessage,
                    enter = fadeIn(animationSpec = tween(1000)) +
                            slideInVertically(
                                animationSpec = tween(1000),
                                initialOffsetY = { -50 }
                            )
                ) {
                    Text(
                        text = "QUEST FAILED",
                        color = Color.White,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                AnimatedVisibility(
                    visible = showAmount,
                    enter = fadeIn(animationSpec = tween(1000))
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    ) {
                        Text(
                            text = if (safePointAmount == 0) {
                                "Your quest ends here..."
                            } else {
                                "You made it to question ${getQuestionNumber(safePointAmount)}"
                            },
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = getPositionTitle(safePointAmount),
                            color = Gold,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                failedQuestion?.let { question ->
                    Spacer(modifier = Modifier.height(32.dp))

                    AnimatedVisibility(
                        visible = showCorrectAnswer,
                        enter = fadeIn(animationSpec = tween(800)) +
                                slideInVertically(
                                    animationSpec = tween(800),
                                    initialOffsetY = { -30 }
                                )
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.1f)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(20.dp)
                            ) {
                                Text(
                                    text = "The correct answer was:",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                val correctLetter = ('A' + question.correctAnswerIndex)
                                val correctAnswer = question.options[question.correctAnswerIndex]

                                Text(
                                    text = "$correctLetter. $correctAnswer",
                                    color = Gold,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                AnimatedVisibility(visible = showButtons) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = onPlayAgain,
                            colors = ButtonDefaults.buttonColors(containerColor = Gold),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                        ) {
                            Text(
                                text = "Retry Quest",
                                color = Color.Black,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedButton(
                            onClick = onBackToMenu,
                            border = BorderStroke(2.dp, Gold),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                        ) {
                            Text(
                                text = "Back to Menu",
                                color = Gold,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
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

private fun getQuestionNumber(prize: Int): Int {
    return when (prize) {
        45000 -> 1
        55000 -> 2
        65000 -> 3
        75000 -> 4
        85000 -> 5
        95000 -> 6
        110000 -> 7
        125000 -> 8
        150000 -> 9
        200000 -> 10
        else -> 0
    }
}
