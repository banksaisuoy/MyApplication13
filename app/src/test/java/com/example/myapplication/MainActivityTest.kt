package com.example.myapplication

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLooper

@RunWith(AndroidJUnit4::class)
@Config(sdk = [32])
class MainActivityTest {

    @Test
    fun mainActivity_showsGreeting() {
        ActivityScenario.launch(MainActivity::class.java).use {
            // Idle the main looper to wait for Coroutines delay to finish
            ShadowLooper.idleMainLooper(1000, java.util.concurrent.TimeUnit.MILLISECONDS)

            // Verify that the TextView with id tvGreeting displays the correct text from repository
            onView(withId(R.id.tvGreeting)).check(matches(withText("Hello from Repository!")))
        }
    }
}
