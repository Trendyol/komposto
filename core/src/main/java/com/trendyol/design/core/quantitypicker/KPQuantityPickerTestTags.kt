package com.trendyol.design.core.quantitypicker

import androidx.compose.runtime.Immutable
import com.trendyol.design.core.annotation.ExperimentalKompostoApi

/**
 * Immutable test tag configuration for [KPQuantityPicker] sub-elements.
 *
 * The root [KPQuantityPicker] composable sets `testTagsAsResourceId = true`, exposing these tags
 * as Android view resource IDs for UI automation tools.
 *
 * @param subtractTag Test tag applied to the subtract/remove button.
 * Defaults to [KPQuantityPickerDefaults.SUBTRACT_TEST_TAG].
 * @param textTag Test tag applied to the quantity text badge.
 * Defaults to [KPQuantityPickerDefaults.TEXT_TEST_TAG].
 * @param addTag Test tag applied to the add button.
 * Defaults to [KPQuantityPickerDefaults.ADD_TEST_TAG].
 */
@ExperimentalKompostoApi
@Immutable
public data class KPQuantityPickerTestTags(
    public val subtractTag: String = KPQuantityPickerDefaults.SUBTRACT_TEST_TAG,
    public val textTag: String = KPQuantityPickerDefaults.TEXT_TEST_TAG,
    public val addTag: String = KPQuantityPickerDefaults.ADD_TEST_TAG,
)
