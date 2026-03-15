package com.sarvarbeksarparbayev.mystore.core.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.valentinilk.shimmer.rememberShimmer
import com.valentinilk.shimmer.shimmer
import com.valentinilk.shimmer.ShimmerBounds
@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    height: Dp? = null,
    width: Dp? = null
) {

    val shimmer = rememberShimmer( shimmerBounds = ShimmerBounds.View)

    Box(
        modifier = modifier
            .then(
                if (height != null) Modifier.height(height)
                else Modifier
            )
            .then(
                if (width != null) Modifier.width(width)
                else Modifier.fillMaxWidth()
            )
            .clip(RoundedCornerShape(12.dp))
            .background(Color.LightGray.copy(alpha = 0.5f))
            .shimmer(shimmer)
    )
}