package com.example.medicapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.medicapp.data.TestData
import com.example.medicapp.data.TestItem
import com.example.medicapp.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestsScreen(navController: NavController) {
    var searchText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Популярные") }
    var filteredTests by remember { mutableStateOf(TestData.popularTests) }
    var currentPage by remember { mutableStateOf(0) }

    val categories = listOf("Популярные", "Covid", "Комплексные")
    val scrollState = rememberScrollState()

    // Обновление списка при смене категории
    LaunchedEffect(selectedCategory) {
        filteredTests = when (selectedCategory) {
            "Популярные" -> TestData.popularTests
            "Covid" -> TestData.covidTests
            "Комплексные" -> TestData.complexTests
            else -> TestData.popularTests
        }
    }

    // Поиск
    LaunchedEffect(searchText) {
        if (searchText.isNotEmpty()) {
            val allTests = TestData.popularTests + TestData.covidTests + TestData.complexTests
            filteredTests = allTests.filter {
                it.name.contains(searchText, ignoreCase = true) ||
                        it.description.contains(searchText, ignoreCase = true)
            }
        } else {
            // Возврат к выбранной категории
            filteredTests = when (selectedCategory) {
                "Популярные" -> TestData.popularTests
                "Covid" -> TestData.covidTests
                "Комплексные" -> TestData.complexTests
                else -> TestData.popularTests
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Анализы", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue
                ),
                actions = {
                    IconButton(onClick = { /* Корзина */ }) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BackgroundLight),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Поиск
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                        Spacer(modifier = Modifier.width(8.dp))
                        TextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            placeholder = { Text("Поиск анализов...") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            singleLine = true
                        )
                    }
                }
            }

            // Категории
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category) },
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (selectedCategory == category) PrimaryBlue
                                    else Color.White
                                )
                        )
                    }
                }
            }

            // Список анализов
            items(filteredTests) { test ->
                TestCard(test = test)
            }

            // Акции и новости (горизонтальный скроллинг)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text(
                        "Акции и новости",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(3) { index ->
                            NewsCard(index)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TestCard(test: TestItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { /* Переход на детали */ },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    test.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Text(
                    test.description,
                    color = TextSecondary,
                    fontSize = 14.sp
                )
                Text(
                    test.price,
                    color = PrimaryBlue,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Button(
                onClick = { /* Добавить в корзину */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Заказать")
            }
        }
    }
}

@Composable
fun NewsCard(index: Int) {
    val titles = listOf(
        "Скидка 30% на анализы",
        "Новый тест на витамины",
        "Акция: комплексный чекап"
    )
    val descriptions = listOf(
        "До конца месяца все анализы со скидкой",
        "Узнайте уровень витаминов в организме",
        "Полное обследование по специальной цене"
    )

    Card(
        modifier = Modifier
            .width(250.dp)
            .height(120.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = when(index) {
                0 -> PrimaryBlue
                1 -> SecondaryGreen
                else -> AccentOrange
            }
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                titles[index],
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                descriptions[index],
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 14.sp
            )
        }
    }
}

// Пустые экраны для остальных вкладок
@Composable
fun NewsScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Новости", style = MaterialTheme.typography.titleLarge)
        Text("Здесь будут новости и акции")
    }
}

@Composable
fun CartScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Корзина", style = MaterialTheme.typography.titleLarge)
        Text("Ваша корзина пуста")
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Профиль", style = MaterialTheme.typography.titleLarge)
        Text("Информация о пользователе")
    }
}