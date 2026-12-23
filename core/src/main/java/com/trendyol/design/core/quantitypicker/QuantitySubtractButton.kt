@file:OptIn(ExperimentalKompostoApi::class)

package com.trendyol.design.core.quantitypicker

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.icon.KPIcon
import com.trendyol.design.core.icon.KPIconSize

@Composable
internal fun QuantitySubtractButton(
    icons: KPQuantityPickerIcons,
    colors: KPQuantityPickerColors,
    quantityData: KPQuantityPickerData,
    showLoading: Boolean,
    onSubtractClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtractContentDescription: String? = KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION,
    removeContentDescription: String? = KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION,
) {
    val isEnabled = !showLoading && quantityData.isSubtractEnabled
    val isRemove = quantityData.isRemoveMode && icons.removeIcon != null
    val targetIcon = if (isRemove) icons.removeIcon ?: icons.subtractIcon else icons.subtractIcon
    val targetContentDescription = if (isRemove) removeContentDescription else subtractContentDescription
    val iconTint = if (quantityData.isSubtractEnabled) colors.iconColor else colors.disabledIconColor
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .clickable(
                enabled = isEnabled,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onSubtractClick,
            )
            .padding(ButtonPadding),
        contentAlignment = Alignment.Center,
    ) {
        Crossfade(
            targetState = targetIcon,
            label = "quantity_subtract_icon",
        ) { icon ->
            KPIcon(
                imageVector = icon,
                size = KPIconSize.XXSmall,
                contentDescription = targetContentDescription,
                tint = iconTint,
            )
        }
    }
}

private val ButtonPadding = 8.dp
