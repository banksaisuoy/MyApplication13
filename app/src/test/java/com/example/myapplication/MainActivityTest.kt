package com.example.myapplication

import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import android.view.ViewGroup

@RunWith(AndroidJUnit4::class)
@Config(sdk = [32])
class MainActivityTest {

    @Test
    fun activity_inflatesLayoutCorrectly() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val rootView = activity.findViewById<ViewGroup>(android.R.id.content)
                val outViews = ArrayList<android.view.View>()
                rootView.findViewsWithText(outViews, "Hello World!", android.view.View.FIND_VIEWS_WITH_TEXT)

                assertNotNull("TextView should be found", outViews.firstOrNull())
                assertEquals("Hello World!", (outViews.first() as TextView).text)
            }
        }
    }
}
