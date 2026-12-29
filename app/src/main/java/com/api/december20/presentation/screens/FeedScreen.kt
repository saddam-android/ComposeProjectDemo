package com.api.december20.presentation.screens

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.api.december20.R
import com.api.december20.domain.model.FeedResponseModel
import com.api.december20.navigation.Routes
import com.api.december20.presentation.FeedIntent
import com.api.december20.presentation.FeedUiStates
import com.api.december20.presentation.viewModel.FeedViewModel
import com.api.december20.ui.theme.December20Theme
import com.google.gson.Gson

@Composable
fun FeedHomeScreen(viewModel: FeedViewModel = hiltViewModel(),modifier: Modifier = Modifier,navController: NavHostController) {
    val data by viewModel.feedList.collectAsStateWithLifecycle()
    val dataSaveInstance by viewModel.feedCount.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        if (data.data.results.isEmpty()){
            viewModel.feedIntent(FeedIntent.ReLoadFeed)
        }
    }
    Box(modifier = modifier.fillMaxSize()){
        if (data.isLoading){
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }else{
            FeedListScreen(feed = data,viewModel,navController = navController)
        }
    }
}


@Composable
fun FeedListScreen(feed: FeedUiStates,viewModel: FeedViewModel,navController: NavHostController) {
    val dataSaveInstance by viewModel.feedCount.collectAsStateWithLifecycle()
    Column(modifier = Modifier.fillMaxWidth()) {
        if (feed.errorMessage.isNotEmpty()) {
            Text(
                text = "Error Message:${feed.errorMessage}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
                fontSize = 16.sp
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(items = dataSaveInstance, key = { it.id ?: it.hashCode() }) {feedData->
                    FeedItemScreen(item = feedData,navController = navController)

                }
            }
        }
    }

}

@Composable
fun FeedItemScreen(item: FeedResponseModel.Result,navController: NavHostController) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        shape = RectangleShape, onClick = {
            val feed= Uri.encode(Gson().toJson(item))
            navController.navigate(route = Routes.FeedWelcomeScreen.createRout(feedJson = feed)){
                popUpTo (route = Routes.FeedHomeScreen.rout){
                    inclusive = false
                }
            }
        }
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = item.image, contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "Id:${item.id}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorResource(R.color.black),
                    fontSize = 16.sp
                )
                Text(
                    text = "Name:${item.name}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorResource(R.color.black),
                    fontSize = 16.sp
                )
                Text(
                    text = "Gender:${item.gender}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorResource(R.color.black),
                    fontSize = 16.sp
                )
                Text(
                    text = "Status:${item.status}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorResource(R.color.black),
                    fontSize = 16.sp
                )
            }
        }
    }

}

@Preview
@Composable
fun FeedPreview() {
    val navController = rememberNavController()
    val feed = FeedResponseModel.Result(
        name = "Android",
        id = 0,
        image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
        gender = "Mail"
    )
    December20Theme {
        FeedItemScreen(item = feed,navController=navController)
    }
}