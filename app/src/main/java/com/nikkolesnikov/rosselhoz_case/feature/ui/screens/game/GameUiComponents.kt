package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.nikkolesnikov.rosselhoz_case.R
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun BasketItem(
    isRevealed: Boolean,
    isLocked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val alpha by animateFloatAsState(
        targetValue = if (isLocked) 0.35f else 1f,
        animationSpec = tween(350, easing = FastOutSlowInEasing),
        label = "basketAlpha"
    )

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .alpha(alpha)
            .clip(RoundedCornerShape(16.dp))
            .clickable(enabled = !isLocked && !isRevealed, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = !isRevealed,
            exit = scaleOut(tween(400, easing = FastOutSlowInEasing), targetScale = 0.8f)
                    + fadeOut(tween(400))
        ) {
            Image(
                painter = painterResource(R.drawable.basket),
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
        }

        AnimatedVisibility(
            visible = isRevealed,

            enter = scaleIn(tween(400, easing = FastOutSlowInEasing), initialScale = 0.8f)
                    + fadeIn(tween(400))
        ) {
            Icon(
                painter = painterResource(R.drawable.star),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.fillMaxSize(0.6f)
            )
        }
    }
}

@Composable
fun BasketGrid(
    baskets: List<Reward>,
    revealedIndex: Int?,
    onBasketClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    gridVisible: Boolean
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        userScrollEnabled = false
    ) {
        itemsIndexed(baskets, key = { _, reward -> reward.id }) { index, reward ->
            var itemVisible by remember { mutableStateOf(false) }
            LaunchedEffect(gridVisible) {
                if (gridVisible) {
                    delay((index * 40L).milliseconds)
                    itemVisible = true
                }
            }
            AnimatedVisibility(
                visible = itemVisible,
                enter = scaleIn(tween(300, easing = FastOutSlowInEasing), initialScale = 0.6f) +
                        fadeIn(tween(300))
            ) {
                BasketItem(
                    isRevealed = index == revealedIndex,
                    isLocked = revealedIndex != null && index != revealedIndex,
                    onClick = { onBasketClick(index) }
                )
            }
        }
    }
}