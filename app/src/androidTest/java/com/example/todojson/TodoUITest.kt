package com.example.todojson


import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testCheckTaskTitleIsDisplayed() {
        composeTestRule
            .onNodeWithText("Купить молоко")
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithText("Позвонить маме")
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithText("Сделать ДЗ по Android")
            .assertIsDisplayed()
    }
}