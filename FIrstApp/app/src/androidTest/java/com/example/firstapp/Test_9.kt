package com.example.firstapp

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.firstapp.ui.theme.FIrstAppTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WaterTrackerUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private val addText = "+250 мл"
    private val endDayText = "Завершить день"

    @Before
    fun setUp() {
        composeTestRule.setContent {
            FIrstAppTheme {
                WaterTracker()
            }
        }
    }

    private fun drink(times: Int) {
        repeat(times) { composeTestRule.onNodeWithText(addText).performClick() }
    }

    @Test
    fun addButton_existsAndIncreasesWater() {
        composeTestRule.onNodeWithText(addText).assertExists().assertHasClickAction()
        composeTestRule.onNodeWithText("0 мл").assertExists()

        composeTestRule.onNodeWithText(addText).performClick()
        composeTestRule.onNodeWithText("250 мл").assertExists()

        composeTestRule.onNodeWithText(addText).performClick()
        composeTestRule.onNodeWithText("500 мл").assertExists()
    }

    @Test
    fun endDayButton_existsAndResetsWater_goalReached() {
        composeTestRule.onNodeWithText(endDayText).assertExists().assertHasClickAction()

        drink(6) // 1500 мл
        composeTestRule.onNodeWithText("1500 мл").assertExists()

        composeTestRule.onNodeWithText(endDayText).performClick()
        composeTestRule.onNodeWithText("0 мл").assertExists()
        composeTestRule.onNodeWithText("Дней подряд: 1").assertExists()
    }

    @Test
    fun endDayButton_resetsStreak_whenGoalNotReached() {
        drink(6)
        composeTestRule.onNodeWithText(endDayText).performClick()
        composeTestRule.onNodeWithText("Дней подряд: 1").assertExists()

        drink(5) // 1250 мл < 1500
        composeTestRule.onNodeWithText(endDayText).performClick()
        composeTestRule.onNodeWithText("0 мл").assertExists()
        composeTestRule.onNodeWithText("Дней подряд: 0").assertExists()
    }

    @Test
    fun streakText_isDisplayedAndUpdates() {
        composeTestRule.onNodeWithText("Дней подряд: 0").assertExists()

        drink(6)
        composeTestRule.onNodeWithText(endDayText).performClick()
        drink(7) // 1750 мл
        composeTestRule.onNodeWithText(endDayText).performClick()

        composeTestRule.onNodeWithText("Дней подряд: 2").assertExists()
    }
}
