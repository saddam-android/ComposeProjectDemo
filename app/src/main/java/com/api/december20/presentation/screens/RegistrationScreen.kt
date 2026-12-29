package com.api.december20.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.api.december20.R
import com.api.december20.navigation.Routes
import com.api.december20.ui.theme.December20Theme


@Composable
fun RegistrationScreen(modifier: Modifier = Modifier, navController: NavHostController) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    val isValid by remember {
        derivedStateOf {
            name.isBlank() && name.length >= 10 &&
                    email.isBlank() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email)
                .matches() &&
                    phone.isBlank() && phone.length >= 10 &&
                    password.isBlank() && password.length >= 15
        }
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.white))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp)
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "Registration Form Screen",
                style = MaterialTheme.typography.bodyLarge,
                color = colorResource(R.color.black),
                fontSize = 25.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(25.dp))
            OutlinedTextField(
                value = name, onValueChange = {
                    name = it
                    nameError = false
                },
                label = { Text(text = "Name") },
                placeholder = { Text(text = "User name") },
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            if (nameError) {
                Text(
                    text = "Please enter correct user name....",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = email, onValueChange = {
                    email = it
                    emailError = false
                },
                label = { Text(text = "Email") },
                placeholder = { Text(text = "Email id") },
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            if (emailError) {
                Text(
                    text = "Please enter valid email id....",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = phone, onValueChange = {
                    phone = it
                    phoneError = false
                },
                label = { Text(text = "Phone") },
                placeholder = { Text(text = "Phone no") },
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            if (phoneError) {
                Text(
                    text = "Please enter correct user name....",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = password, onValueChange = {
                    password = it
                    passwordError = false
                },
                label = { Text(text = "Password") },
                placeholder = { Text(text = "Password") },
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            if (passwordError) {
                Text(
                    text = "Please enter correct user name....",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp
                )
            }
            Button(
                onClick = {
                    var valid = true
                    if (name.isBlank() || name.length <= 10) {
                        nameError = true
                        valid = false
                    }
                    if (email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email)
                            .matches()
                    ) {
                        emailError = true
                        valid = false
                    }
                    if (phone.isBlank() || phone.length <= 10) {
                        phoneError = true
                        valid = false
                    }
                    if (password.isBlank() || password.length <= 15) {
                        passwordError = true
                        valid = false
                    }
                    if (valid) {
                        println("registration_success: $name,$email,$phone,$password")
                        navController.navigate(route = Routes.RegistrationWelcome.createRout(name = name,email = email,phone = phone,password = password)){
                            popUpTo(route = Routes.RegistrationScreen.rout){
                                inclusive = false
                            }
                        }
                    }
                }, enabled = isValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 45.dp)
            ) { Text(text = "Submit") }
        }
    }


}

@Composable
@Preview
fun RegistrationPreview() {
    val navController = rememberNavController()
    December20Theme {
        RegistrationScreen(navController = navController)
    }
}