package com.example.appforhr.ui.theme

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appforhr.data.entity.EmployeeEntity
import com.example.appforhr.data.entity.Vacation
import com.example.appforhr.data.viewmodel.EmployeeViewModel
import com.example.appforhr.data.viewmodel.VacationViewModel
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.*

@Composable
fun VacationCalendarScreen(
    onBack: () -> Unit
) {
    // Цветовая палитра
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

    val context = LocalContext.current

    val employeeViewModel: EmployeeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val vacationViewModel: VacationViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val employees by employeeViewModel.activeEmployees.collectAsState()
    val vacations by vacationViewModel.vacations.collectAsState()

    var selectedEmployee by remember { mutableStateOf<EmployeeEntity?>(null) }
    var startDate by remember { mutableStateOf<LocalDate?>(null) }
    var endDate by remember { mutableStateOf<LocalDate?>(null) }
    var currentMonth by remember { mutableStateOf(YearMonth.now()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Календарь отпусков",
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
                .padding(16.dp)
        ) {

            /* -------- ВЫБОР СОТРУДНИКА -------- */

            Text(
                "Выбрать сотрудника",
                style = MaterialTheme.typography.subtitle1.copy(
                    fontWeight = FontWeight.Bold,
                    color = darkPurple
                ),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            EmployeeDropdown(
                employees = employees,
                onSelected = { selectedEmployee = it }
            )

            Spacer(modifier = Modifier.height(20.dp))

            /* -------- НАВИГАЦИЯ ПО МЕСЯЦАМ -------- */

            MonthNavigation(
                currentMonth = currentMonth,
                onPrevMonth = { currentMonth = currentMonth.minusMonths(1) },
                onNextMonth = { currentMonth = currentMonth.plusMonths(1) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            /* -------- КАЛЕНДАРЬ -------- */

            VacationCalendar(
                month = currentMonth,
                vacations = vacations,
                employees = employees,
                startDate = startDate,
                endDate = endDate,
                onDayClick = { clickedDate ->
                    if (startDate == null) {
                        startDate = clickedDate
                    } else if (endDate == null && clickedDate >= startDate) {
                        endDate = clickedDate
                    } else {
                        startDate = clickedDate
                        endDate = null
                    }
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            /* -------- ИНФОРМАЦИЯ О ВЫБОРЕ -------- */

            if (startDate != null) {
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
                                        Color(0xFF10B981).copy(alpha = 0.1f),
                                        Color(0xFF10B981).copy(alpha = 0.05f)
                                    )
                                )
                            )
                            .padding(14.dp)
                    ) {
                        Column {
                            Text(
                                "Выбранный период:",
                                style = MaterialTheme.typography.caption.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                if (endDate != null) {
                                    "$startDate → $endDate"
                                } else {
                                    "$startDate"
                                },
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF10B981)
                                )
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            /* -------- КНОПКИ УПРАВЛЕНИЯ -------- */

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        val employee = selectedEmployee ?: return@Button
                        val start = startDate ?: return@Button
                        val end = endDate ?: start

                        // Проверка: есть ли пересечение с существующим отпуском
                        val conflict = vacations.any { vac ->
                            vac.employeeId == employee.id &&
                                    !(LocalDate.parse(vac.endDate) < start || LocalDate.parse(vac.startDate) > end)
                        }

                        if (conflict) {
                            errorMessage = "Ошибка: у сотрудника уже есть отпуск в этот день"
                            return@Button
                        }

                        vacationViewModel.insertVacation(
                            Vacation(
                                employeeId = employee.id,
                                startDate = start.toString(),
                                endDate = end.toString()
                            )
                        )

                        startDate = null
                        endDate = null
                        errorMessage = null
                    },
                    modifier = Modifier.weight(1f).height(52.dp),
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
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "Добавить отпуск",
                        style = MaterialTheme.typography.button.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Button(
                    onClick = {
                        val employee = selectedEmployee ?: return@Button
                        val start = startDate ?: return@Button
                        val end = endDate ?: start

                        vacations.filter {
                            it.employeeId == employee.id &&
                                    LocalDate.parse(it.startDate) <= end &&
                                    LocalDate.parse(it.endDate) >= start
                        }.forEach { vacationViewModel.deleteVacation(it) }

                        startDate = null
                        endDate = null
                        errorMessage = null
                    },
                    modifier = Modifier.weight(1f).height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFEF4444),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "Убрать отпуск",
                        style = MaterialTheme.typography.button.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            /* -------- СООБЩЕНИЕ ОБ ОШИБКЕ -------- */

            errorMessage?.let { msg ->
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Color(0xFFEF4444).copy(alpha = 0.15f),
                    elevation = 0.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = msg,
                        style = MaterialTheme.typography.body2.copy(
                            color = Color(0xFFDC2626),
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun MonthNavigation(
    currentMonth: YearMonth,
    onPrevMonth: () -> Unit,
    onNextMonth: () -> Unit
) {
    val primaryPurple = Color(0xFF7C3AED)
    val darkPurple = Color(0xFF5B21B6)
    val ultraLightPurple = Color(0xFFEDE9FE)

    val monthName = currentMonth.month.getDisplayName(TextStyle.FULL_STANDALONE, Locale("ru"))
    val year = currentMonth.year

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
                    onClick = onPrevMonth,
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
                    text = "$monthName $year".replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.subtitle1.copy(
                        fontWeight = FontWeight.Bold,
                        color = darkPurple
                    )
                )

                IconButton(
                    onClick = onNextMonth,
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
}