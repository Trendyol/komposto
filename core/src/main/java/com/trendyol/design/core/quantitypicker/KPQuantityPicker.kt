@file:OptIn(ExperimentalKompostoApi::class)

package com.trendyol.design.core.quantitypicker

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.preview.PreviewTheme
import com.trendyol.theme.KPDesign

/**
 * A Komposto quantity picker component that lets users increment, decrement, or remove an item's quantity.
 *
 * Supports both [KPQuantityPickerDirection.Horizontal] and [KPQuantityPickerDirection.Vertical] layouts,
 * automatic collapse to a single add button when [KPQuantityPickerData.currentQuantity] is `0`, min/max bounds,
 * loading indicator state, and an optional click handler on the quantity text.
 *
 * The quantity text badge renders with an oval (`CircleShape`) background, `2.dp` cross-axis padding, and
 * `12.sp` bold typography (`KPDesign.typography.body1Bold`), dynamically sizing to match the legacy XML
 * `QuantityPickerView` oval measurement without a fixed width or fixed corner radius.
 *
 * @param quantityData Immutable state holding current, minimum, and maximum quantities.
 * @param onAddClick Callback invoked when the add button is clicked.
 * @param onSubtractClick Callback invoked when the subtract or remove button is clicked.
 * @param modifier [Modifier] to be applied to the outer picker container.
 * @param onQuantityTextClick Optional callback invoked when the quantity badge is clicked. When `null`,
 * the quantity badge is not clickable.
 * @param direction Layout orientation ([KPQuantityPickerDirection.Horizontal] or [KPQuantityPickerDirection.Vertical]).
 * @param style Visual style configuration ([QuantityPickerStyle]). Defaults to [KPQuantityPickerStyle.Default].
 * @param collapsible When `true`, collapses to only the add button when `currentQuantity == 0` (and not loading).
 * When `false`, stays expanded even at `0` and disables the subtract button at or below `minQuantity`.
 * Defaults to `true`.
 * @param showLoading When `true`, displays a loading indicator in place of the quantity text and disables
 * add/subtract/quantity click interactions.
 * @param colors Color configuration. Defaults to [style.colors].
 * @param icons Icon configuration created via [KPQuantityPickerDefaults.icons].
 * @param textStyle Text style for the quantity value. Defaults to [style.textStyle].
 * @param shape Outer container shape. Defaults to [style.shape].
 * @param borderWidth Outer container border width. Defaults to [style.borderWidth].
 * @param addContentDescription Accessibility content description for the add button.
 * Defaults to [KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION].
 * @param subtractContentDescription Accessibility content description for the subtract button.
 * Defaults to [KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION].
 * @param removeContentDescription Accessibility content description for the remove (trash) button.
 * Defaults to [KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION].
 * @param testTags Test tag configuration for the subtract, text, and add elements, exposed as resource IDs
 * via `testTagsAsResourceId = true` on the root container. Defaults to [KPQuantityPickerDefaults.testTags].
 *
 * Example usage:
 * ```
 * KPQuantityPicker(
 *     quantityData = KPQuantityPickerData(currentQuantity = 1, maxQuantity = 10),
 *     onAddClick = { /* increment */ },
 *     onSubtractClick = { /* decrement */ },
 * )
 * ```
 */
@ExperimentalKompostoApi
@Composable
public fun KPQuantityPicker(
    quantityData: KPQuantityPickerData,
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit,
    onSubtractClick: () -> Unit,
    onQuantityTextClick: (() -> Unit)? = null,
    direction: KPQuantityPickerDirection = KPQuantityPickerDirection.Horizontal,
    style: QuantityPickerStyle = KPQuantityPickerStyle.Default,
    collapsible: Boolean = true,
    showLoading: Boolean = false,
    colors: KPQuantityPickerColors = style.colors,
    icons: KPQuantityPickerIcons = KPQuantityPickerDefaults.icons(),
    textStyle: TextStyle = style.textStyle,
    shape: Shape = style.shape,
    borderWidth: Dp = style.borderWidth,
    addContentDescription: String? = KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION,
    subtractContentDescription: String? = KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION,
    removeContentDescription: String? = KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION,
    testTags: KPQuantityPickerTestTags = KPQuantityPickerDefaults.testTags(),
) {
    val isContentVisible = !collapsible || quantityData.isExpanded || showLoading
    val targetContainerColor = if (isContentVisible) {
        colors.containerColor
    } else {
        colors.collapsedAddBackgroundColor
    }
    val animatedContainerColor by animateColorAsState(
        targetValue = targetContainerColor,
        animationSpec = tween(durationMillis = CONTAINER_COLOR_ANIMATION_DURATION_MS),
        label = "quantity_picker_container_bg",
    )

    val containerModifier = modifier
        .semantics { testTagsAsResourceId = true }
        .clip(shape)
        .background(color = animatedContainerColor, shape = shape)
        .border(width = borderWidth, color = colors.borderColor, shape = shape)

    when (direction) {
        KPQuantityPickerDirection.Horizontal -> {
            Row(
                modifier = containerModifier
                    .defaultMinSize(
                        minWidth = if (isContentVisible) {
                            style.defaultWidth
                        } else {
                            style.defaultHeight
                        },
                        minHeight = style.defaultHeight,
                    )
                    .height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = if (isContentVisible) {
                    Arrangement.SpaceBetween
                } else {
                    Arrangement.Center
                },
            ) {
                AnimatedVisibility(visible = isContentVisible) {
                    QuantitySubtractButton(
                        modifier = Modifier
                            .testTag(testTags.subtractTag),
                        icons = icons,
                        colors = colors,
                        quantityData = quantityData,
                        showLoading = showLoading,
                        onSubtractClick = onSubtractClick,
                        subtractContentDescription = subtractContentDescription,
                        removeContentDescription = removeContentDescription,
                    )
                }
                AnimatedVisibility(visible = isContentVisible) {
                    QuantityText(
                        modifier = Modifier
                            .testTag(testTags.textTag),
                        quantity = quantityData.currentQuantity,
                        direction = direction,
                        colors = colors,
                        textStyle = textStyle,
                        showLoading = showLoading,
                        onQuantityTextClick = onQuantityTextClick,
                    )
                }
                QuantityAddButton(
                    modifier = Modifier
                        .testTag(testTags.addTag),
                    icons = icons,
                    colors = colors,
                    quantityData = quantityData,
                    showLoading = showLoading,
                    onAddClick = onAddClick,
                    contentDescription = addContentDescription,
                )
            }
        }

        KPQuantityPickerDirection.Vertical -> {
            Column(
                modifier = containerModifier
                    .defaultMinSize(
                        minWidth = style.defaultHeight,
                        minHeight = if (isContentVisible) {
                            style.defaultWidth
                        } else {
                            style.defaultHeight
                        },
                    )
                    .width(IntrinsicSize.Min),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = if (isContentVisible) {
                    Arrangement.SpaceBetween
                } else {
                    Arrangement.Center
                },
            ) {
                QuantityAddButton(
                    modifier = Modifier
                        .testTag(testTags.addTag),
                    icons = icons,
                    colors = colors,
                    quantityData = quantityData,
                    showLoading = showLoading,
                    onAddClick = onAddClick,
                    contentDescription = addContentDescription,
                )
                AnimatedVisibility(visible = isContentVisible) {
                    QuantityText(
                        modifier = Modifier
                            .testTag(testTags.textTag),
                        quantity = quantityData.currentQuantity,
                        direction = direction,
                        colors = colors,
                        textStyle = textStyle,
                        showLoading = showLoading,
                        onQuantityTextClick = onQuantityTextClick,
                    )
                }
                AnimatedVisibility(visible = isContentVisible) {
                    QuantitySubtractButton(
                        modifier = Modifier
                            .testTag(testTags.subtractTag),
                        icons = icons,
                        colors = colors,
                        quantityData = quantityData,
                        showLoading = showLoading,
                        onSubtractClick = onSubtractClick,
                        subtractContentDescription = subtractContentDescription,
                        removeContentDescription = removeContentDescription,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun KPQuantityPickerPreview(
    @PreviewParameter(KPQuantityPickerPreviewParameterProvider::class)
    state: KPQuantityPickerPreviewState,
) = PreviewTheme {
    val colors = if (state.useFilledCollapsed) {
        KPQuantityPickerDefaults.colors(
            collapsedAddBackgroundColor = KPDesign.colors.colorPrimary,
            collapsedAddIconColor = KPDesign.colors.colorOnPrimary,
        )
    } else {
        KPQuantityPickerDefaults.colors()
    }
    KPQuantityPicker(
        quantityData = state.quantityData,
        direction = state.direction,
        showLoading = state.showLoading,
        colors = colors,
        onAddClick = {},
        onSubtractClick = {},
    )
}

private const val CONTAINER_COLOR_ANIMATION_DURATION_MS = 300
