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
import com.example.medicapp.ui.theme.SuccessGreen
import com.example.medicapp.ui.theme.TextGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePasswordScreen(navController: NavController) {
    // Состояние блоков (0 - пустой, 1 - заполнен синим)
    var blockStates by remember { mutableStateOf(listOf(0, 0, 0, 0)) }
    var currentStep by remember { mutableStateOf(0) }

    // Проверка: все блоки заполнены
    val isAllFilled = blockStates.all { it == 1 }

    // Функция для нажатия на цифру
    fun pressNumber() {
        if (currentStep < 4) {
            val newStates = blockStates.toMutableList()
            newStates[currentStep] = 1
            blockStates = newStates
            currentStep++
        }
    }

    // Функция для сброса (если нужно)
    fun resetBlocks() {
        blockStates = listOf(0, 0, 0, 0)
        currentStep = 0
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Создание пароля") },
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
                "Создайте пароль",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = PrimaryBlue
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Введите 4-значный пароль",
                color = TextGray,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Блоки (4 кружка)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (i in 0..3) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(
                                color = if (blockStates[i] == 1) PrimaryBlue else TextGray,
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (blockStates[i] == 1) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = "Filled",
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Заполните все блоки",
                color = if (isAllFilled) SuccessGreen else TextGray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Клавиатура с цифрами (как на скриншоте)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                for (i in 1..3) {
                    Button(
                        onClick = { pressNumber() },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (currentStep < 4) PrimaryBlue else TextGray
                        ),
                        enabled = currentStep < 4
                    ) {
                        Text(
                            i.toString(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                for (i in 4..6) {
                    Button(
                        onClick = { pressNumber() },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (currentStep < 4) PrimaryBlue else TextGray
                        ),
                        enabled = currentStep < 4
                    ) {
                        Text(
                            i.toString(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Кнопка "Сбросить"
                Button(
                    onClick = { resetBlocks() },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TextGray
                    )
                ) {
                    Text("⌫", fontSize = 24.sp, color = Color.White)
                }

                for (i in 8..9) {
                    Button(
                        onClick = { pressNumber() },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (currentStep < 4) PrimaryBlue else TextGray
                        ),
                        enabled = currentStep < 4
                    ) {
                        Text(
                            i.toString(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                // Кнопка "0"
                Button(
                    onClick = { pressNumber() },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentStep < 4) PrimaryBlue else TextGray
                    ),
                    enabled = currentStep < 4
                ) {
                    Text("0", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Кнопка "Пропустить" (переход на главный экран)
            TextButton(
                onClick = { navController.navigate("main") }
            ) {
                Text("Пропустить", color = PrimaryBlue, fontSize = 16.sp)
            }

            // Кнопка "Готово" (активна когда все блоки заполнены)
            if (isAllFilled) {
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { navController.navigate("main") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Готово", color = Color.White)
                }
            }
        }
    }
}