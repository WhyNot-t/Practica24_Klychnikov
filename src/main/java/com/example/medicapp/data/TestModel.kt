package com.example.medicapp.data

data class TestItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: String,
    val category: String,
    val icon: Int // для иконки
)

data class NewsItem(
    val id: Int,
    val title: String,
    val description: String,
    val image: Int
)

// Пример данных
object TestData {
    val popularTests = listOf(
        TestItem(1, "Общий анализ крови", "Расширенный анализ", "1500 ₽", "Популярные", 0),
        TestItem(2, "Биохимия крови", "Комплексное исследование", "2500 ₽", "Популярные", 0),
        TestItem(3, "Гормональный профиль", "Щитовидная железа", "3200 ₽", "Популярные", 0),
        TestItem(4, "Витамин D", "Уровень витамина", "1800 ₽", "Популярные", 0)
    )

    val covidTests = listOf(
        TestItem(5, "ПЦР-тест COVID-19", "Мазок из носа", "1500 ₽", "Covid", 0),
        TestItem(6, "Антитела IgG", "Количественный тест", "1200 ₽", "Covid", 0),
        TestItem(7, "Антитела IgM", "Качественный тест", "1200 ₽", "Covid", 0)
    )

    val complexTests = listOf(
        TestItem(8, "Чекап организма", "Полное обследование", "8500 ₽", "Комплексные", 0),
        TestItem(9, "Спортивный чекап", "Для спортсменов", "6500 ₽", "Комплексные", 0),
        TestItem(10, "Гормональный чекап", "Полный профиль", "7200 ₽", "Комплексные", 0)
    )
}