package com.example.hse

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.hse.ui.theme.HseTheme
import org.junit.Rule
import org.junit.Test

class MainScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun bottomNavigation_isDisplayed_andNavigates() {
        composeTestRule.setContent {
            HseTheme {
                MainScreen()
            }
        }

        // Check if Dashboard is the start destination
        composeTestRule.onNodeWithText("Overview").assertExists()

        // Click on Incidents tab
        composeTestRule.onNodeWithText("Incidents").performClick()
        
        // Verify we are on Incident Screen
        composeTestRule.onNodeWithText("Report Incident").assertExists()
    }
}
