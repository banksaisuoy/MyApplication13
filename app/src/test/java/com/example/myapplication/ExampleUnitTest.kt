package com.example.myapplication

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [32]) // You can set a specific SDK version if needed
class ExampleUnitTest {

    @Test
    fun greetingService_handlesEmptyName() {
        assertEquals("Hello, World!", GreetingService.generateGreeting(""))
        assertEquals("Hello, World!", GreetingService.generateGreeting("  "))
        assertEquals("Hello, World!", GreetingService.generateGreeting(null))
    }

    @Test
    fun greetingService_handlesValidName() {
        assertEquals("Hello, Jules!", GreetingService.generateGreeting("Jules"))
    }

    @Test
    fun mainActivity_showsDefaultGreeting_whenNameIsEmpty() {
        ActivityScenario.launch(MainActivity::class.java).use {
            // Click without entering text
            onView(withId(R.id.greetButton)).perform(click())

            // Verify output
            onView(withId(R.id.greetingTextView)).check(matches(withText("Hello, World!")))
        }
    }

    @Test
    fun mainActivity_showsPersonalizedGreeting_whenNameIsEntered() {
        ActivityScenario.launch(MainActivity::class.java).use {
            // Type a name
            onView(withId(R.id.nameEditText)).perform(typeText("Alice"), closeSoftKeyboard())

            // Click button
            onView(withId(R.id.greetButton)).perform(click())

            // Verify output
            onView(withId(R.id.greetingTextView)).check(matches(withText("Hello, Alice!")))
        }
    }
}
