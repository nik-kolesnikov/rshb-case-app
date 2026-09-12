package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.promo

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import com.nikkolesnikov.rosselhoz_case.feature.ui.utils.logoRes

@Composable
fun PromoScreen(
    onNavigateToHome: () -> Unit,
    reward: Reward
) {
    var scratched by remember { mutableStateOf(false) }
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        CongratsText(
            visible = scratched,
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 150.dp)
        )

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 25.dp)
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(reward.partner.logoRes()),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(56.dp)
                        .widthIn(max = 140.dp)
                )

                Text(reward.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
                Text(reward.description,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(16.dp))

                Box(modifier = Modifier.fillMaxWidth().height(80.dp)) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(reward.promoCode, style = MaterialTheme.typography.headlineSmall)
                    }

                    ScratchCard(
                        promoCode = reward.promoCode,
                        onRevealed = { scratched = true }
                    )
                }

                Spacer(Modifier.height(16.dp))

                AnimatedVisibility(visible = scratched) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            onClick = {
                                clipboardManager.setText(AnnotatedString(reward.promoCode))
                                Toast.makeText(context, "Скопировано", Toast.LENGTH_SHORT).show()
                            },
                            shape = RoundedCornerShape(28.dp),
                            color = Color(0xFF1F6E36),
                            contentColor = Color.White
                        ) {
                            Text(
                                "Скопировать промокод",
                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                            )
                        }

                        Surface(
                            onClick = onNavigateToHome,
                            shape = RoundedCornerShape(28.dp),
                            color = Color(0xFF19CAE8),
                            contentColor = Color.White
                        ) {
                            Text(
                                "Играть снова",
                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScratchOverlay(visible: Boolean, onScratch: () -> Unit, modifier: Modifier = Modifier) {
    AnimatedVisibility(
        visible = visible,
        exit = fadeOut(tween(500)) + scaleOut(tween(500)),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Gray, RoundedCornerShape(12.dp))
                .pointerInput(Unit) {
                    detectDragGestures { _, _ -> onScratch() }
                },
            contentAlignment = Alignment.Center
        ) {
            Text("Проведи пальцем", color = Color.White)
        }
    }
}