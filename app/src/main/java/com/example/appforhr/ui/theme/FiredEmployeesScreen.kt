package com.example.appforhr.ui.theme

import android.app.Application
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appforhr.data.entity.EmployeeEntity
import com.example.appforhr.data.viewmodel.EmployeeViewModel

@Composable
fun FiredEmployeesScreen(
    onBack: () -> Unit
) {

    // Цветовая палитра
    val primaryPurple = Color(0xFF7C3AED)
    val darkPurple = Color(0xFF5B21B6)
    val lightPurple = Color(0xFFA78BFA)
    val ultraLightPurple = Color(0xFFEDE9FE)
    val accentPurple = Color(0xFF8B5CF6)
    val archiveGray = Color(0xFF64748B) // Серый для архива
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF5F3FF),
            Color(0xFFFFFFFF)
        )
    )

    val context = LocalContext.current

    val viewModel: EmployeeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val employees by viewModel.firedEmployees.collectAsState()

    var selectedEmployee by remember { mutableStateOf<EmployeeEntity?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Архив уволенных",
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
        ) {

            /* -------- ЗАГОЛОВОК С ИНФОРМАЦИЕЙ -------- */

            Card(
                elevation = 4.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                backgroundColor = Color.White
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    archiveGray.copy(alpha = 0.1f),
                                    ultraLightPurple.copy(alpha = 0.2f)
                                )
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = primaryPurple,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Всего в архиве: ${employees.size}",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = darkPurple
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Нажмите на карточку для восстановления",
                                style = MaterialTheme.typography.caption.copy(
                                    color = darkPurple.copy(alpha = 0.6f)
                                )
                            )
                        }
                    }
                }
            }

            /* -------- СПИСОК УВОЛЕННЫХ СОТРУДНИКОВ -------- */

            if (employees.isEmpty()) {
                // Пустое состояние
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = lightPurple.copy(alpha = 0.5f),
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Архив пуст",
                            style = MaterialTheme.typography.h6.copy(
                                color = archiveGray.copy(alpha = 0.6f),
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {

                    items(employees) { employee ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedEmployee = employee
                                },
                            elevation = 3.dp,
                            shape = RoundedCornerShape(16.dp),
                            backgroundColor = Color.White
                        ) {

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                Color.White,
                                                archiveGray.copy(alpha = 0.08f)
                                            )
                                        )
                                    )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    // Аватар/Иконка
                                    Card(
                                        shape = CircleShape,
                                        backgroundColor = archiveGray.copy(alpha = 0.15f),
                                        elevation = 2.dp,
                                        modifier = Modifier.size(60.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.fillMaxSize()
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Person,
                                                contentDescription = null,
                                                tint = archiveGray,
                                                modifier = Modifier.size(32.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(14.dp))

                                    // Информация
                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = "${employee.lastName} ${employee.firstName} ${employee.middleName}",
                                            style = MaterialTheme.typography.subtitle1.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = darkPurple
                                            )
                                        )

                                        Spacer(modifier = Modifier.height(6.dp))

                                        // Должность
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(vertical = 2.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(5.dp)
                                                    .clip(CircleShape)
                                                    .background(archiveGray)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = employee.positionName,
                                                style = MaterialTheme.typography.body2.copy(
                                                    fontWeight = FontWeight.Medium,
                                                    color = darkPurple.copy(alpha = 0.7f)
                                                )
                                            )
                                        }

                                        // Отдел
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(vertical = 2.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(5.dp)
                                                    .clip(CircleShape)
                                                    .background(lightPurple)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = employee.department,
                                                style = MaterialTheme.typography.body2.copy(
                                                    color = darkPurple.copy(alpha = 0.6f)
                                                )
                                            )
                                        }
                                    }

                                    // Иконка восстановления
                                    Card(
                                        shape = CircleShape,
                                        backgroundColor = primaryPurple.copy(alpha = 0.15f),
                                        elevation = 0.dp,
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.fillMaxSize()
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Refresh,
                                                contentDescription = "Восстановить",
                                                tint = primaryPurple,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* -------- СТИЛЬНЫЙ ДИАЛОГ ВОССТАНОВЛЕНИЯ -------- */

    selectedEmployee?.let { emp ->

        Dialog(onDismissRequest = { selectedEmployee = null }) {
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

                    // Иконка и заголовок
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Card(
                            shape = CircleShape,
                            backgroundColor = primaryPurple.copy(alpha = 0.15f),
                            elevation = 0.dp,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = null,
                                    tint = primaryPurple,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Восстановление",
                            style = MaterialTheme.typography.h6.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Информация о сотруднике
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = primaryPurple.copy(alpha = 0.08f),
                        elevation = 0.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Text(
                                text = "${emp.lastName} ${emp.firstName} ${emp.middleName}",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = darkPurple
                                )
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = emp.positionName,
                                style = MaterialTheme.typography.body2.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                )
                            )
                            Text(
                                text = emp.department,
                                style = MaterialTheme.typography.body2.copy(
                                    color = darkPurple.copy(alpha = 0.6f)
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Кнопки
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Отмена
                        Button(
                            onClick = { selectedEmployee = null },
                            modifier = Modifier.weight(1f).height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = lightPurple.copy(alpha = 0.3f),
                                contentColor = darkPurple
                            ),
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.elevation(defaultElevation = 0.dp)
                        ) {
                            Text(
                                "Отмена",
                                style = MaterialTheme.typography.button.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }

                        // Восстановить
                        Button(
                            onClick = {
                                viewModel.restoreEmployee(emp)
                                selectedEmployee = null
                            },
                            modifier = Modifier.weight(1f).height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = primaryPurple,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.elevation(defaultElevation = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                "Восстановить",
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