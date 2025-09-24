package com.sifu.mypagerview

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class StackItemDecoration(
    private val gapDp: Float = 4f,
    private val overlapPercent: Float = 0.7f // How much cards overlap (0.7 = 70% overlap)
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val density = parent.context.resources.displayMetrics.density
        val gap = (gapDp * density).toInt()

        // Calculate card width from the view with id 'card'
        val cardView = view.findViewById<View>(R.id.card)
        val cardWidth = cardView?.width ?: (view.width * 0.62f).toInt()

        if (cardWidth > 0) {
            val overlapAmount = (cardWidth * overlapPercent).toInt()
            // Apply negative margin to create overlap, but keep small gap
            outRect.right = -(overlapAmount - gap)
        }
    }
}