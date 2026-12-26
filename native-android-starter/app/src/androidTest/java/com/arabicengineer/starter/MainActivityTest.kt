package com.arabicengineer.starter

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class MainActivityTest {
    @get:Rule val composeRule = createAndroidComposeRule<MainActivity>()

    @Test fun appShowsArabicHomeScreen() {
        composeRule.onNodeWithText("مساحة مهامي").assertIsDisplayed()
        composeRule.onNodeWithText("لا توجد مهام بعد. أضف مهمتك الأولى.").assertIsDisplayed()
    }
}