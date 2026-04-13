package com.example.appforhr.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.window.Dialog
import com.example.appforhr.data.entity.EmployeeEntity
import com.example.appforhr.data.entity.Vacation
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun VacationCalendar(
    month: YearMonth,
    vacations: List<Vacation>,
    employees: List<EmployeeEntity>,
    startDate: LocalDate?,
    endDate: LocalDate?,
    onDayClick: (LocalDate) -> Unit
) {
    // Цветовая палитра
    val primaryPurple = Color(0xFF7C3AED)
    val darkPurple = Color(0xFF5B21B6)
    val lightPurple = Color(0xFFA78BFA)
    val ultraLightPurple = Color(0xFFEDE9FE)
    val accentPurple = Color(0xFF8B5CF6)
    val vacationColor = Color(0xFFEC4899) // Розовый для отпусков
    val selectionColor = Color(0xFF10B981) // Зеленый для выбора

    val daysInMonth = month.lengthOfMonth()
    val firstDayOfMonth = (month.atDay(1).dayOfWeek.value + 6) % 7 // Пн = 0

    var selectedDayEmployees by remember { mutableStateOf<List<EmployeeEntity>>(emptyList()) }
    var showDialog by remember { mutableStateOf(false) }

    Column {
        // Дни недели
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
                val daysOfWeek = listOf("Пн","Вт","Ср","Чт","Пт","Сб","Вс")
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

        var dayCounter = 1
        for (week in 0..5) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                for (dow in 0..6) {
                    if (week == 0 && dow < firstDayOfMonth) {
                        Box(modifier = Modifier.weight(1f).height(56.dp)) {}
                    } else if (dayCounter <= daysInMonth) {
                        val date = month.atDay(dayCounter)

                        // Сотрудники в отпуске на этот день
                        val employeesOnDay = vacations.filter {
                            val start = LocalDate.parse(it.startDate)
                            val end = LocalDate.parse(it.endDate)
                            date >= start && date <= end
                        }.mapNotNull { vac -> employees.find { it.id == vac.employeeId } }

                        val firstEmployee = employeesOnDay.firstOrNull()
                        val extraCount = if (employeesOnDay.size > 1) employeesOnDay.size - 1 else 0

                        val isInSelection = startDate != null && endDate != null &&
                                !date.isBefore(startDate) && !date.isAfter(endDate)
                        val isStartSelection = startDate != null && endDate == null && date == startDate
                        val hasVacations = employeesOnDay.isNotEmpty()

                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .clickable {
                                    onDayClick(date)
                                    if (employeesOnDay.isNotEmpty()) {
                                        selectedDayEmployees = employeesOnDay
                                        showDialog = true
                                    }
                                },
                            elevation = when {
                                isInSelection || isStartSelection -> 5.dp
                                hasVacations -> 3.dp
                                else -> 1.dp
                            },
                            shape = RoundedCornerShape(10.dp),
                            backgroundColor = when {
                                isInSelection || isStartSelection -> selectionColor.copy(alpha = 0.85f)
                                hasVacations -> vacationColor.copy(alpha = 0.2f)
                                else -> Color.White
                            }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        when {
                                            isInSelection || isStartSelection -> Brush.radialGradient(
                                                colors = listOf(
                                                    selectionColor.copy(alpha = 0.85f),
                                                    selectionColor.copy(alpha = 0.65f)
                                                )
                                            )
                                            hasVacations -> Brush.linearGradient(
                                                colors = listOf(
                                                    vacationColor.copy(alpha = 0.2f),
                                                    vacationColor.copy(alpha = 0.15f)
                                                )
                                            )
                                            else -> Brush.linearGradient(
                                                colors = listOf(Color.Transparent, Color.Transparent)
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
                                            fontWeight = if (isInSelection || isStartSelection) FontWeight.Bold else FontWeight.Medium,
                                            color = if (isInSelection || isStartSelection) Color.White else darkPurple
                                        )
                                    )
                                    if (firstEmployee != null) {
                                        val displayText = buildString {
                                            append("${firstEmployee.lastName} ${firstEmployee.firstName.first()}.")
                                            if (extraCount > 0) append(" +$extraCount")
                                        }
                                        Text(
                                            text = displayText,
                                            style = MaterialTheme.typography.caption.copy(
                                                fontSize = MaterialTheme.typography.caption.fontSize * 0.75f,
                                                color = if (isInSelection || isStartSelection) Color.White else vacationColor,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }
                                }
                            }
                        }

                        dayCounter++
                    } else {
                        Box(modifier = Modifier.weight(1f).height(56.dp)) {}
                    }
                }
            }
            if (week < 5) {
                Spacer(modifier = Modifier.height(5.dp))
            }
        }

        // Стильный диалог со всеми сотрудниками в отпуске
        if (showDialog) {
            Dialog(onDismissRequest = { showDialog = false }) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    elevation = 8.dp,
                    backgroundColor = Color.White
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        ultraLightPurple.copy(alpha = 0.3f),
                                        Color.White
                                    )
                                )
                            )
                            .padding(24.dp)
                    ) {
                        Text(
                            text = "Сотрудники в отпуске",
                            style = MaterialTheme.typography.h6.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        selectedDayEmployees.forEach { emp ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                backgroundColor = vacationColor.copy(alpha = 0.1f),
                                elevation = 0.dp,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${emp.lastName} ${emp.firstName} ${emp.middleName}",
                                    style = MaterialTheme.typography.body2.copy(
                                        color = darkPurple,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { showDialog = false },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = primaryPurple,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                        ) {
                            Text(
                                "Закрыть",
                                style = MaterialTheme.typography.button.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}