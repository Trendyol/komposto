@file:OptIn(ExperimentalKompostoApi::class)

package com.trendyol.design.core.quantitypicker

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
internal fun QuantityAddButton(
    icons: KPQuantityPickerIcons,
    colors: KPQuantityPickerColors,
    quantityData: KPQuantityPickerData,
    showLoading: Boolean,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION,
) {
    val isEnabled = !showLoading && quantityData.isAddEnabled
    val isCollapsed = !quantityData.isExpanded

    val targetIconTint = when {
        !quantityData.isAddEnabled -> colors.disabledIconColor
        isCollapsed -> colors.collapsedAddIconColor
        else -> colors.iconColor
    }
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .clickable(
                enabled = isEnabled,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onAddClick,
            )
            .padding(ButtonPadding),
        contentAlignment = Alignment.Center,
    ) {
        KPIcon(
            imageVector = icons.addIcon,
            size = KPIconSize.XXSmall,
            contentDescription = contentDescription,
            tint = targetIconTint,
        )
    }
}

private val ButtonPadding = 8.dp
