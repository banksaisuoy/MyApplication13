package com.example.myapplication

import android.os.Build
import android.view.View
import android.widget.TextView
import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLooper
import androidx.recyclerview.widget.RecyclerView

@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @Test
    fun testMainActivity_loadsData_displaysTasks() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.moveToState(Lifecycle.State.RESUMED)

            // Allow Coroutines & LiveData to process initial loading state
            ShadowLooper.idleMainLooper()
            org.robolectric.shadows.ShadowSystemClock.advanceBy(java.time.Duration.ofMillis(1000))
            ShadowLooper.idleMainLooper()
            ShadowLooper.runUiThreadTasksIncludingDelayedTasks()

            scenario.onActivity { activity ->
                val recyclerView = activity.findViewById<RecyclerView>(R.id.recyclerView)
                val emptyStateText = activity.findViewById<TextView>(R.id.emptyStateText)

                // Assert that RecyclerView is visible and empty state is not
                assertEquals(View.VISIBLE, recyclerView.visibility)
                assertEquals(View.GONE, emptyStateText.visibility)

                // Assert that the adapter has items (auto-mocked data)
                val adapter = recyclerView.adapter
                assert(adapter != null)
                assertEquals(4, adapter!!.itemCount)
            }
        }
    }
}
