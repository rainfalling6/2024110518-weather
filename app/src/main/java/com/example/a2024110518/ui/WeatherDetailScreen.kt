package com.example.a2024110518.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a2024110518.data.City
import com.example.a2024110518.data.CurrentWeather
import com.example.a2024110518.data.DailyWeather
import com.example.a2024110518.data.WeatherInfo
import com.example.a2024110518.data.WeatherResponse
import com.example.a2024110518.data.weatherInfo
import com.example.a2024110518.data.windDirectionText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.roundToInt

/**
 * 第二个界面：显示所选城市的天气详情与未来 7 天预报。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherDetailScreen(
    cityId: String,
    onBack: () -> Unit,
    viewModel: WeatherViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(cityId) {
        viewModel.load(cityId)
    }

    val cityName = (uiState as? WeatherUiState.Success)?.city?.name ?: "天气详情"

    Scaffold(
        containerColor = Color(0xFFF3F8FF),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "返回"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "李逸凡2024110518",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = cityName,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "刷新"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val state = uiState) {
                is WeatherUiState.Loading -> LoadingContent("正在获取天气数据…")
                is WeatherUiState.Error -> ErrorContent(
                    message = state.message,
                    onRetry = { viewModel.refresh() }
                )

                is WeatherUiState.Success -> WeatherContent(
                    city = state.city,
                    weather = state.weather
                )
            }
        }
    }
}

@Composable
private fun WeatherContent(city: City, weather: WeatherResponse) {
    val current = weather.current
    val daily = weather.daily
    val isDay = current?.isDay != 0
    val currentInfo = weatherInfo(current?.weatherCode, isDay)
    val dates = daily?.dates ?: emptyList()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            HeroCard(city = city, current = current, info = currentInfo)
        }
        item {
            StatsRow(current)
        }
        if (daily != null) {
            item {
                SunTimesCard(daily)
            }
        }
        item {
            Text(
                text = "未来 7 天",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        itemsIndexed(dates) { index, date ->
            ForecastRow(
                index = index,
                date = date,
                code = daily?.weatherCodes?.getOrNull(index),
                max = daily?.temperatureMax?.getOrNull(index),
                min = daily?.temperatureMin?.getOrNull(index),
                precipitationProbability = daily?.precipitationProbability?.getOrNull(index)
            )
        }
        item {
            Text(
                text = "数据来源：Open-Meteo · 更新时间 ${formatUpdateTime(current?.time)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun HeroCard(city: City, current: CurrentWeather?, info: WeatherInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF1E6FD9), Color(0xFF38A3F5), Color(0xFF56CCF2))
                    )
                )
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = city.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${city.province} · ${city.description}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f),
                    maxLines = 3
                )
                Spacer(Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(info.iconRes),
                        contentDescription = info.description,
                        modifier = Modifier.size(88.dp)
                    )
                    Spacer(Modifier.width(18.dp))
                    Column {
                        Text(
                            text = formatTemperature(current?.temperature),
                            style = MaterialTheme.typography.displayMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = info.description,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "体感 ${formatTemperature(current?.apparentTemperature)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    HeroChip("降水 ${formatPrecipitation(current?.precipitation)}")
                    HeroChip("湿度 ${current?.humidity ?: "--"}%")
                    HeroChip("风速 ${formatWindSpeed(current?.windSpeed)}")
                }
            }
        }
    }
}

@Composable
private fun HeroChip(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(Color.White.copy(alpha = 0.18f))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White
        )
    }
}

@Composable
private fun StatsRow(current: CurrentWeather?) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        StatCard(
            label = "湿度",
            value = "${current?.humidity ?: "--"}%",
            hint = "相对湿度",
            modifier = Modifier.weight(1f)
        )
        StatCard(
            label = "风速",
            value = formatWindSpeed(current?.windSpeed),
            hint = windDirectionText(current?.windDirection).ifBlank { "风向未知" },
            modifier = Modifier.weight(1f)
        )
        StatCard(
            label = "气压",
            value = formatPressure(current?.pressure),
            hint = "海平面气压",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun StatCard(label: String, value: String, hint: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = hint,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun SunTimesCard(daily: DailyWeather) {
    val uvIndex = daily.uvIndex?.getOrNull(0)
    val precipitation = daily.precipitationProbability?.getOrNull(0)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SunItem("日出", daily.sunrise?.getOrNull(0)?.substringAfter("T") ?: "--")
            SunItem("日落", daily.sunset?.getOrNull(0)?.substringAfter("T") ?: "--")
            SunItem("紫外线", uvIndex?.let { String.format(Locale.CHINA, "%.1f", it) } ?: "--")
            SunItem("降水概率", precipitation?.let { "$it%" } ?: "--")
        }
    }
}

@Composable
private fun SunItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun ForecastRow(
    index: Int,
    date: String,
    code: Int?,
    max: Double?,
    min: Double?,
    precipitationProbability: Int?
) {
    val info = weatherInfo(code)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.width(64.dp)) {
                Text(
                    text = dayLabel(index, date),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = shortDate(date),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Image(
                painter = painterResource(info.iconRes),
                contentDescription = info.description,
                modifier = Modifier.size(36.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = info.description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${formatTemperature(max)} / ${formatTemperature(min)}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                if (precipitationProbability != null) {
                    Text(
                        text = "降水 $precipitationProbability%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

private fun formatTemperature(value: Double?): String =
    value?.let { "${it.roundToInt()}°" } ?: "--°"

private fun formatWindSpeed(value: Double?): String =
    value?.let { "${it.roundToInt()} km/h" } ?: "--"

private fun formatPressure(value: Double?): String =
    value?.let { "${it.roundToInt()} hPa" } ?: "--"

private fun formatPrecipitation(value: Double?): String =
    value?.let { String.format(Locale.CHINA, "%.1f mm", it) } ?: "--"

private fun formatUpdateTime(time: String?): String =
    time?.replace('T', ' ')?.takeLast(5) ?: "--"

private fun dayLabel(index: Int, date: String): String = when (index) {
    0 -> "今天"
    1 -> "明天"
    else -> weekdayLabel(date)
}

private fun weekdayLabel(date: String): String {
    return try {
        val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).parse(date)
            ?: return shortDate(date)
        val calendar = Calendar.getInstance().apply { time = parsed }
        when (calendar.get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> "周一"
            Calendar.TUESDAY -> "周二"
            Calendar.WEDNESDAY -> "周三"
            Calendar.THURSDAY -> "周四"
            Calendar.FRIDAY -> "周五"
            Calendar.SATURDAY -> "周六"
            else -> "周日"
        }
    } catch (_: Exception) {
        shortDate(date)
    }
}

private fun shortDate(date: String): String =
    if (date.length >= 10) date.substring(5).replace('-', '/') else date
