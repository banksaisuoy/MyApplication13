package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device.
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun counterFlow_incrementsCorrectly() {
        // Initial state
        onView(withId(R.id.counterTextView)).check(matches(withText("0")))
        onView(withId(R.id.counterTextView)).check(matches(isDisplayed()))

        // Click increment
        onView(withId(R.id.incrementButton)).perform(click())

        // Verify state changes
        onView(withId(R.id.counterTextView)).check(matches(withText("1")))

        // Click increment again
        onView(withId(R.id.incrementButton)).perform(click())

        // Verify state changes
        onView(withId(R.id.counterTextView)).check(matches(withText("2")))
    }
}
