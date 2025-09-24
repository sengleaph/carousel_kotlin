package com.sifu.mypagerview

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * Sticks cards edge-to-edge by overlapping each page horizontally
 * by the (pageWidth - cardWidth)/2 minus a small gap.
 *
 * Your item layout must contain the visible card with id: @id/card
 * and the page root must be match_parent in both width & height.
 */
class TightStackPageTransformer(
    private val maxVisible: Int = 3,
    private val gapDp: Float = 4f,      // tiny visible gap between card edges
    private val scaleStep: Float = 0.035f, // subtle shrink on neighbors
    private val yOffsetDp: Float = 4f,  // tiny vertical drop per layer
    private val minAlpha: Float = 0.85f,
    private val fadeOnDepth: Boolean = false
) : ViewPager2.PageTransformer {

    override fun transformPage(page: View, position: Float) {
        val density = page.resources.displayMetrics.density
        val gapPx = gapDp * density
        val yOffsetPx = yOffsetDp * density

        val pageW = page.width
        if (pageW == 0) return

        // The visible card inside the page
        val card = page.findViewById<View>(R.id.card)
        val cardW = (card?.width ?: 0).takeIf { it > 0 }
            // Fallback guess if first layout pass
            ?: (pageW * 0.62f).toInt()

        // How much empty width sits on each side of the card
        val sideEmpty = max(0f, (pageW - cardW) / 2f)

        // Overlap just enough so neighbor card's edge kisses this card's edge,
        // minus a tiny 'gapPx' so they don't visually merge.
        val neededOverlap = max(0f, sideEmpty - gapPx) / pageW

        val depth = min(maxVisible.toFloat(), abs(position))
        val scale = 1f - scaleStep * depth
        page.scaleX = scale
        page.scaleY = scale

        // Symmetric stacking (left & right). Negative to pull under center.
        val dir = if (position > 0f) -1f else 1f
        page.translationX = dir * pageW * neededOverlap * abs(position)

        // Subtle vertical drop for depth
        page.translationY = yOffsetPx * depth

        // Keep center on top
        page.translationZ = -depth

        // Alpha tuning
        page.alpha = if (!fadeOnDepth) {
            // center ~1.0; neighbors ≥ minAlpha
            min(1f, minAlpha + (1f - minAlpha) * (1f - depth))
        } else {
            // optionally fade deeper layers a bit more
            minAlpha + (1f - minAlpha) * (1f - depth) * 0.85f
        }
    }
}