package com.example.myapplication

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withText
import org.junit.Test
import org.junit.runner.RunWith

import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [32])
class MainActivityTest {

    @Test
    fun testMainActivityDisplaysHelloWorld() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withText("Hello World!")).check(matches(isDisplayed()))
    }
}
