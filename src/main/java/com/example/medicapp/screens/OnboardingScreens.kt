package com.example.medicapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.medicapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(2000)
        navController.navigate("onboarding") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBlue),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "СМАРТЛАБ",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 36.sp
            )
            Text(
                "Медицинские анализы",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 16.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    TextButton(onClick = { navController.navigate("login") }) {
                        Text("Пропустить", color = PrimaryBlue)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Иконка анализа
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(PrimaryBlue, shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "🧪",
                    fontSize = 60.sp
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Анализы",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                "Экспресс сбор и получение проб",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Индикаторы страниц
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(PrimaryBlue, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate("onboarding2") },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Text("Далее")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Onboarding2Screen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    TextButton(onClick = { navController.navigate("login") }) {
                        Text("Пропустить", color = PrimaryBlue)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Иконка уведомлений
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(SecondaryGreen, shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "🔔",
                    fontSize = 60.sp
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Уведомления",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                "Вы быстро узнаете о результатах",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(PrimaryBlue, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate("onboarding3") },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Text("Далее")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Onboarding3Screen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    TextButton(onClick = { navController.navigate("login") }) {
                        Text("Пропустить", color = PrimaryBlue)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Иконка мониторинга
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(AccentOrange, shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "💊",
                    fontSize = 60.sp
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Мониторинг",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                "Наши врачи всегда наблюдают за вашими показателями здоровья",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(PrimaryBlue, shape = MaterialTheme.shapes.medium)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate("login") },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Text("Завершить")
            }
        }
    }
}