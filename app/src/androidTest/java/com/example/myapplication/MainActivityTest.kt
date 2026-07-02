package com.example.myapplication

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Test
    fun testRecyclerViewVisibilityAndItems() {
        // Launch the activity
        ActivityScenario.launch(MainActivity::class.java)

        // Check if RecyclerView is displayed
        onView(withId(R.id.recyclerView)).check(matches(isDisplayed()))

        // Check if the first item has the correct title
        onView(withId(R.id.recyclerView))
            .perform(RecyclerViewActions.scrollToPosition<NatureAdapter.NatureViewHolder>(0))

        onView(withText("Yosemite Valley")).check(matches(isDisplayed()))

        // Scroll to another item and check
        onView(withId(R.id.recyclerView))
            .perform(RecyclerViewActions.scrollToPosition<NatureAdapter.NatureViewHolder>(4))

        onView(withText("Redwood Forest")).check(matches(isDisplayed()))
    }
}
