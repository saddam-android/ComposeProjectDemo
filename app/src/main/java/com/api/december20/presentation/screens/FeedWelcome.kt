package com.api.december20.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.api.december20.R
import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.ui.theme.December20Theme


@Composable
fun FeedWelcome(item: FeedResponseModel.Result?, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.white)),
        contentAlignment = Alignment.Center
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp)) {
            AsyncImage(
                model = item?.image ?: "",
                contentDescription = item?.name ?: "",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Id:${item?.id ?: 0}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(R.color.black),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Name:${item?.name ?: 0}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(R.color.black),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Gender:${item?.gender ?: 0}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(R.color.black),
                fontSize = 16.sp
            )

        }
    }

}

@Composable
@Preview
fun FeedWelcomePreview() {
    val item = FeedResponseModel.Result(id = 0, name = "Android", gender = "Male", image = "")
    December20Theme {
        FeedWelcome(item = item)
    }

}