package com.whowantstobeaqa.game.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whowantstobeaqa.game.model.ChaosGameState
import com.whowantstobeaqa.game.model.ChatMessage
import com.whowantstobeaqa.game.ui.theme.DarkBlue
import com.whowantstobeaqa.game.ui.theme.Gold
import com.whowantstobeaqa.game.ui.theme.MidnightBlue
import kotlinx.coroutines.delay

private val ChaosOrange = Color(0xFFFF8C00)
private val MeterGreen = Color(0xFF4CAF50)
private val MeterBlue = Color(0xFF42A5F5)
private val MeterGold = Color(0xFFFFD700)
private val MeterRed = Color(0xFFEF5350)
private val DangerRed = Color(0xFFD32F2F)
private val WarningOrange = Color(0xFFFF9800)
private val ChatBubbleDark = Color(0xFF1E2D3D)
private val ChatBubbleYou = Color(0xFF2A4A3A)

@Composable
fun ChaosIntroScreen(
    introText: String,
    scenarioTitle: String,
    chatChannel: String,
    onEnterChaos: () -> Unit,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DarkBlue, Color(0xFF1A1A2E), DarkBlue)
                )
            )
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "⚔️ QA IN CHAOS",
                color = ChaosOrange,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = scenarioTitle,
                color = Gold,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = chatChannel,
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = MidnightBlue),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = introText,
                    color = Color.White,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    modifier = Modifier.padding(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = ChaosOrange.copy(alpha = 0.15f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("⚖️ Rules", color = ChaosOrange, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Balance 4 meters: Quality, Dev Trust, PM, Deadline", color = Color.White, fontSize = 13.sp, lineHeight = 18.sp)
                    Text("• Every choice is a trade-off — no right or wrong", color = Color.White, fontSize = 13.sp, lineHeight = 18.sp)
                    Text("• If ANY meter hits 0% or 100% → You're FIRED", color = MeterRed, fontSize = 13.sp, lineHeight = 18.sp, fontWeight = FontWeight.Bold)
                    Text("• Survive 6 rounds to resolve the chaos", color = MeterGreen, fontSize = 13.sp, lineHeight = 18.sp)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onEnterChaos,
                colors = ButtonDefaults.buttonColors(containerColor = ChaosOrange),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "⚔️ ENTER THE CHAOS",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ChaosGameScreen(
    gameState: ChaosGameState,
    showInsight: Boolean,
    insightText: String,
    roundTimeRemaining: Int,
    roundTotalTime: Int,
    roundTimedOut: Boolean,
    onLeftChoice: () -> Unit,
    onRightChoice: () -> Unit,
    onTrapChoice: () -> Unit = {},
    onDismissInsight: () -> Unit,
    onBack: () -> Unit
) {
    val round = gameState.scenario.rounds.getOrNull(gameState.currentRound) ?: return
    val characters = gameState.scenario.characters.associateBy { it.id }

    val visibleMessages = remember { mutableStateListOf<ChatMessage>() }
    var showChoices by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    LaunchedEffect(gameState.currentRound) {
        visibleMessages.clear()
        showChoices = false
        for (msg in round.messages) {
            delay(600)
            visibleMessages.add(msg)
        }
        delay(400)
        showChoices = true
    }

    LaunchedEffect(visibleMessages.size) {
        if (visibleMessages.isNotEmpty()) {
            listState.animateScrollToItem(visibleMessages.size - 1)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBlue)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MidnightBlue)
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Text(
                    text = gameState.scenario.chatChannel,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "Round ${gameState.currentRound + 1}/6",
                    color = ChaosOrange,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // 4 Meter bars
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0A1628))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                MeterBar("Quality", gameState.quality, MeterGreen, gameState.criticalMeters["quality"])
                MeterBar("Dev Trust", gameState.devTrust, MeterBlue, gameState.criticalMeters["devTrust"])
                MeterBar("PM (King)", gameState.pm, MeterGold, gameState.criticalMeters["pm"])
                MeterBar("Deadline", gameState.deadline, MeterRed, gameState.criticalMeters["deadline"])
            }

            // Round title
            Text(
                text = "— ${round.title} —",
                color = ChaosOrange.copy(alpha = 0.7f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
            )

            // Chat messages
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(visibleMessages) { message ->
                    val character = characters[message.characterId]
                    ChatBubble(
                        characterName = character?.name ?: "Unknown",
                        characterEmoji = character?.emoji ?: "❓",
                        message = message.text
                    )
                }

                if (showChoices && !showInsight) {
                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        ReminderCard(round.reminderText)
                    }
                }
            }

            // Choice buttons or Insight
            AnimatedVisibility(
                visible = showChoices && !showInsight,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MidnightBlue)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (gameState.criticalMeters.isNotEmpty()) {
                        CriticalWarningBanner(gameState.criticalMeters)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚔️ Your Response",
                            color = ChaosOrange,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        RoundTimerBadge(
                            timeRemaining = roundTimeRemaining,
                            totalTime = roundTotalTime,
                            timedOut = roundTimedOut
                        )
                    }

                    RoundTimerBar(
                        timeRemaining = roundTimeRemaining,
                        totalTime = roundTotalTime,
                        timedOut = roundTimedOut
                    )

                    ChoiceButton(
                        text = round.leftChoice.text,
                        label = "◀",
                        onClick = onLeftChoice
                    )

                    ChoiceButton(
                        text = round.rightChoice.text,
                        label = "▶",
                        onClick = onRightChoice
                    )

                    if (round.trapChoice != null) {
                        ChoiceButton(
                            text = round.trapChoice.text,
                            label = "◆",
                            onClick = onTrapChoice
                        )
                    }
                }
            }

            // QA Insight popup
            AnimatedVisibility(
                visible = showInsight,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn()
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A3A2A)),
                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "💡 QA Insight",
                            color = MeterGreen,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = insightText,
                            color = Color.White,
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = onDismissInsight,
                            colors = ButtonDefaults.buttonColors(containerColor = MeterGreen),
                            modifier = Modifier.fillMaxWidth().height(44.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = if (gameState.currentRound < 5) "NEXT ROUND →" else "SEE RESULT",
                                color = Color.Black,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MeterBar(label: String, value: Int, baseColor: Color, criticalDirection: String? = null) {
    val fraction by animateFloatAsState(
        targetValue = value / 100f,
        animationSpec = tween(500),
        label = "meter_$label"
    )

    val isCritical = criticalDirection != null

    val infinitePulse = rememberInfiniteTransition(label = "pulse_$label")
    val pulseAlpha by infinitePulse.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha_$label"
    )

    val barColor by animateColorAsState(
        targetValue = when {
            isCritical -> DangerRed
            value <= 15 -> DangerRed
            value <= 25 -> WarningOrange
            value >= 85 -> WarningOrange
            value >= 95 -> DangerRed
            else -> baseColor
        },
        animationSpec = tween(300),
        label = "color_$label"
    )

    val labelColor = if (isCritical) DangerRed.copy(alpha = pulseAlpha) else Color.White.copy(alpha = 0.8f)

    Row(
        modifier = Modifier.fillMaxWidth().height(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.width(72.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isCritical) {
                Text(
                    text = "⚠️",
                    fontSize = 11.sp,
                    modifier = Modifier.padding(end = 2.dp)
                )
            }
            Text(
                text = label,
                color = labelColor,
                fontSize = 11.sp,
                fontWeight = if (isCritical) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Color.White.copy(alpha = 0.1f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fraction.coerceIn(0f, 1f))
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (isCritical) barColor.copy(alpha = pulseAlpha) else barColor)
            )
        }

        Text(
            text = "${value}%",
            color = barColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(36.dp),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun ChatBubble(characterName: String, characterEmoji: String, message: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "$characterEmoji $characterName",
            color = Gold.copy(alpha = 0.7f),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
        )
        Card(
            colors = CardDefaults.cardColors(containerColor = ChatBubbleDark),
            shape = RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp),
            modifier = Modifier.fillMaxWidth(0.85f)
        ) {
            Text(
                text = message,
                color = Color.White,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}

@Composable
private fun ReminderCard(text: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = ChaosOrange.copy(alpha = 0.12f)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "⚠️ $text",
            color = ChaosOrange,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Composable
private fun CriticalWarningBanner(criticalMeters: Map<String, String>) {
    val pulse = rememberInfiniteTransition(label = "criticalPulse")
    val alpha by pulse.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(700),
            repeatMode = RepeatMode.Reverse
        ),
        label = "criticalAlpha"
    )

    val labels = criticalMeters.entries.joinToString(", ") { (meter, dir) ->
        val name = when (meter) {
            "quality" -> "Quality"
            "devTrust" -> "Dev Trust"
            "pm" -> "PM"
            "deadline" -> "Deadline"
            else -> meter
        }
        val arrow = if (dir == "low") "↓" else "↑"
        "$name $arrow"
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(DangerRed.copy(alpha = (0.15f * alpha).coerceIn(0f, 1f)))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Column {
            Text(
                text = "⚠️ ONE LAST CHANCE",
                color = DangerRed.copy(alpha = alpha),
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Pull back $labels or you're FIRED",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun RoundTimerBadge(timeRemaining: Int, totalTime: Int, timedOut: Boolean) {
    val color = timerColor(timeRemaining, totalTime, timedOut)
    val display = if (timedOut) "TIME'S UP" else "${timeRemaining}s"
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.18f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = display,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun RoundTimerBar(timeRemaining: Int, totalTime: Int, timedOut: Boolean) {
    val progress = if (totalTime > 0) timeRemaining / totalTime.toFloat() else 0f
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 400),
        label = "timerProgress"
    )
    val color = timerColor(timeRemaining, totalTime, timedOut)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(4.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(Color.White.copy(alpha = 0.08f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress)
                .fillMaxHeight()
                .background(color)
        )
    }
}

private fun timerColor(timeRemaining: Int, totalTime: Int, timedOut: Boolean): Color {
    if (timedOut) return Color(0xFFEF5350)
    val ratio = if (totalTime > 0) timeRemaining / totalTime.toFloat() else 0f
    return when {
        ratio > 0.5f -> Color(0xFF4CAF50)
        ratio > 0.25f -> Color(0xFFFF9800)
        else -> Color(0xFFEF5350)
    }
}

@Composable
private fun ChoiceButton(text: String, label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White.copy(alpha = 0.08f),
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).padding(vertical = 2.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text(
                text = label,
                fontSize = 18.sp,
                color = ChaosOrange,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                fontSize = 15.sp,
                color = Color.White,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 19.sp
            )
        }
    }
}
