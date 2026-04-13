package com.example.appforhr.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appforhr.data.viewmodel.WorkTimeViewModel
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun WorkTimeScreen(
    employeeId: Int,
    onBack: () -> Unit
) {

    // Цветовая палитра (из EmployeeListScreen)
    val primaryPurple = Color(0xFF7C3AED)
    val darkPurple = Color(0xFF5B21B6)
    val lightPurple = Color(0xFFA78BFA)
    val ultraLightPurple = Color(0xFFEDE9FE)
    val accentPurple = Color(0xFF8B5CF6)
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF5F3FF),
            Color(0xFFFFFFFF)
        )
    )

    val viewModel: WorkTimeViewModel = viewModel()

    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var currentMonth by remember { mutableStateOf(YearMonth.now()) }

    val workDays by viewModel
        .getWorkTime(employeeId)
        .collectAsState(initial = emptyList())

    val totalHours = workDays.sumOf { it.hours }

    val monthHours = workDays
        .filter {
            it.date.monthValue == currentMonth.monthValue &&
                    it.date.year == currentMonth.year
        }
        .sumOf { it.hours }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Учёт рабочего времени",
                        style = MaterialTheme.typography.h6.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Назад",
                            tint = Color.White
                        )
                    }
                },
                backgroundColor = primaryPurple,
                contentColor = Color.White,
                elevation = 8.dp
            )
        },
        backgroundColor = Color(0xFFF5F3FF)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(backgroundGradient)
                .verticalScroll(rememberScrollState())
                .padding(12.dp)
        ) {

            /* -------- КАРТОЧКА СО СТАТИСТИКОЙ -------- */

            Card(
                elevation = 4.dp,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                backgroundColor = Color.White
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    primaryPurple.copy(alpha = 0.1f),
                                    ultraLightPurple.copy(alpha = 0.3f)
                                )
                            )
                        )
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {

                        // Часы за месяц
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = null,
                                tint = primaryPurple,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "Часы за месяц",
                                style = MaterialTheme.typography.caption.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                "$monthHours ч",
                                style = MaterialTheme.typography.h6.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = primaryPurple
                                )
                            )
                        }

                        // Разделитель
                        Divider(
                            color = lightPurple.copy(alpha = 0.3f),
                            modifier = Modifier
                                .width(1.dp)
                                .height(60.dp)
                        )

                        // Всего часов
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = null,
                                tint = accentPurple,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "Всего часов",
                                style = MaterialTheme.typography.caption.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                "$totalHours ч",
                                style = MaterialTheme.typography.h6.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = accentPurple
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            /* -------- КАЛЕНДАРЬ -------- */

            SimpleCalendar(
                currentMonth = currentMonth,
                selectedDate = selectedDate,
                onDateSelected = {
                    selectedDate = it
                    currentMonth = YearMonth.from(it)
                },
                hoursForDate = { date ->
                    workDays.find { it.date == date }?.hours ?: 0
                }
            )

            Spacer(modifier = Modifier.height(18.dp))

            /* -------- УПРАВЛЕНИЕ ЧАСАМИ -------- */

            Text(
                "Управление часами",
                style = MaterialTheme.typography.subtitle1.copy(
                    fontWeight = FontWeight.Bold,
                    color = darkPurple
                ),
                modifier = Modifier.padding(bottom = 10.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                // Строка 1: +1ч и -1ч
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            viewModel.addHours(employeeId, selectedDate, 1)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = primaryPurple,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "+1ч",
                            style = MaterialTheme.typography.button.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }

                    Button(
                        onClick = {
                            viewModel.addHours(employeeId, selectedDate, -1)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFFEF4444),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "-1ч",
                            style = MaterialTheme.typography.button.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                // Строка 2: +8ч и -8ч
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            viewModel.addHours(employeeId, selectedDate, 8)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = accentPurple,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "+8ч",
                            style = MaterialTheme.typography.button.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }

                    Button(
                        onClick = {
                            viewModel.addHours(employeeId, selectedDate, -8)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFFDC2626),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "-8ч",
                            style = MaterialTheme.typography.button.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                // Строка 3: Авто график 5/2
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    onClick = {

                        val startOfMonth = currentMonth.atDay(1)
                        val endOfMonth = currentMonth.atEndOfMonth()

                        var date = startOfMonth

                        while (!date.isAfter(endOfMonth)) {

                            if (date.dayOfWeek != DayOfWeek.SATURDAY &&
                                date.dayOfWeek != DayOfWeek.SUNDAY
                            ) {
                                viewModel.addHours(employeeId, date, 8)
                            }

                            date = date.plusDays(1)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = darkPurple,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    elevation = ButtonDefaults.elevation(defaultElevation = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Авто график 5/2 на месяц",
                        style = MaterialTheme.typography.button.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}