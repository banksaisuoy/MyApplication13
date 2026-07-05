package com.example.myapplication

import android.os.Build
import android.widget.TextView
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class ExampleUnitTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun mainActivity_launchesAndDisplaysHelloWorld() {
        activityRule.scenario.onActivity { activity ->
            assertNotNull("MainActivity should not be null", activity)

            val textView = activity.findViewById<TextView>(R.id.textView)
            assertNotNull("TextView should exist in the layout", textView)

            assertEquals("Hello World!", textView.text.toString())
        }
    }
}
