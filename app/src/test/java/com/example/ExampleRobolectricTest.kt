package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `app name matches Persian title`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("خونه مادر بزرگ", appName)
    }

    @Test
    fun `home screen navigation and mission 1 gameplay flow works`() {
        composeRule.mainClock.advanceTimeBy(2000L)
        composeRule.waitForIdle()

        // Verify Home screen primary buttons are displayed
        composeRule.onNodeWithTag("home_play_button").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("home_continue_button").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("home_rewards_button").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("home_settings_button").performScrollTo().assertIsDisplayed()

        // Test Surprise modal from Home
        composeRule.onNodeWithTag("home_surprise_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("surprise_claim_button").assertIsDisplayed()
        composeRule.onNodeWithTag("surprise_claim_button").performClick()
        composeRule.waitForIdle()

        // Start Mission 1 (Find Grandma's Glasses in Living Room)
        composeRule.onNodeWithTag("home_play_button").performScrollTo().performClick()
        composeRule.waitForIdle()

        // Tap cushion to reveal hidden glasses
        composeRule.onNodeWithTag("room_obj_lr_cushion_red").performClick()
        composeRule.waitForIdle()

        // Tap revealed glasses to complete Mission 1
        composeRule.onNodeWithTag("room_obj_lr_glasses").assertIsDisplayed()
        composeRule.onNodeWithTag("room_obj_lr_glasses").performClick()
        composeRule.waitForIdle()

        // Verify Mission Complete dialog appears and return home
        composeRule.onNodeWithTag("mission_home_button").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("mission_home_button").performClick()
        composeRule.waitForIdle()

        // Open Room Map & verify rooms list
        composeRule.onNodeWithTag("home_continue_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("room_enter_KITCHEN").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("room_map_back").performClick()
        composeRule.waitForIdle()

        // Open Rewards & claim daily reward
        composeRule.onNodeWithTag("home_rewards_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("claim_daily_reward_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("rewards_back_button").performClick()
        composeRule.waitForIdle()

        // Open Settings & toggle mute
        composeRule.onNodeWithTag("home_settings_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings_mute_switch").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings_back_button").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithText("خونه مادر بزرگ").performScrollTo().assertIsDisplayed()
    }
}
