@file:OptIn(ExperimentalKompostoApi::class)

package com.trendyol.design.core.quantitypicker

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.layout
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.text.KPText

@Composable
internal fun QuantityText(
    quantity: Int,
    direction: KPQuantityPickerDirection,
    colors: KPQuantityPickerColors,
    textStyle: TextStyle,
    showLoading: Boolean,
    modifier: Modifier = Modifier,
    onQuantityTextClick: (() -> Unit)? = null,
) {
    val axisModifier = when (direction) {
        KPQuantityPickerDirection.Horizontal ->
            Modifier
                .fillMaxHeight()
                .padding(vertical = BackgroundCrossAxisPadding)

        KPQuantityPickerDirection.Vertical ->
            Modifier
                .fillMaxWidth()
                .padding(horizontal = BackgroundCrossAxisPadding)
    }

    val animatedBackgroundColor by animateColorAsState(
        targetValue = if (showLoading) {
            colors.quantityBackgroundColor.copy(alpha = 0f)
        } else {
            colors.quantityBackgroundColor
        },
        label = "quantity_text_bg",
    )
    val interactionSource = remember { MutableInteractionSource() }
    val clickableModifier = if (onQuantityTextClick != null) {
        Modifier.clickable(
            enabled = !showLoading,
            role = Role.Button,
            interactionSource = interactionSource,
            indication = null,
            onClick = onQuantityTextClick,
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .semantics(mergeDescendants = true) {}
            .then(axisModifier)
            .clip(CircleShape)
            .background(color = animatedBackgroundColor, shape = CircleShape)
            .then(clickableModifier)
            .ovalQuantityMeasure(
                direction = direction,
                textPadding = TextInnerPadding,
            ),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedContent(
            targetState = showLoading,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            contentAlignment = Alignment.Center,
            label = "quantity_text_loading",
        ) { loading ->
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(ProgressIndicatorSize),
                    strokeWidth = ProgressStrokeWidth,
                    color = colors.progressColor,
                )
            } else {
                KPText(
                    text = quantity.toString(),
                    style = textStyle,
                    color = colors.quantityTextColor,
                    maxLines = 1,
                    softWrap = false,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/**
 * Measures the oval quantity background to mirror the legacy XML `QuantityPickerView` behavior:
 * - No fixed width or corner radius is hardcoded.
 * - In [KPQuantityPickerDirection.Horizontal], height is determined by the container height minus `2.dp` vertical
 *   padding on each side, and width is at least equal to height (1:1 circle) while expanding to an oval for
 *   multi-digit values.
 * - In [KPQuantityPickerDirection.Vertical], width is determined by the container width minus `2.dp` horizontal
 *   padding on each side, and height is at least equal to width (1:1 circle).
 */
private fun Modifier.ovalQuantityMeasure(
    direction: KPQuantityPickerDirection,
    textPadding: Dp,
): Modifier = this.layout { measurable, constraints ->
    val innerPadPx = textPadding.roundToPx()
    val placeable = measurable.measure(constraints.copy(minWidth = 0, minHeight = 0))

    when (direction) {
        KPQuantityPickerDirection.Horizontal -> {
            val targetHeight = if (constraints.hasBoundedHeight && constraints.maxHeight > 0) {
                constraints.maxHeight
            } else {
                placeable.height
            }
            val targetWidth = maxOf(targetHeight, placeable.width + innerPadPx * 2)
            layout(targetWidth, targetHeight) {
                placeable.placeRelative(
                    x = (targetWidth - placeable.width) / 2,
                    y = (targetHeight - placeable.height) / 2,
                )
            }
        }

        KPQuantityPickerDirection.Vertical -> {
            val targetWidth = if (constraints.hasBoundedWidth && constraints.maxWidth > 0) {
                constraints.maxWidth
            } else {
                placeable.width
            }
            val targetHeight = maxOf(targetWidth, placeable.height + innerPadPx * 2)
            layout(targetWidth, targetHeight) {
                placeable.placeRelative(
                    x = (targetWidth - placeable.width) / 2,
                    y = (targetHeight - placeable.height) / 2,
                )
            }
        }
    }
}

private val BackgroundCrossAxisPadding = 2.dp
private val TextInnerPadding = 4.dp
private val ProgressIndicatorSize = 16.dp
private val ProgressStrokeWidth = 2.dp
