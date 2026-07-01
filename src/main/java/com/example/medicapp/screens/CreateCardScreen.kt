package com.example.medicapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.medicapp.ui.theme.PrimaryBlue
import com.example.medicapp.ui.theme.TextGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateCardScreen(navController: NavController) {
    var fullName by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }

    // Проверка: все поля заполнены
    val isFormValid = fullName.isNotEmpty() &&
            cardNumber.isNotEmpty() &&
            expiryDate.isNotEmpty() &&
            cvv.isNotEmpty()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Создание карты") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 32.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Заголовок
            Text(
                "Добавьте карту",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = PrimaryBlue
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Для оплаты анализов",
                color = TextGray,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Поле Имя
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = { Text("Имя на карте") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Поле Номер карты
            OutlinedTextField(
                value = cardNumber,
                onValueChange = { cardNumber = it },
                label = { Text("Номер карты") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Поля Срок и CVV (в ряд)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = expiryDate,
                    onValueChange = { expiryDate = it },
                    label = { Text("Срок (ММ/ГГ)") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = cvv,
                    onValueChange = { cvv = it },
                    label = { Text("CVV") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            // Кнопка (активна только если все поля заполнены)
            Button(
                onClick = { navController.navigate("email_code") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFormValid) PrimaryBlue else TextGray
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = isFormValid
            ) {
                Text(
                    "Продолжить",
                    color = if (isFormValid) Color.White else Color.White.copy(alpha = 0.5f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(
                onClick = { navController.navigate("email_code") }
            ) {
                Text("Уже есть аккаунт? Войти", color = PrimaryBlue)
            }
        }
    }
}