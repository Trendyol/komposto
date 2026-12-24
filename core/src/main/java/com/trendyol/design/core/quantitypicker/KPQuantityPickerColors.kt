package com.trendyol.design.core.quantitypicker

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.trendyol.design.core.annotation.ExperimentalKompostoApi

/**
 * Immutable color configuration for [KPQuantityPicker].
 *
 * @param containerColor Background color of the outer picker container.
 * @param borderColor Border color of the outer picker container.
 * @param iconColor Tint color for enabled add/subtract/remove icons in expanded state.
 * @param disabledIconColor Tint color for disabled add/subtract/remove icons.
 * @param collapsedAddBackgroundColor Background color drawn behind the add icon when collapsed (`currentQuantity == 0`).
 * @param collapsedAddIconColor Tint color of the add icon when collapsed (`currentQuantity == 0`) and enabled.
 * @param quantityBackgroundColor Background color of the oval quantity badge.
 * @param quantityTextColor Text color of the quantity value inside the oval badge.
 * @param progressColor Color of the loading [androidx.compose.material.CircularProgressIndicator].
 */
@ExperimentalKompostoApi
@Immutable
public data class KPQuantityPickerColors(
    public val containerColor: Color,
    public val borderColor: Color,
    public val iconColor: Color,
    public val disabledIconColor: Color,
    public val collapsedAddBackgroundColor: Color,
    public val collapsedAddIconColor: Color,
    public val quantityBackgroundColor: Color,
    public val quantityTextColor: Color,
    public val progressColor: Color,
)
