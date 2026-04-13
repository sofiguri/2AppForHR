package com.example.appforhr.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.draw.clip
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun SimpleCalendar(
    currentMonth: YearMonth,
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    hoursForDate: (LocalDate) -> Int
) {

    // Цветовая палитра (из EmployeeListScreen)
    val primaryPurple = Color(0xFF7C3AED)
    val darkPurple = Color(0xFF5B21B6)
    val lightPurple = Color(0xFFA78BFA)
    val ultraLightPurple = Color(0xFFEDE9FE)

    val russianLocale = Locale("ru")
    val monthFormatter = DateTimeFormatter.ofPattern("LLLL yyyy", russianLocale)

    val firstDayOfMonth = currentMonth.atDay(1)
    val daysInMonth = currentMonth.lengthOfMonth()

    val startOffset = firstDayOfMonth.dayOfWeek.value - 1

    val daysOfWeek = listOf("Пн","Вт","Ср","Чт","Пт","Сб","Вс")

    Column {

        /* -------- Заголовок месяца -------- */

        Card(
            shape = RoundedCornerShape(14.dp),
            elevation = 3.dp,
            backgroundColor = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                primaryPurple.copy(alpha = 0.08f),
                                ultraLightPurple.copy(alpha = 0.3f)
                            )
                        )
                    )
                    .padding(vertical = 10.dp, horizontal = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(
                        onClick = {
                            onDateSelected(selectedDate.minusMonths(1))
                        },
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(primaryPurple.copy(alpha = 0.15f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Предыдущий месяц",
                            tint = primaryPurple,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Text(
                        text = currentMonth.format(monthFormatter)
                            .replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.subtitle1.copy(
                            fontWeight = FontWeight.Bold,
                            color = darkPurple
                        )
                    )

                    IconButton(
                        onClick = {
                            onDateSelected(selectedDate.plusMonths(1))
                        },
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(primaryPurple.copy(alpha = 0.15f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Следующий месяц",
                            tint = primaryPurple,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        /* -------- Дни недели -------- */

        Card(
            shape = RoundedCornerShape(10.dp),
            elevation = 2.dp,
            backgroundColor = ultraLightPurple.copy(alpha = 0.4f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {

                daysOfWeek.forEach { day ->

                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = day,
                            style = MaterialTheme.typography.caption.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        val totalCells = daysInMonth + startOffset
        val rows = (totalCells / 7) + 1
        var dayCounter = 1

        repeat(rows) { row ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                for (column in 0..6) {

                    val cellIndex = row * 7 + column

                    if (cellIndex < startOffset || dayCounter > daysInMonth) {

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                        )

                    } else {

                        val date = currentMonth.atDay(dayCounter)
                        val isSelected = date == selectedDate
                        val hours = hoursForDate(date)
                        val isWeekend = date.dayOfWeek == DayOfWeek.SATURDAY ||
                                date.dayOfWeek == DayOfWeek.SUNDAY

                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .clickable {
                                    onDateSelected(date)
                                },
                            elevation = if (isSelected) 5.dp else 2.dp,
                            shape = RoundedCornerShape(10.dp),
                            backgroundColor = when {
                                isSelected -> primaryPurple
                                isWeekend -> ultraLightPurple.copy(alpha = 0.3f)
                                else -> Color.White
                            }
                        ) {

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        if (isSelected) {
                                            Brush.radialGradient(
                                                colors = listOf(
                                                    primaryPurple,
                                                    darkPurple
                                                )
                                            )
                                        } else {
                                            Brush.linearGradient(
                                                colors = listOf(
                                                    Color.Transparent,
                                                    Color.Transparent
                                                )
                                            )
                                        }
                                    )
                                    .padding(4.dp),
                                contentAlignment = Alignment.Center
                            ) {

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {

                                    Text(
                                        text = dayCounter.toString(),
                                        style = MaterialTheme.typography.body2.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (isSelected) Color.White else darkPurple
                                        )
                                    )

                                    if (hours != 0) {

                                        Spacer(modifier = Modifier.height(2.dp))

                                        Card(
                                            shape = RoundedCornerShape(5.dp),
                                            backgroundColor = if (isSelected)
                                                Color.White.copy(alpha = 0.3f)
                                            else
                                                primaryPurple.copy(alpha = 0.15f),
                                            elevation = 0.dp
                                        ) {
                                            Text(
                                                text = "${hours}ч",
                                                style = MaterialTheme.typography.caption.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isSelected) Color.White else primaryPurple,
                                                    fontSize = MaterialTheme.typography.caption.fontSize * 0.85f
                                                ),
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        dayCounter++
                    }
                }
            }

            if (row < rows - 1) {
                Spacer(modifier = Modifier.height(5.dp))
            }
        }
    }
}