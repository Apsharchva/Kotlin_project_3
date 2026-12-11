package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun waitForTodos() {
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithTag("todo_item")
                .fetchSemanticsNodes().size == 3
        }
    }

    @Test
    fun allThreeTodosFromJson_areDisplayed() {
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkbox_togglesStatus() {
        composeTestRule.onNodeWithTag("checkbox_1").assertIsOff()
        composeTestRule.onNodeWithTag("checkbox_1").performClick()
        composeTestRule.onNodeWithTag("checkbox_1").assertIsOn()
    }

    @Test
    fun navigation_listToDetailAndBack() {
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithTag("detail_title").assertIsDisplayed()
        composeTestRule.onNodeWithTag("back_button").assertIsDisplayed()

        composeTestRule.onNodeWithTag("back_button").performClick()
        composeTestRule.onNodeWithTag("back_button").assertDoesNotExist()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}