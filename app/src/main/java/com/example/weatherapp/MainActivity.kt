package com.example.weatherapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherApp() {
    val context = LocalContext.current

    val cities = listOf("moscow", "saint-petersburg", "kazan", "nizhny-novgorod", "sochi")
    val cityNames = listOf("Москва", "Санкт-Петербург", "Казань", "Нижний Новгород", "Сочи")
    val periods = listOf("details", "details/tomorrow", "details/week", "month")
    val periodNames = listOf("Сегодня", "Завтра", "10 дней", "Месяц")

    var selectedCity by remember { mutableIntStateOf(0) }
    var selectedPeriod by remember { mutableIntStateOf(0) }
    var cityExpanded by remember { mutableStateOf(false) }
    var periodExpanded by remember { mutableStateOf(false) }

    val url = "https://yandex.ru/pogoda/${cities[selectedCity]}/${periods[selectedPeriod]}"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(text = "Прогноз погоды", style = MaterialTheme.typography.headlineMedium)

        Text(text = "Город:")
        ExposedDropdownMenuBox(
            expanded = cityExpanded,
            onExpandedChange = { cityExpanded = it }
        ) {
            TextField(
                value = cityNames[selectedCity],
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = cityExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = cityExpanded,
                onDismissRequest = { cityExpanded = false }
            ) {
                cityNames.forEachIndexed { index, name ->
                    DropdownMenuItem(
                        text = { Text(name) },
                        onClick = {
                            selectedCity = index
                            cityExpanded = false
                        }
                    )
                }
            }
        }

        Text(text = "Период прогноза:")
        ExposedDropdownMenuBox(
            expanded = periodExpanded,
            onExpandedChange = { periodExpanded = it }
        ) {
            TextField(
                value = periodNames[selectedPeriod],
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = periodExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = periodExpanded,
                onDismissRequest = { periodExpanded = false }
            ) {
                periodNames.forEachIndexed { index, name ->
                    DropdownMenuItem(
                        text = { Text(name) },
                        onClick = {
                            selectedPeriod = index
                            periodExpanded = false
                        }
                    )
                }
            }
        }

        Text(text = "Ссылка: $url")

        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Открыть в браузере")
        }
    }
}
