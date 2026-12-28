@file:OptIn(ExperimentalKompostoApi::class)

package quantitypicker

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertHasNoClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.quantitypicker.KPQuantityPicker
import com.trendyol.design.core.quantitypicker.KPQuantityPickerData
import com.trendyol.design.core.quantitypicker.KPQuantityPickerDefaults
import com.trendyol.design.ui.theme.TrendyolTheme
import core.InteractionTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@InteractionTest
internal class KPQuantityPickerInteractionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun addAndSubtractClick_triggersCallbacks() {
        var addCount = 0
        var subtractCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 2),
                    onAddClick = { addCount++ },
                    onSubtractClick = { subtractCount++ },
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION)
            .performClick()
        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION)
            .performClick()

        assertEquals(1, addCount)
        assertEquals(1, subtractCount)
    }

    @Test
    fun singleQuantity_displaysRemoveContentDescription() {
        var subtractCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 1),
                    onAddClick = {},
                    onSubtractClick = { subtractCount++ },
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION)
            .assertIsDisplayed()
            .performClick()

        assertEquals(1, subtractCount)
    }

    @Test
    fun collapsedQuantityZero_hidesQuantityTextAndSubtractButton() {
        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 0),
                    onAddClick = {},
                    onSubtractClick = {},
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION)
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("0").assertDoesNotExist()
        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION)
            .assertDoesNotExist()
    }

    @Test
    fun nonCollapsibleQuantityZero_staysExpandedWithDisabledSubtract() {
        var subtractCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 0, minQuantity = 0),
                    collapsible = false,
                    onAddClick = {},
                    onSubtractClick = { subtractCount++ },
                )
            }
        }

        composeTestRule.onNodeWithText("0").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION)
            .assertIsDisplayed()
            .performClick()

        assertEquals(0, subtractCount)
    }

    @Test
    fun maxQuantityReached_disablesAddClick() {
        var addCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 3, maxQuantity = 3),
                    onAddClick = { addCount++ },
                    onSubtractClick = {},
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION)
            .performClick()

        assertEquals(0, addCount)
    }

    @Test
    fun minQuantityReached_disablesSubtractClick() {
        var subtractCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 2, minQuantity = 2),
                    onAddClick = {},
                    onSubtractClick = { subtractCount++ },
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION)
            .performClick()

        assertEquals(0, subtractCount)
    }

    @Test
    fun quantityTextClick_whenProvided_triggersCallback() {
        var textClickCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 5),
                    onAddClick = {},
                    onSubtractClick = {},
                    onQuantityTextClick = { textClickCount++ },
                )
            }
        }

        composeTestRule.onNodeWithText("5")
            .assertHasClickAction()
            .performClick()

        assertEquals(1, textClickCount)
    }

    @Test
    fun quantityTextClick_whenNull_hasNoClickAction() {
        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 5),
                    onAddClick = {},
                    onSubtractClick = {},
                    onQuantityTextClick = null,
                )
            }
        }

        composeTestRule.onNodeWithText("5")
            .assertIsDisplayed()
            .assertHasNoClickAction()
    }

    @Test
    fun showLoadingTrue_disablesAllClicks() {
        var addCount = 0
        var subtractCount = 0
        var textClickCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 2),
                    showLoading = true,
                    onAddClick = { addCount++ },
                    onSubtractClick = { subtractCount++ },
                    onQuantityTextClick = { textClickCount++ },
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION)
            .performClick()
        composeTestRule.onNodeWithContentDescription(KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION)
            .performClick()

        assertEquals(0, addCount)
        assertEquals(0, subtractCount)
        assertEquals(0, textClickCount)
    }

    @Test
    fun defaultTestTags_areAppliedToSubElements() {
        var addCount = 0
        var subtractCount = 0
        var textClickCount = 0

        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 3),
                    onAddClick = { addCount++ },
                    onSubtractClick = { subtractCount++ },
                    onQuantityTextClick = { textClickCount++ },
                )
            }
        }

        composeTestRule.onNodeWithTag(KPQuantityPickerDefaults.SUBTRACT_TEST_TAG)
            .assertIsDisplayed()
            .performClick()
        composeTestRule.onNodeWithTag(KPQuantityPickerDefaults.TEXT_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("3")
            .performClick()
        composeTestRule.onNodeWithTag(KPQuantityPickerDefaults.ADD_TEST_TAG)
            .assertIsDisplayed()
            .performClick()

        assertEquals(1, subtractCount)
        assertEquals(1, textClickCount)
        assertEquals(1, addCount)
    }

    @Test
    fun customTestTags_overrideDefaultTestTags() {
        composeTestRule.setContent {
            TrendyolTheme {
                KPQuantityPicker(
                    quantityData = KPQuantityPickerData(currentQuantity = 4),
                    onAddClick = {},
                    onSubtractClick = {},
                    testTags = KPQuantityPickerDefaults.testTags(
                        subtractTag = "custom_subtract",
                        textTag = "custom_text",
                        addTag = "custom_add",
                    ),
                )
            }
        }

        composeTestRule.onNodeWithTag("custom_subtract").assertIsDisplayed()
        composeTestRule.onNodeWithTag("custom_text")
            .assertIsDisplayed()
            .assertTextEquals("4")
        composeTestRule.onNodeWithTag("custom_add").assertIsDisplayed()
    }
}
