package com.yourdomain.tractorrentalapp.ui.screens.auth // Adjust package name

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.yourdomain.tractorrentalapp.ui.theme.TractorRentalAppTheme

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@androidx.compose.runtime.Composable
fun LoginScreen(navController: NavController) {
    var phoneNumber by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf("") }
    val isLoading by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(false) } // For a loading indicator later

    androidx.compose.foundation.layout.Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        androidx.compose.material3.Text("Welcome to Tractor Rental", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))

        androidx.compose.material3.OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { androidx.compose.material3.Text("Phone Number (e.g., +91XXXXXXXXXX)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))

        androidx.compose.material3.Button(
            onClick = {
                // TODO: Implement phone number validation and OTP sending logic
                // For now, let's just print it.
                println("Phone number entered: $phoneNumber")
                // Example navigation (will be refined with ViewModel)
                // navController.navigate(Screen.Otp.createRoute("dummyVerificationId"))
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading && phoneNumber.length > 9 // Basic validation
        ) {
            if (isLoading) {
                androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(24.dp), color = androidx.compose.material3.MaterialTheme.colorScheme.onPrimary)
            } else {
                androidx.compose.material3.Text("Send OTP")
            }
        }
    }
}

@Preview(showBackground = true)
@androidx.compose.runtime.Composable
fun LoginScreenPreview() {
    TractorRentalAppTheme {
        LoginScreen(navController = rememberNavController())
    }
}
    