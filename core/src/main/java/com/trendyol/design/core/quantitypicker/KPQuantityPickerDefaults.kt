package com.trendyol.design.core.quantitypicker

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.icon.KPIcons
import com.trendyol.design.core.icon.icons.fill.Plus
import com.trendyol.design.core.icon.icons.fill.Subtract
import com.trendyol.design.core.icon.icons.fill.Trash
import com.trendyol.theme.KPDesign

/**
 * Default values and factory functions for [KPQuantityPicker].
 */
@ExperimentalKompostoApi
public object KPQuantityPickerDefaults {

    /**
     * Default accessibility content description for the add action button.
     */
    public const val ADD_CONTENT_DESCRIPTION: String = "Add"

    /**
     * Default accessibility content description for the subtract action button.
     */
    public const val SUBTRACT_CONTENT_DESCRIPTION: String = "Subtract"

    /**
     * Default accessibility content description for the remove (trash) action button.
     */
    public const val REMOVE_CONTENT_DESCRIPTION: String = "Remove"

    /**
     * Default test tag for the subtract/remove action button.
     */
    public const val SUBTRACT_TEST_TAG: String = "quantity_picker_subtract"

    /**
     * Default test tag for the quantity text badge.
     */
    public const val TEXT_TEST_TAG: String = "quantity_picker_text"

    /**
     * Default test tag for the add action button.
     */
    public const val ADD_TEST_TAG: String = "quantity_picker_add"

    /**
     * Default outer container shape for [KPQuantityPicker].
     */
    public val shape: Shape = CircleShape

    /**
     * Default outer border width for [KPQuantityPicker].
     */
    public val borderWidth: Dp = 1.dp

    /**
     * Default expanded width for [KPQuantityPicker] in [KPQuantityPickerDirection.Horizontal]
     * (and default expanded height in [KPQuantityPickerDirection.Vertical]).
     */
    public val defaultWidth: Dp = 85.dp

    /**
     * Default height for [KPQuantityPicker] in [KPQuantityPickerDirection.Horizontal]
     * (and default width in [KPQuantityPickerDirection.Vertical] and collapsed size).
     */
    public val defaultHeight: Dp = 30.dp

    /**
     * Default text style for the quantity label (`12.sp`, bold via [KPDesign.typography.body1Bold]).
     */
    public val textStyle: TextStyle
        @Composable
        get() = KPDesign.typography.body1Bold

    /**
     * Creates a [KPQuantityPickerColors] instance using Komposto Primary theme tokens by default.
     */
    @Composable
    public fun colors(
        containerColor: Color = KPDesign.colors.colorSurface,
        borderColor: Color = KPDesign.colors.colorBorder,
        iconColor: Color = KPDesign.colors.colorPrimary,
        disabledIconColor: Color = borderColor,
        collapsedAddBackgroundColor: Color = KPDesign.colors.colorSurface,
        collapsedAddIconColor: Color = KPDesign.colors.colorPrimary,
        quantityBackgroundColor: Color = KPDesign.colors.colorPrimaryVariant1,
        quantityTextColor: Color = KPDesign.colors.colorPrimary,
        progressColor: Color = KPDesign.colors.colorPrimary,
    ): KPQuantityPickerColors = KPQuantityPickerColors(
        containerColor = containerColor,
        borderColor = borderColor,
        iconColor = iconColor,
        disabledIconColor = disabledIconColor,
        collapsedAddBackgroundColor = collapsedAddBackgroundColor,
        collapsedAddIconColor = collapsedAddIconColor,
        quantityBackgroundColor = quantityBackgroundColor,
        quantityTextColor = quantityTextColor,
        progressColor = progressColor,
    )

    /**
     * Creates a [KPQuantityPickerIcons] instance using Komposto [KPIcons.Fill] icons by default.
     */
    public fun icons(
        addIcon: ImageVector = KPIcons.Fill.Plus,
        subtractIcon: ImageVector = KPIcons.Fill.Subtract,
        removeIcon: ImageVector? = KPIcons.Fill.Trash,
    ): KPQuantityPickerIcons = KPQuantityPickerIcons(
        addIcon = addIcon,
        subtractIcon = subtractIcon,
        removeIcon = removeIcon,
    )

    /**
     * Creates a [KPQuantityPickerTestTags] instance using default test tags.
     */
    public fun testTags(
        subtractTag: String = SUBTRACT_TEST_TAG,
        textTag: String = TEXT_TEST_TAG,
        addTag: String = ADD_TEST_TAG,
    ): KPQuantityPickerTestTags = KPQuantityPickerTestTags(
        subtractTag = subtractTag,
        textTag = textTag,
        addTag = addTag,
    )
}
