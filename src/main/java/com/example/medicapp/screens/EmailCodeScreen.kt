package com.example.medicapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.medicapp.ui.theme.PrimaryBlue
import com.example.medicapp.ui.theme.SuccessGreen
import com.example.medicapp.ui.theme.ErrorRed
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailCodeScreen(navController: NavController) {
    // Правильный код (например, 123456)
    val correctCode = "123456"

    // 6 полей для кода
    var codeDigits by remember {
        mutableStateOf(listOf("", "", "", "", "", ""))
    }
    var showError by remember { mutableStateOf(false) }
    var isCodeCorrect by remember { mutableStateOf(false) }

    // Таймер
    var timeLeft by remember { mutableStateOf(60) }
    var isTimerRunning by remember { mutableStateOf(true) }

    // Фокус на следующих полях
    var focusIndex by remember { mutableStateOf(0) }

    // Таймер
    LaunchedEffect(isTimerRunning) {
        while (isTimerRunning && timeLeft > 0) {
            delay(1000)
            timeLeft--
        }
        if (timeLeft == 0) {
            isTimerRunning = false
        }
    }

    // Проверка кода
    fun checkCode() {
        val enteredCode = codeDigits.joinToString("")
        if (enteredCode == correctCode) {
            isCodeCorrect = true
            showError = false
            // Переход через 1 секунду
            navController.navigate("create_password")
        } else {
            showError = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Код из Email") },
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
                "Введите код подтверждения",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = PrimaryBlue
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Мы отправили код на ваш email",
                color = Color.Gray,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(32.dp))

            // 6 полей для кода
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (i in 0..5) {
                    OutlinedTextField(
                        value = codeDigits[i],
                        onValueChange = { newValue ->
                            val newList = codeDigits.toMutableList()
                            if (newValue.length <= 1 && newValue.all { it.isDigit() }) {
                                newList[i] = newValue
                                codeDigits = newList
                                showError = false
                                // Автопереход на следующее поле
                                if (newValue.isNotEmpty() && i < 5) {
                                    focusIndex = i + 1
                                }
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .width(48.dp),
                        singleLine = true,
                        textAlign = TextAlign.Center,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = if (showError) ErrorRed else PrimaryBlue,
                            unfocusedBorderColor = if (showError) ErrorRed else Color.Gray
                        )
                    )
                }
            }

            // Ошибка
            if (showError) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Неверный код. Попробуйте снова.",
                    color = ErrorRed,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Таймер
            Text(
                if (isTimerRunning) "Осталось: ${timeLeft}с" else "Время истекло",
                color = if (isTimerRunning) PrimaryBlue else ErrorRed,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Кнопка "Подтвердить"
            Button(
                onClick = { checkCode() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (codeDigits.all { it.isNotEmpty() }) PrimaryBlue else Color.Gray
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = codeDigits.all { it.isNotEmpty() }
            ) {
                Text("Подтвердить")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Отправить код снова
            TextButton(
                onClick = {
                    timeLeft = 60
                    isTimerRunning = true
                },
                enabled = !isTimerRunning
            ) {
                Text(
                    if (isTimerRunning) "Отправить код снова" else "Отправить код снова",
                    color = if (isTimerRunning) Color.Gray else PrimaryBlue
                )
            }
        }
    }
}