package com.sarvarbeksarparbayev.mystore.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sarvarbeksarparbayev.mystore.core.common.ShimmerBox

@Composable
fun ShimmerProductItem() {
    Card(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
        Column(modifier = Modifier.padding(8.dp)) {
            ShimmerBox(modifier = Modifier.height(150.dp).fillMaxWidth())

            Spacer(modifier = Modifier.height(10.dp))

            ShimmerBox(modifier = Modifier.height(20.dp).fillMaxWidth(0.8f))

            Spacer(modifier = Modifier.height(4.dp))

            ShimmerBox(modifier = Modifier.height(20.dp).fillMaxWidth(0.4f))
        }
    }
}