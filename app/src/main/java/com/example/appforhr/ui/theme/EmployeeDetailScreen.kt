package com.example.appforhr.ui.theme

import android.app.Application
import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appforhr.data.viewmodel.EmployeeViewModel
import com.example.appforhr.data.viewmodel.TrainingViewModel
import com.example.appforhr.saveImageToInternalStorage
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale

@Composable
fun EmployeeDetailScreen(
    employeeId: Int,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    onWorkTime: (Int) -> Unit,
    onTraining: (Int) -> Unit
) {

    val context = LocalContext.current

    val viewModel: EmployeeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val trainingViewModel: TrainingViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val trainings by trainingViewModel
        .getTrainings(employeeId)
        .collectAsState(initial = emptyList())

    var showDeleteDialog by remember { mutableStateOf(false) }
    var showFireDialog by remember { mutableStateOf(false) }

    val employee by viewModel
        .getEmployeeFlow(employeeId)
        .collectAsState(initial = null)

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

    employee?.let { emp ->

        val launcher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->
            uri?.let {
                val savedPath = saveImageToInternalStorage(context, it)
                if (savedPath != null) {
                    viewModel.updateEmployee(emp.copy(photoUri = savedPath))
                }
            }
        }

        Scaffold(
            topBar = {
                Card(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(bottomStart = 0.dp, bottomEnd = 0.dp),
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
                                .padding(horizontal = 8.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Кнопка назад
                            IconButton(onClick = onBack) {
                                Icon(
                                    Icons.Default.ArrowBack,
                                    contentDescription = "Назад",
                                    tint = Color.White
                                )
                            }

                            // Имя
                            Text(
                                text = "${emp.lastName} ${emp.firstName}",
                                style = MaterialTheme.typography.h6.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                ),
                                modifier = Modifier.weight(1f)
                            )

                            // Кнопки редактировать и удалить
                            Row {
                                Card(
                                    shape = CircleShape,
                                    backgroundColor = Color.White.copy(alpha = 0.2f),
                                    elevation = 0.dp
                                ) {
                                    IconButton(onClick = { onEdit(emp.id) }) {
                                        Icon(
                                            Icons.Default.Edit,
                                            contentDescription = "Редактировать",
                                            tint = Color.White
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Card(
                                    shape = CircleShape,
                                    backgroundColor = Color(0xFFDC2626).copy(alpha = 0.9f),
                                    elevation = 2.dp
                                ) {
                                    IconButton(onClick = { showDeleteDialog = true }) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Удалить",
                                            tint = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            backgroundColor = Color(0xFFF5F3FF)
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(backgroundGradient)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {

                /* КНОПКИ ДЕЙСТВИЙ */

                Card(
                    elevation = 3.dp,
                    shape = RoundedCornerShape(20.dp),
                    backgroundColor = Color.White,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ActionButton(
                                text = "Учет часов",
                                icon = Icons.Default.DateRange,
                                onClick = { onWorkTime(emp.id) },
                                backgroundColor = primaryPurple,
                                modifier = Modifier.weight(1f)
                            )

                            ActionButton(
                                text = "Уволить",
                                icon = Icons.Default.Refresh,
                                onClick = { showFireDialog = true },
                                backgroundColor = Color(0xFFDC2626),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ActionButton(
                                text = "Обучение",
                                icon = Icons.Default.Send,
                                onClick = { onTraining(emp.id) },
                                backgroundColor = accentPurple,
                                modifier = Modifier.weight(1f)
                            )

                            ActionButton(
                                text = "Загрузить фото",
                                icon = Icons.Default.AccountCircle,
                                onClick = { launcher.launch("image/*") },
                                backgroundColor = lightPurple,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                /* ФОТО */

                emp.photoUri?.let {
                    val bitmap = remember(it) {
                        try {
                            BitmapFactory.decodeFile(it)
                        } catch (e: Exception) {
                            null
                        }
                    }

                    bitmap?.let { bmp ->
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            elevation = 4.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 20.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                ultraLightPurple.copy(alpha = 0.3f),
                                                Color.White
                                            )
                                        )
                                    )
                                    .padding(24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "Фотография сотрудника",
                                        style = MaterialTheme.typography.subtitle1.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = darkPurple
                                        ),
                                        modifier = Modifier.padding(bottom = 16.dp)
                                    )

                                    Card(
                                        shape = CircleShape,
                                        elevation = 8.dp,
                                        modifier = Modifier.size(180.dp)
                                    ) {
                                        Image(
                                            bitmap = bmp.asImageBitmap(),
                                            contentDescription = "Фото сотрудника",
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .clip(CircleShape),
                                            contentScale = ContentScale.Crop
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                /* ЛИЧНЫЕ ДАННЫЕ */

                DetailSectionCard(
                    title = "Личные данные",
                    icon = Icons.Default.Person,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    DetailInfoRow("ФИО", "${emp.lastName} ${emp.firstName} ${emp.middleName}", darkPurple)
                    DetailInfoRow("Пол", emp.gender.toRussian(), darkPurple)
                    DetailInfoRow("Дата рождения", emp.birthDate.toUi(), darkPurple)
                }

                DetailSectionCard(
                    title = "Документы",
                    icon = Icons.Default.Home,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    DetailInfoRow("СНИЛС", emp.snils, darkPurple)
                    DetailInfoRow("ИНН", emp.inn, darkPurple)
                    DetailInfoRow("Серия паспорта", emp.passportSeries, darkPurple)
                    DetailInfoRow("Номер паспорта", emp.passportNumber, darkPurple)
                    DetailInfoRow("Кем выдан", emp.passportIssuedBy, darkPurple)
                    DetailInfoRow("Дата выдачи", emp.passportIssueDate.toUi(), darkPurple)
                }

                DetailSectionCard(
                    title = "Контакты",
                    icon = Icons.Default.Email,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    DetailInfoRow("Адрес", emp.address, darkPurple)
                    DetailInfoRow("Телефон", emp.phone, darkPurple)
                    DetailInfoRow("Email", emp.email, darkPurple)
                }

                DetailSectionCard(
                    title = "Работа и должность",
                    icon = Icons.Default.CheckCircle,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    DetailInfoRow("Должность", emp.positionName, darkPurple)
                    DetailInfoRow("Отдел", emp.department, darkPurple)
                    DetailInfoRow("Категория", emp.positionCategory.toRussian(), darkPurple)
                    DetailInfoRow("Группа", emp.positionGroup.toRussian(), darkPurple)
                    DetailInfoRow("Классный чин", emp.classRank, darkPurple)

                    Divider(
                        color = ultraLightPurple,
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    DetailInfoRow("Дата начала службы", emp.serviceStartDate.toUi(), darkPurple)
                    DetailInfoRow("Дата назначения", emp.appointmentDate.toUi(), darkPurple)
                    DetailInfoRow("Дата присвоения чина", emp.classRankDate.toUi(), darkPurple)

                    Divider(
                        color = ultraLightPurple,
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    Card(
                        shape = RoundedCornerShape(10.dp),
                        backgroundColor = when(emp.status) {
                            com.example.appforhr.data.enums.EmployeeStatus.ACTIVE -> primaryPurple.copy(alpha = 0.15f)
                            com.example.appforhr.data.enums.EmployeeStatus.ON_VACATION -> Color(0xFF059669).copy(alpha = 0.15f)
                            com.example.appforhr.data.enums.EmployeeStatus.BUSINESS_TRIP -> Color(0xFF2563EB).copy(alpha = 0.15f)
                            else -> Color.Gray.copy(alpha = 0.15f)
                        },
                        elevation = 0.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Статус:",
                                style = MaterialTheme.typography.body2.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = emp.status.toRussian(),
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = when(emp.status) {
                                        com.example.appforhr.data.enums.EmployeeStatus.ACTIVE -> primaryPurple
                                        com.example.appforhr.data.enums.EmployeeStatus.ON_VACATION -> Color(0xFF059669)
                                        com.example.appforhr.data.enums.EmployeeStatus.BUSINESS_TRIP -> Color(0xFF2563EB)
                                        else -> Color.Gray
                                    }
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    DetailInfoRow("График работы", emp.workSchedule, darkPurple)
                }

                DetailSectionCard(
                    title = "Контракт",
                    icon = Icons.Default.Info,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    DetailInfoRow("Тип контракта", emp.contractType.toRussian(), darkPurple)
                    DetailInfoRow("Дата начала", emp.contractStart.toUi(), darkPurple)
                    emp.contractEnd?.let {
                        DetailInfoRow("Дата окончания", it.toUi(), darkPurple)
                    }
                }

                DetailSectionCard(
                    title = "Образование",
                    icon = Icons.Default.Face,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    DetailInfoRow("Уровень", emp.educationLevel, darkPurple)
                    DetailInfoRow("ВУЗ", emp.university, darkPurple)
                    DetailInfoRow("Специальность", emp.specialty, darkPurple)
                    DetailInfoRow("Год окончания", emp.graduationYear.toString(), darkPurple)

                    Card(
                        shape = RoundedCornerShape(10.dp),
                        backgroundColor = if (emp.additionalEducation)
                            primaryPurple.copy(alpha = 0.15f)
                        else
                            Color.Gray.copy(alpha = 0.1f),
                        elevation = 0.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Доп. образование:",
                                style = MaterialTheme.typography.body2.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = if (emp.additionalEducation) "Есть" else "Нет",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (emp.additionalEducation) primaryPurple else Color.Gray
                                )
                            )
                        }
                    }

                    emp.lastTrainingDate?.let {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailInfoRow("Дата последнего обучения", it.toUi(), darkPurple)
                    }
                }

                DetailSectionCard(
                    title = "Допуск и аттестация",
                    icon = Icons.Default.Lock,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        backgroundColor = if (emp.hasSecurityAccess)
                            primaryPurple.copy(alpha = 0.15f)
                        else
                            Color.Gray.copy(alpha = 0.1f),
                        elevation = 0.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Есть допуск:",
                                style = MaterialTheme.typography.body2.copy(
                                    color = darkPurple.copy(alpha = 0.7f)
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = if (emp.hasSecurityAccess) "Да" else "Нет",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (emp.hasSecurityAccess) primaryPurple else Color.Gray
                                )
                            )
                        }
                    }

                    if (emp.hasSecurityAccess) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailInfoRow("Уровень допуска", emp.accessLevel ?: "-", darkPurple)
                    }

                    emp.attestationResult?.let {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailInfoRow("Результат аттестации", it, darkPurple)
                    }

                    emp.lastAttestationDate?.let {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailInfoRow("Дата аттестации", it.toUi(), darkPurple)
                    }
                }

                /* ОБУЧЕНИЕ */

                DetailSectionCard(
                    title = "Заявки на обучение",
                    icon = Icons.Default.Send,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    if (trainings.isEmpty()) {
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            backgroundColor = ultraLightPurple.copy(alpha = 0.3f),
                            elevation = 0.dp
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Нет данных об обучении",
                                    style = MaterialTheme.typography.body2.copy(
                                        color = darkPurple.copy(alpha = 0.6f),
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }
                    } else {
                        trainings.forEachIndexed { index, training ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                backgroundColor = ultraLightPurple.copy(alpha = 0.2f),
                                elevation = 0.dp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = if (index < trainings.size - 1) 12.dp else 0.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(bottom = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Card(
                                            shape = CircleShape,
                                            backgroundColor = primaryPurple,
                                            elevation = 0.dp,
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.fillMaxSize()
                                            ) {
                                                Text(
                                                    text = "${index + 1}",
                                                    style = MaterialTheme.typography.body1.copy(
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = "Обучение #${index + 1}",
                                            style = MaterialTheme.typography.subtitle1.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = darkPurple
                                            )
                                        )
                                    }

                                    DetailInfoRow("Дата начала", training.startDate.toString(), darkPurple)
                                    DetailInfoRow("Дата окончания", training.endDate.toString(), darkPurple)
                                    DetailInfoRow("Место", training.place, darkPurple)
                                    DetailInfoRow("Город", training.city, darkPurple)
                                    DetailInfoRow("Специальность", training.specialty, darkPurple, isLast = true)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        /* ДИАЛОГИ */

        if (showFireDialog) {
            AlertDialog(
                onDismissRequest = { showFireDialog = false },
                shape = RoundedCornerShape(20.dp),
                backgroundColor = Color.White,
                title = {
                    Column {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = null,
                            tint = Color(0xFFDC2626),
                            modifier = Modifier
                                .size(48.dp)
                                .padding(bottom = 8.dp)
                        )
                        Text(
                            "Увольнение сотрудника",
                            style = MaterialTheme.typography.h6.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }
                },
                text = {
                    Text(
                        "Вы уверены, что хотите уволить ${emp.firstName} ${emp.lastName}?",
                        style = MaterialTheme.typography.body1.copy(
                            color = darkPurple.copy(alpha = 0.8f)
                        )
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.fireEmployee(emp)
                            showFireDialog = false
                            onBack()
                        },
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFFDC2626),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Уволить", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showFireDialog = false },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = darkPurple
                        )
                    ) {
                        Text("Отмена", fontWeight = FontWeight.Medium)
                    }
                }
            )
        }

        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                shape = RoundedCornerShape(20.dp),
                backgroundColor = Color.White,
                title = {
                    Column {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = null,
                            tint = Color(0xFFDC2626),
                            modifier = Modifier
                                .size(48.dp)
                                .padding(bottom = 8.dp)
                        )
                        Text(
                            "Удаление сотрудника",
                            style = MaterialTheme.typography.h6.copy(
                                fontWeight = FontWeight.Bold,
                                color = darkPurple
                            )
                        )
                    }
                },
                text = {
                    Text(
                        "Вы уверены, что хотите удалить ${emp.firstName} ${emp.lastName}? Это действие нельзя отменить.",
                        style = MaterialTheme.typography.body1.copy(
                            color = darkPurple.copy(alpha = 0.8f)
                        )
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.deleteEmployeeById(emp.id)
                            showDeleteDialog = false
                            onBack()
                        },
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFFDC2626),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Удалить", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showDeleteDialog = false },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = darkPurple
                        )
                    ) {
                        Text("Отмена", fontWeight = FontWeight.Medium)
                    }
                }
            )
        }
    }
}

@Composable
fun ActionButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = backgroundColor,
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(14.dp),
        elevation = ButtonDefaults.elevation(
            defaultElevation = 4.dp,
            pressedElevation = 6.dp
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.caption.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
fun DetailSectionCard(
    title: String,
    icon: ImageVector,
    primaryPurple: Color,
    darkPurple: Color,
    ultraLightPurple: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        elevation = 3.dp,
        shape = RoundedCornerShape(20.dp),
        backgroundColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Заголовок секции
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = ultraLightPurple,
                    elevation = 0.dp
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = primaryPurple,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.h6.copy(
                        fontWeight = FontWeight.Bold,
                        color = darkPurple
                    )
                )
            }

            content()
        }
    }
}

@Composable
fun DetailInfoRow(
    label: String,
    value: String,
    darkPurple: Color,
    isLast: Boolean = false
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = if (isLast) 0.dp else 12.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.caption.copy(
                color = darkPurple.copy(alpha = 0.6f),
                fontWeight = FontWeight.Medium
            )
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = if (value.isBlank()) "-" else value,
            style = MaterialTheme.typography.body1.copy(
                color = darkPurple,
                fontWeight = FontWeight.Normal
            )
        )
    }
}
