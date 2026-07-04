package com.example.myapplication

import android.widget.TextView
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [32])
class ExampleUnitTest {

    @Test
    fun `main activity inflates layout and sets text`() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().visible().get()

        val textView = activity.findViewById<TextView>(R.id.textView)
        assertEquals("Bulletproof Code", textView.text.toString())
    }
}