package com.api.december20.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.api.december20.R
import com.api.december20.navigation.Routes
import com.api.december20.ui.theme.December20Theme


@Composable
fun RegistrationWelcomeScreen(
    name: String?,
    email: String?,
    phone: String?,
    password: String?,
    modifier: Modifier = Modifier,
    navController: NavHostController
) {

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.white)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
        ) {
            Text(
                text = "Name:${name ?: ""}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(
                    R.color.black
                ),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Email:${email?: ""}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(
                    R.color.black
                ),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Phone:${phone?: ""}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(
                    R.color.black
                ),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Password:${password?: ""}",
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(
                    R.color.black
                ),
                fontSize = 16.sp
            )
            Button(onClick = {
                navController.navigate(route = Routes.FeedHomeScreen.rout){
                    popUpTo (route = Routes.RegistrationWelcome.rout){
                        inclusive = false
                    }
                }
            },modifier = Modifier.fillMaxWidth().padding(vertical = 45.dp, horizontal = 15.dp)) {Text(text = "Submit") }


        }
    }
}

@Composable
@Preview
fun RegistrationWelcomePreview() {
    val navController = rememberNavController()
    December20Theme {
        RegistrationWelcomeScreen(
            name = "Android",
            email = "Android@gmail.com",
            phone = "9898767656",
            password = "Gffsgfg",
            navController = navController
        )
    }
}