package com.example.appforhr.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import android.app.Application
import com.example.appforhr.data.viewmodel.EmployeeViewModel
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight

enum class SortType {
    NAME_ASC,
    NAME_DESC,
    NEW_FIRST,
    OLD_FIRST
}

@Composable
fun EmployeeListScreen(
    onAddClick: () -> Unit,
    onEmployeeClick: (Int) -> Unit,
    onVacationCalendar: () -> Unit,
    onArchiveClick: () -> Unit
) {

    val context = LocalContext.current

    val viewModel: EmployeeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val employees by viewModel.activeEmployees.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var sortType by remember { mutableStateOf(SortType.NAME_ASC) }

    val filteredEmployees = employees.filter {
        val fullName =
            "${it.lastName} ${it.firstName} ${it.middleName}".lowercase()
        fullName.contains(searchQuery.lowercase())
    }

    val finalList = when (sortType) {
        SortType.NAME_ASC -> filteredEmployees.sortedBy { it.lastName }
        SortType.NAME_DESC -> filteredEmployees.sortedByDescending { it.lastName }
        SortType.NEW_FIRST -> filteredEmployees.sortedByDescending { it.id }
        SortType.OLD_FIRST -> filteredEmployees.sortedBy { it.id }
    }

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

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                backgroundColor = primaryPurple,
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Добавить")
            }
        },
        backgroundColor = Color(0xFFF5F3FF)
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(backgroundGradient)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {

            // Заголовок
            Text(
                text = "Сотрудники",
                style = MaterialTheme.typography.h4.copy(
                    fontWeight = FontWeight.Bold,
                    color = darkPurple
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            /* МЕНЮ */

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                /* КАЛЕНДАРЬ ОТПУСКОВ */

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(110.dp)
                        .clickable { onVacationCalendar() },
                    elevation = 4.dp,
                    shape = RoundedCornerShape(20.dp),
                    backgroundColor = Color.White
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        primaryPurple.copy(alpha = 0.1f),
                                        primaryPurple.copy(alpha = 0.05f)
                                    )
                                )
                            )
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = null,
                                tint = primaryPurple,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Календарь\nотпусков",
                                style = MaterialTheme.typography.body2.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = darkPurple
                                ),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                /* АРХИВ УВОЛЕННЫХ */

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(110.dp)
                        .clickable { onArchiveClick() },
                    elevation = 4.dp,
                    shape = RoundedCornerShape(20.dp),
                    backgroundColor = Color.White
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        primaryPurple.copy(alpha = 0.1f),
                                        primaryPurple.copy(alpha = 0.05f)
                                    )
                                )
                            )
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = primaryPurple,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Архив\nуволенных",
                                style = MaterialTheme.typography.body2.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = darkPurple
                                ),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            /* ПОИСК */

            Card(
                shape = RoundedCornerShape(16.dp),
                elevation = 2.dp,
                backgroundColor = Color.White
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = {
                        Text(
                            "Поиск по ФИО",
                            color = accentPurple.copy(alpha = 0.7f)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = primaryPurple
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = primaryPurple,
                        unfocusedBorderColor = lightPurple.copy(alpha = 0.3f),
                        cursorColor = primaryPurple,
                        textColor = darkPurple
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            /* СОРТИРОВКА */

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = {
                        sortType = when (sortType) {
                            SortType.NAME_ASC -> SortType.NAME_DESC
                            SortType.NAME_DESC -> SortType.NAME_ASC
                            else -> SortType.NAME_ASC
                        }
                    },
                    modifier = Modifier.weight(1f).height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = if (sortType == SortType.NAME_ASC || sortType == SortType.NAME_DESC)
                            primaryPurple else lightPurple.copy(alpha = 0.3f),
                        contentColor = if (sortType == SortType.NAME_ASC || sortType == SortType.NAME_DESC)
                            Color.White else darkPurple
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.elevation(
                        defaultElevation = if (sortType == SortType.NAME_ASC || sortType == SortType.NAME_DESC) 4.dp else 0.dp
                    )
                ) {
                    Text(
                        when (sortType) {
                            SortType.NAME_ASC -> "А-Я ▲"
                            SortType.NAME_DESC -> "Я-А ▼"
                            else -> "А-Я"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = {
                        sortType = when (sortType) {
                            SortType.NEW_FIRST -> SortType.OLD_FIRST
                            SortType.OLD_FIRST -> SortType.NEW_FIRST
                            else -> SortType.NEW_FIRST
                        }
                    },
                    modifier = Modifier.weight(1f).height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = if (sortType == SortType.NEW_FIRST || sortType == SortType.OLD_FIRST)
                            primaryPurple else lightPurple.copy(alpha = 0.3f),
                        contentColor = if (sortType == SortType.NEW_FIRST || sortType == SortType.OLD_FIRST)
                            Color.White else darkPurple
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.elevation(
                        defaultElevation = if (sortType == SortType.NEW_FIRST || sortType == SortType.OLD_FIRST) 4.dp else 0.dp
                    )
                ) {
                    Text(
                        when (sortType) {
                            SortType.NEW_FIRST -> "Новые ▼"
                            SortType.OLD_FIRST -> "Старые ▲"
                            else -> "Новые"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            /* СПИСОК СОТРУДНИКОВ */

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(finalList) { employee ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onEmployeeClick(employee.id) },
                        elevation = 3.dp,
                        shape = RoundedCornerShape(18.dp),
                        backgroundColor = Color.White
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color.White,
                                            ultraLightPurple.copy(alpha = 0.3f)
                                        )
                                    )
                                )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                // Левая часть: информация
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "${employee.lastName} ${employee.firstName} ${employee.middleName}",
                                        style = MaterialTheme.typography.h6.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = darkPurple
                                        )
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Должность с иконкой
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(primaryPurple)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = employee.positionName,
                                            style = MaterialTheme.typography.body2.copy(
                                                fontWeight = FontWeight.Medium,
                                                color = darkPurple.copy(alpha = 0.8f)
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
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(lightPurple)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = employee.department,
                                            style = MaterialTheme.typography.body2.copy(
                                                color = darkPurple.copy(alpha = 0.7f)
                                            )
                                        )
                                    }

                                    // Статус
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Card(
                                        shape = RoundedCornerShape(8.dp),
                                        backgroundColor = primaryPurple.copy(alpha = 0.15f),
                                        elevation = 0.dp
                                    ) {
                                        Text(
                                            text = employee.status.toRussian(),
                                            style = MaterialTheme.typography.caption.copy(
                                                fontWeight = FontWeight.SemiBold,
                                                color = primaryPurple
                                            ),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                // Правая часть: фото, если есть
                                employee.photoUri?.let { uri ->
                                    val bitmap = remember(uri) {
                                        try {
                                            BitmapFactory.decodeFile(uri)
                                        } catch (e: Exception) {
                                            null
                                        }
                                    }

                                    if (bitmap != null) {
                                        Card(
                                            shape = CircleShape,
                                            elevation = 4.dp,
                                            modifier = Modifier.padding(start = 12.dp)
                                        ) {
                                            Image(
                                                bitmap = bitmap.asImageBitmap(),
                                                contentDescription = "Фото сотрудника",
                                                modifier = Modifier
                                                    .size(90.dp)
                                                    .clip(CircleShape)
                                            )
                                        }
                                    } else {
                                        // Плейсхолдер если фото не загрузилось
                                        Card(
                                            shape = CircleShape,
                                            backgroundColor = ultraLightPurple,
                                            elevation = 2.dp,
                                            modifier = Modifier
                                                .padding(start = 12.dp)
                                                .size(90.dp)
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.fillMaxSize()
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Person,
                                                    contentDescription = null,
                                                    tint = primaryPurple,
                                                    modifier = Modifier.size(48.dp)
                                                )
                                            }
                                        }
                                    }
                                } ?: run {
                                    // Плейсхолдер если фото нет
                                    Card(
                                        shape = CircleShape,
                                        backgroundColor = ultraLightPurple,
                                        elevation = 2.dp,
                                        modifier = Modifier
                                            .padding(start = 12.dp)
                                            .size(90.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.fillMaxSize()
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Person,
                                                contentDescription = null,
                                                tint = primaryPurple,
                                                modifier = Modifier.size(48.dp)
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
}
