package com.sifu.mypagerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.sifu.mypagerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val data = listOf(
            CardModel("Star Membership", "$10.45"),
            CardModel("Silver Membership", "$7.99"),
            CardModel("Gold Membership", "$14.99"),
            CardModel("Platinum Membership", "$24.99")
        )

        binding.viewPager.adapter = CardPagerAdapter(data)
        binding.viewPager.offscreenPageLimit = 3
        binding.viewPager.clipToPadding = false
        binding.viewPager.clipChildren = false

        binding.viewPager.post {
            val rv = binding.viewPager.getChildAt(0) as RecyclerView

            // Calculate effective page width for overlap
            val displayMetrics = resources.displayMetrics
            val screenWidth = displayMetrics.widthPixels
            val cardWidth = (screenWidth * 0.75f).toInt()
            val overlap = (cardWidth * 0.65f).toInt() // 65% overlap

            // Set page width to create automatic stacking
            val pageWidth = cardWidth - overlap
            val sidePadding = (screenWidth - pageWidth) / 2

            rv.setPadding(sidePadding, 0, sidePadding, 0)
            rv.clipToPadding = false
            rv.overScrollMode = RecyclerView.OVER_SCROLL_NEVER

            // ✅ ADD ItemDecoration for persistent spacing
            rv.addItemDecoration(StackItemDecoration(
                gapDp = 4f,
                overlapPercent = 0.65f
            ))

            // ✅ Use TightStackPageTransformer for visual effects
            binding.viewPager.setPageTransformer(
                TightStackPageTransformer(
                    maxVisible = 3,
                    gapDp = 0f,
                    scaleStep = 0.08f,
                    yOffsetDp = 12f,
                    minAlpha = 0.85f,
                    fadeOnDepth = true
                )
            )
        }
    }
}