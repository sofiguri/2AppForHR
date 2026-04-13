package com.example.appforhr.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.ui.platform.LocalContext
import android.app.Application
import com.example.appforhr.data.enums.*
import com.example.appforhr.data.viewmodel.TrainingViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun TrainingFormScreen(
    employeeId: Int,
    onSave: () -> Unit,
    onBack: () -> Unit,
    onTraining: (Int) -> Unit,
) {

    val context = LocalContext.current

    val viewModel: TrainingViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var place by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var specialty by remember { mutableStateOf("") }

    var startDateError by remember { mutableStateOf<String?>(null) }
    var endDateError by remember { mutableStateOf<String?>(null) }
    var placeError by remember { mutableStateOf<String?>(null) }
    var cityError by remember { mutableStateOf<String?>(null) }
    var specialtyError by remember { mutableStateOf<String?>(null) }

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

    fun validate(): Boolean {
        var valid = true

        if (startDate.isBlank()) {
            startDateError = "Укажите дату начала"
            valid = false
        } else if (startDate.toLocalDateOrNull() == null) {
            startDateError = "Некорректная дата"
            valid = false
        } else {
            startDateError = null
        }

        if (endDate.isBlank()) {
            endDateError = "Укажите дату окончания"
            valid = false
        } else if (endDate.toLocalDateOrNull() == null) {
            endDateError = "Некорректная дата"
            valid = false
        } else {
            endDateError = null
        }

        if (place.isBlank()) {
            placeError = "Укажите место обучения"
            valid = false
        } else {
            placeError = null
        }

        if (city.isBlank()) {
            cityError = "Укажите город"
            valid = false
        } else {
            cityError = null
        }

        if (specialty.isBlank()) {
            specialtyError = "Укажите специальность"
            valid = false
        } else {
            specialtyError = null
        }

        return valid
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {

        // Заголовок с кнопкой назад - КОМПАКТНЫЙ
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = 4.dp,
            shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
            backgroundColor = primaryPurple
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                primaryPurple,
                                accentPurple
                            )
                        )
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Назад",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Text(
                        text = "Отправить на обучение",
                        style = MaterialTheme.typography.h6.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(20.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // Карточка с датами
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = 4.dp,
                shape = RoundedCornerShape(20.dp),
                backgroundColor = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = null,
                            tint = primaryPurple,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Даты обучения",
                            style = MaterialTheme.typography.subtitle1.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }

                    OutlinedTextField(
                        value = startDate,
                        onValueChange = { value ->
                            startDate = formatDateInput(value)
                            startDateError = null
                        },
                        label = { Text("Дата начала (гггг-мм-дд)", fontSize = 13.sp) },
                        placeholder = { Text("2024-01-15", fontSize = 14.sp) },
                        isError = startDateError != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = primaryPurple,
                            unfocusedBorderColor = lightPurple.copy(alpha = 0.4f),
                            cursorColor = primaryPurple,
                            focusedLabelColor = primaryPurple,
                            unfocusedLabelColor = darkPurple.copy(alpha = 0.6f),
                            textColor = darkPurple
                        ),
                        shape = RoundedCornerShape(12.dp),
                        textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                    )
                    if (startDateError != null) {
                        Text(
                            text = startDateError ?: "",
                            color = Color(0xFFDC2626),
                            style = MaterialTheme.typography.caption.copy(fontSize = 11.sp),
                            modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = endDate,
                        onValueChange = { value ->
                            endDate = formatDateInput(value)
                            endDateError = null
                        },
                        label = { Text("Дата окончания (гггг-мм-дд)", fontSize = 13.sp) },
                        placeholder = { Text("2024-02-15", fontSize = 14.sp) },
                        isError = endDateError != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = primaryPurple,
                            unfocusedBorderColor = lightPurple.copy(alpha = 0.4f),
                            cursorColor = primaryPurple,
                            focusedLabelColor = primaryPurple,
                            unfocusedLabelColor = darkPurple.copy(alpha = 0.6f),
                            textColor = darkPurple
                        ),
                        shape = RoundedCornerShape(12.dp),
                        textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                    )
                    if (endDateError != null) {
                        Text(
                            text = endDateError ?: "",
                            color = Color(0xFFDC2626),
                            style = MaterialTheme.typography.caption.copy(fontSize = 11.sp),
                            modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Карточка с местом
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = 3.dp,
                shape = RoundedCornerShape(16.dp),
                backgroundColor = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = primaryPurple,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Место обучения",
                            style = MaterialTheme.typography.subtitle1.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }

                    OutlinedTextField(
                        value = place,
                        onValueChange = { value ->
                            place = value
                            placeError = null
                        },
                        label = { Text("Учреждение", fontSize = 13.sp) },
                        placeholder = { Text("Московский университет", fontSize = 14.sp) },
                        isError = placeError != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = primaryPurple,
                            unfocusedBorderColor = lightPurple.copy(alpha = 0.4f),
                            cursorColor = primaryPurple,
                            focusedLabelColor = primaryPurple,
                            unfocusedLabelColor = darkPurple.copy(alpha = 0.6f),
                            textColor = darkPurple
                        ),
                        shape = RoundedCornerShape(12.dp),
                        textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                    )
                    if (placeError != null) {
                        Text(
                            text = placeError ?: "",
                            color = Color(0xFFDC2626),
                            style = MaterialTheme.typography.caption.copy(fontSize = 11.sp),
                            modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = city,
                        onValueChange = { value ->
                            city = value
                            cityError = null
                        },
                        label = { Text("Город", fontSize = 13.sp) },
                        placeholder = { Text("Москва", fontSize = 14.sp) },
                        isError = cityError != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = primaryPurple,
                            unfocusedBorderColor = lightPurple.copy(alpha = 0.4f),
                            cursorColor = primaryPurple,
                            focusedLabelColor = primaryPurple,
                            unfocusedLabelColor = darkPurple.copy(alpha = 0.6f),
                            textColor = darkPurple
                        ),
                        shape = RoundedCornerShape(12.dp),
                        textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                    )
                    if (cityError != null) {
                        Text(
                            text = cityError ?: "",
                            color = Color(0xFFDC2626),
                            style = MaterialTheme.typography.caption.copy(fontSize = 11.sp),
                            modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Карточка со специальностью
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = 3.dp,
                shape = RoundedCornerShape(16.dp),
                backgroundColor = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = primaryPurple,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Специальность",
                            style = MaterialTheme.typography.subtitle1.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }

                    OutlinedTextField(
                        value = specialty,
                        onValueChange = { value ->
                            specialty = value
                            specialtyError = null
                        },
                        label = { Text("Направление", fontSize = 13.sp) },
                        placeholder = { Text("Управление персоналом", fontSize = 14.sp) },
                        isError = specialtyError != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = primaryPurple,
                            unfocusedBorderColor = lightPurple.copy(alpha = 0.4f),
                            cursorColor = primaryPurple,
                            focusedLabelColor = primaryPurple,
                            unfocusedLabelColor = darkPurple.copy(alpha = 0.6f),
                            textColor = darkPurple
                        ),
                        shape = RoundedCornerShape(12.dp),
                        textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                    )
                    if (specialtyError != null) {
                        Text(
                            text = specialtyError ?: "",
                            color = Color(0xFFDC2626),
                            style = MaterialTheme.typography.caption.copy(fontSize = 11.sp),
                            modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Кнопка сохранения
            Button(
                onClick = {
                    if (!validate()) return@Button

                    viewModel.addTraining(
                        employeeId,
                        startDate.toLocalDateOrNull() ?: return@Button,
                        endDate.toLocalDateOrNull() ?: return@Button,
                        place,
                        city,
                        specialty
                    )

                    onSave()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = primaryPurple,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(14.dp),
                elevation = ButtonDefaults.elevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 6.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Отправить на обучение",
                    style = MaterialTheme.typography.button.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}