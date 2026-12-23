package com.trendyol.design.core.quantitypicker

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.trendyol.design.core.annotation.ExperimentalKompostoApi

/**
 * Style contract for [KPQuantityPicker], defining visual tokens including colors, typography, shape,
 * border width, and default dimensions.
 *
 * Predefined implementations are provided via [KPQuantityPickerStyle].
 */
@ExperimentalKompostoApi
public interface QuantityPickerStyle {

    /**
     * Color tokens for container, border, icons, quantity badge, and loading indicator.
     */
    @get:Composable
    public val colors: KPQuantityPickerColors

    /**
     * Typography style for the quantity value text.
     */
    @get:Composable
    public val textStyle: TextStyle

    /**
     * Outer container shape.
     */
    public val shape: Shape

    /**
     * Outer container border width.
     */
    public val borderWidth: Dp

    /**
     * Default expanded width in [KPQuantityPickerDirection.Horizontal]
     * (and default expanded height in [KPQuantityPickerDirection.Vertical]).
     */
    public val defaultWidth: Dp

    /**
     * Default height in [KPQuantityPickerDirection.Horizontal]
     * (and default width in [KPQuantityPickerDirection.Vertical] and collapsed size).
     */
    public val defaultHeight: Dp
}
