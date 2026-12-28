package com.aritxonly.teakui.catalog

import android.view.ViewGroup
import android.view.WindowManager
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry
import androidx.test.runner.lifecycle.Stage
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

class OneTakeTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun destination(): OneTakeActivity? = rule.runOnUiThread {
        ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED)
            .filterIsInstance<OneTakeActivity>().singleOrNull()
    }

    @Test fun previewCancellationRestoresContentThenReturnsOnce() {
        org.junit.Assume.assumeTrue(android.animation.ValueAnimator.areAnimatorsEnabled())
        rule.onNodeWithText("一镜到底").performClick()
        rule.waitUntil(5000) { destination()?.transition?.isRunning == false }
        val detail = checkNotNull(destination())
        val transition = checkNotNull(detail.transition)
        val content = detail.findViewById<ViewGroup>(android.R.id.content)
        val page = rule.runOnUiThread { content.getChildAt(0) }
        rule.runOnUiThread {
            transition.preview(.65f)
            assertTrue(page.scaleX < 1f)
            transition.cancelPreview()
        }
        rule.waitUntil(5000) { rule.runOnUiThread { !transition.isRunning } }
        rule.runOnUiThread {
            assertEquals(1, content.childCount)
            assertSame(page, content.getChildAt(0))
            assertEquals(1f, page.scaleX, 0f)
            assertEquals(0f, page.translationY, 0f)
            transition.finish()
            transition.finish()
        }
        rule.waitUntil(5000) { rule.runOnUiThread { detail.isDestroyed } }
        rule.onNodeWithText("一镜到底").assertExists()
    }

    @Test fun secureWindowUsesNormalNavigation() {
        rule.runOnUiThread { rule.activity.window.addFlags(WindowManager.LayoutParams.FLAG_SECURE) }
        rule.onNodeWithText("一镜到底").performClick()
        rule.waitUntil(5000) { destination() != null }
        rule.runOnUiThread {
            val detail = checkNotNull(destination())
            assertNull(detail.transition)
            detail.finish()
        }
    }
}
