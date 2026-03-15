package com.sarvarbeksarparbayev.mystore.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sarvarbeksarparbayev.mystore.core.common.ShimmerBox
import com.valentinilk.shimmer.ShimmerBounds
import com.valentinilk.shimmer.rememberShimmer
import com.valentinilk.shimmer.shimmer

@Composable
fun ProductDetailShimmer() {
    val shimmer = rememberShimmer(shimmerBounds = ShimmerBounds.View)

    Box(Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 90.dp)
        ) {

            Box {
                ShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp),
                )
            }

            Card(
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {

                    ShimmerBox(
                        modifier = Modifier.width(100.dp),
                        height = 16.dp
                    )

                    Spacer(Modifier.height(6.dp))

                    ShimmerBox(
                        modifier = Modifier.fillMaxWidth(0.7f),
                        height = 32.dp
                    )

                    Spacer(Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .background(Color.LightGray, CircleShape)
                                .shimmer(shimmer)
                        )

                        Spacer(Modifier.width(4.dp))

                        ShimmerBox(
                            modifier = Modifier.width(40.dp),
                            height = 20.dp
                        )

                        Spacer(Modifier.width(6.dp))

                        ShimmerBox(
                            modifier = Modifier.width(90.dp),
                            height = 16.dp
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    ShimmerBox(
                        modifier = Modifier.width(120.dp),
                        height = 40.dp
                    )

                    Spacer(Modifier.height(16.dp))

                    ShimmerBox(
                        modifier = Modifier.width(100.dp),
                        height = 24.dp
                    )

                    Spacer(Modifier.height(6.dp))

                    repeat(4) {
                        ShimmerBox(
                            modifier = Modifier.fillMaxWidth(),
                            height = 18.dp
                        )
                        Spacer(Modifier.height(6.dp))
                    }

                    Spacer(Modifier.height(4.dp))

                    ShimmerBox(
                        modifier = Modifier.width(90.dp),
                        height = 20.dp
                    )
                }
            }
        }

        Card(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ShimmerBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                )
            }
        }
    }
}