package com.example.appforhr.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.ui.platform.LocalContext
import android.app.Application
import android.util.Patterns
import com.example.appforhr.data.entity.EmployeeEntity
import com.example.appforhr.data.viewmodel.EmployeeViewModel
import com.example.appforhr.data.enums.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun EmployeeFormScreen(
    employeeId: Int? = null,
    onSave: () -> Unit
) {

    val context = LocalContext.current
    val viewModel: EmployeeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    // Цветовая палитра (та же, что и в списке)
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

    /* ---------------- STATE ---------------- */

    var lastName by remember { mutableStateOf("") }
    var firstName by remember { mutableStateOf("") }
    var middleName by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf(Gender.MALE) }
    var birthDate by remember { mutableStateOf("") }
    var snils by remember { mutableStateOf("") }
    var inn by remember { mutableStateOf("") }
    var passportSeries by remember { mutableStateOf("") }
    var passportNumber by remember { mutableStateOf("") }
    var passportIssuedBy by remember { mutableStateOf("") }
    var passportIssueDate by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var positionCategory by remember { mutableStateOf(PositionCategory.MANAGER) }
    var positionGroup by remember { mutableStateOf(PositionGroup.MAIN) }
    var positionName by remember { mutableStateOf("") }
    var department by remember { mutableStateOf("") }
    var classRank by remember { mutableStateOf("") }
    var serviceStartDate by remember { mutableStateOf("") }
    var appointmentDate by remember { mutableStateOf("") }
    var classRankDate by remember { mutableStateOf("") }

    var contractType by remember { mutableStateOf(ContractType.PERMANENT) }
    var contractStart by remember { mutableStateOf("") }
    var contractEnd by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(EmployeeStatus.ACTIVE) }
    var workSchedule by remember { mutableStateOf("") }

    var educationLevel by remember { mutableStateOf("") }
    var university by remember { mutableStateOf("") }
    var specialty by remember { mutableStateOf("") }
    var graduationYear by remember { mutableStateOf("") }

    var additionalEducation by remember { mutableStateOf(false) }
    var hasSecurityAccess by remember { mutableStateOf(false) }
    var accessLevel by remember { mutableStateOf("") }
    var attestationResult by remember { mutableStateOf("") }
    var lastTrainingDate by remember { mutableStateOf("") }
    var lastAttestationDate by remember { mutableStateOf("") }
    /* ---------------- ERRORS ---------------- */

    var lastNameError by remember { mutableStateOf<String?>(null) }
    var firstNameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var snilsError by remember { mutableStateOf<String?>(null) }
    var innError by remember { mutableStateOf<String?>(null) }
    var graduationYearError by remember { mutableStateOf<String?>(null) }
    var passportSeriesError by remember { mutableStateOf<String?>(null) }
    var passportNumberError by remember { mutableStateOf<String?>(null) }
    var birthDateError by remember { mutableStateOf<String?>(null) }
    var passportIssueDateError by remember { mutableStateOf<String?>(null) }
    var serviceStartDateError by remember { mutableStateOf<String?>(null) }
    var appointmentDateError by remember { mutableStateOf<String?>(null) }
    var classRankDateError by remember { mutableStateOf<String?>(null) }
    var contractStartError by remember { mutableStateOf<String?>(null) }
    var contractEndError by remember { mutableStateOf<String?>(null) }
    var lastTrainingDateError by remember { mutableStateOf<String?>(null) }
    var lastAttestationDateError by remember { mutableStateOf<String?>(null) }

    /* ---------------- LOAD EXISTING DATA ---------------- */

    var isLoaded by remember { mutableStateOf(false) }

    LaunchedEffect(employeeId) {

        if (employeeId != null && !isLoaded) {

            val employee = viewModel.getEmployeeById(employeeId)

            employee?.let {

                lastName = it.lastName
                firstName = it.firstName
                middleName = it.middleName
                gender = it.gender

                snils = it.snils
                inn = it.inn
                passportSeries = it.passportSeries
                passportNumber = it.passportNumber
                passportIssuedBy = it.passportIssuedBy

                address = it.address
                phone = it.phone
                email = it.email

                positionCategory = it.positionCategory
                positionGroup = it.positionGroup
                positionName = it.positionName
                department = it.department
                classRank = it.classRank

                contractType = it.contractType
                status = it.status
                workSchedule = it.workSchedule

                educationLevel = it.educationLevel
                university = it.university
                specialty = it.specialty
                graduationYear = it.graduationYear.toString()

                additionalEducation = it.additionalEducation
                hasSecurityAccess = it.hasSecurityAccess
                accessLevel = it.accessLevel ?: ""
                attestationResult = it.attestationResult ?: ""
                birthDate = it.birthDate.toUi()
                passportIssueDate = it.passportIssueDate.toUi()
                serviceStartDate = it.serviceStartDate.toUi()
                appointmentDate = it.appointmentDate.toUi()
                classRankDate = it.classRankDate.toUi()
                contractStart = it.contractStart.toUi()
                contractEnd = it.contractEnd?.toUi() ?: ""
                lastTrainingDate = it.lastTrainingDate?.toUi() ?: ""
                lastAttestationDate = it.lastAttestationDate?.toUi() ?: ""
            }

            isLoaded = true
        }
    }
    /* ---------------- VALIDATION ---------------- */

    fun validate(): Boolean {

        var valid = true

        if (lastName.isBlank()) {
            lastNameError = "Фамилия обязательна"
            valid = false
        } else lastNameError = null
        fun validateDate(
            value: String,
            onError: (String?) -> Unit
        ): Boolean {
            if (value.isBlank()) {
                onError(null)
                return true
            }

            if (value.toLocalDateOrNull() == null) {
                onError("Некорректная дата")
                return false
            }

            onError(null)
            return true
        }
        if (birthDate.isNotBlank() && birthDate.toLocalDateOrNull() == null) {
            birthDateError = "Некорректная дата"
            valid = false
        } else birthDateError = null

        if (firstName.isBlank()) {
            firstNameError = "Имя обязательно"
            valid = false
        } else firstNameError = null

        if (email.isNotBlank() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError = "Некорректный email"
            valid = false
        } else emailError = null

        if (snils.isNotBlank() && snils.length != 11) {
            snilsError = "СНИЛС должен содержать 11 цифр"
            valid = false
        } else snilsError = null

        if (inn.isNotBlank() && inn.length !in 10..12) {
            innError = "ИНН должен быть 10-12 цифр"
            valid = false
        } else innError = null
        if (passportSeries.isNotBlank() && passportSeries.length != 4) {
            passportSeriesError = "Серия должна содержать 4 цифры"
            valid = false
        } else passportSeriesError = null

        if (passportNumber.isNotBlank() && passportNumber.length != 6) {
            passportNumberError = "Номер должен содержать 6 цифр"
            valid = false
        } else passportNumberError = null
        if (!validateDate(birthDate, { birthDateError = it })) valid = false
        if (!validateDate(passportIssueDate, { passportIssueDateError = it })) valid = false
        if (!validateDate(serviceStartDate, { serviceStartDateError = it })) valid = false
        if (!validateDate(appointmentDate, { appointmentDateError = it })) valid = false
        if (!validateDate(classRankDate, { classRankDateError = it })) valid = false
        if (!validateDate(contractStart, { contractStartError = it })) valid = false
        if (!validateDate(contractEnd, { contractEndError = it })) valid = false
        if (!validateDate(lastTrainingDate, { lastTrainingDateError = it })) valid = false
        if (!validateDate(lastAttestationDate, { lastAttestationDateError = it })) valid = false
        if (graduationYear.isNotBlank() && graduationYear.toIntOrNull() == null) {
            graduationYearError = "Год должен быть числом"
            valid = false
        } else graduationYearError = null

        return valid
    }

    /* ---------------- UI ---------------- */

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {

        // Заголовок с фоном
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = 4.dp,
            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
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
                    .padding(24.dp)
            ) {
                Text(
                    text = if (employeeId == null) "Создание сотрудника"
                    else "Редактирование сотрудника",
                    style = MaterialTheme.typography.h5.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item { Spacer(modifier = Modifier.height(8.dp)) }

            /* ФИО */
            item {
                SectionCard(
                    title = "Личные данные",
                    icon = Icons.Default.Person,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    StyledTextField(
                        value = lastName,
                        onValueChange = { lastName = it },
                        label = "Фамилия *",
                        isError = lastNameError != null,
                        errorText = lastNameError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = firstName,
                        onValueChange = { firstName = it },
                        label = "Имя *",
                        isError = firstNameError != null,
                        errorText = firstNameError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = middleName,
                        onValueChange = { middleName = it },
                        label = "Отчество",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    EnumDropdown("Пол", gender, Gender.values().toList(), primaryPurple, darkPurple, lightPurple, ultraLightPurple) { gender = it }

                    StyledTextField(
                        value = birthDate,
                        onValueChange = { birthDate = formatDateInput(it) },
                        label = "Дата рождения (дд.мм.гггг)",
                        isError = birthDateError != null,
                        errorText = birthDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )
                }
            }

            /* Документы */
            item {
                SectionCard(
                    title = "Документы",
                    icon = Icons.Default.Home,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    StyledTextField(
                        value = snils,
                        onValueChange = { snils = it },
                        label = "СНИЛС",
                        isError = snilsError != null,
                        errorText = snilsError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = inn,
                        onValueChange = { inn = it },
                        label = "ИНН",
                        isError = innError != null,
                        errorText = innError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = passportSeries,
                        onValueChange = { passportSeries = it.filter { ch -> ch.isDigit() } },
                        label = "Серия паспорта",
                        isError = passportSeriesError != null,
                        errorText = passportSeriesError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = passportNumber,
                        onValueChange = { passportNumber = it.filter { ch -> ch.isDigit() } },
                        label = "Номер паспорта",
                        isError = passportNumberError != null,
                        errorText = passportNumberError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = passportIssuedBy,
                        onValueChange = { passportIssuedBy = it },
                        label = "Кем выдан",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = passportIssueDate,
                        onValueChange = { passportIssueDate = formatDateInput(it) },
                        label = "Дата выдачи паспорта",
                        isError = passportIssueDateError != null,
                        errorText = passportIssueDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )
                }
            }

            /* Контакты */
            item {
                SectionCard(
                    title = "Контактная информация",
                    icon = Icons.Default.Email,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    StyledTextField(
                        value = address,
                        onValueChange = { address = it },
                        label = "Адрес",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = "Телефон",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = "Email",
                        isError = emailError != null,
                        errorText = emailError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )
                }
            }

            /* Должность */
            item {
                SectionCard(
                    title = "Должность и служба",
                    icon = Icons.Default.CheckCircle,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    EnumDropdown("Категория должности", positionCategory, PositionCategory.values().toList(), primaryPurple, darkPurple, lightPurple, ultraLightPurple) { positionCategory = it }
                    EnumDropdown("Группа должности", positionGroup, PositionGroup.values().toList(), primaryPurple, darkPurple, lightPurple, ultraLightPurple) { positionGroup = it }

                    StyledTextField(
                        value = positionName,
                        onValueChange = { positionName = it },
                        label = "Должность",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = department,
                        onValueChange = { department = it },
                        label = "Отдел",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = serviceStartDate,
                        onValueChange = { serviceStartDate = formatDateInput(it) },
                        label = "Дата начала службы",
                        isError = serviceStartDateError != null,
                        errorText = serviceStartDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = appointmentDate,
                        onValueChange = { appointmentDate = formatDateInput(it) },
                        label = "Дата назначения",
                        isError = appointmentDateError != null,
                        errorText = appointmentDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = classRank,
                        onValueChange = { classRank = it },
                        label = "Классный чин",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = classRankDate,
                        onValueChange = { classRankDate = formatDateInput(it) },
                        label = "Дата присвоения чина",
                        isError = classRankDateError != null,
                        errorText = classRankDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    /* Контракт */
                    Spacer(modifier = Modifier.height(8.dp))
                    Divider(
                        color = ultraLightPurple,
                        thickness = 2.dp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    EnumDropdown("Тип контракта", contractType, ContractType.values().toList(), primaryPurple, darkPurple, lightPurple, ultraLightPurple) { contractType = it }

                    StyledTextField(
                        value = contractStart,
                        onValueChange = { contractStart = formatDateInput(it) },
                        label = "Дата начала контракта",
                        isError = contractStartError != null,
                        errorText = contractStartError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = contractEnd,
                        onValueChange = { contractEnd = formatDateInput(it) },
                        label = "Дата окончания контракта",
                        isError = contractEndError != null,
                        errorText = contractEndError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    EnumDropdown("Статус", status, EmployeeStatus.values().toList(), primaryPurple, darkPurple, lightPurple, ultraLightPurple) { status = it }

                    StyledTextField(
                        value = workSchedule,
                        onValueChange = { workSchedule = it },
                        label = "График работы",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )
                }
            }

            /* Образование */
            item {
                SectionCard(
                    title = "Образование",
                    icon = Icons.Default.Face,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    StyledTextField(
                        value = educationLevel,
                        onValueChange = { educationLevel = it },
                        label = "Уровень образования",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = university,
                        onValueChange = { university = it },
                        label = "Учебное заведение",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = specialty,
                        onValueChange = { specialty = it },
                        label = "Специальность",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = graduationYear,
                        onValueChange = { graduationYear = it },
                        label = "Год окончания",
                        isError = graduationYearError != null,
                        errorText = graduationYearError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = ultraLightPurple.copy(alpha = 0.3f),
                        elevation = 0.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Доп. образование",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Medium,
                                    color = darkPurple
                                )
                            )
                            Switch(
                                checked = additionalEducation,
                                onCheckedChange = { additionalEducation = it },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = primaryPurple,
                                    uncheckedThumbColor = Color.White,
                                    uncheckedTrackColor = Color.Gray.copy(alpha = 0.3f)
                                )
                            )
                        }
                    }

                    StyledTextField(
                        value = lastTrainingDate,
                        onValueChange = { lastTrainingDate = formatDateInput(it) },
                        label = "Дата последнего обучения",
                        isError = lastTrainingDateError != null,
                        errorText = lastTrainingDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )
                }
            }

            /* Допуск и аттестация */
            item {
                SectionCard(
                    title = "Допуск и аттестация",
                    icon = Icons.Default.Lock,
                    primaryPurple = primaryPurple,
                    darkPurple = darkPurple,
                    ultraLightPurple = ultraLightPurple
                ) {
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = ultraLightPurple.copy(alpha = 0.3f),
                        elevation = 0.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Есть допуск",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Medium,
                                    color = darkPurple
                                )
                            )
                            Switch(
                                checked = hasSecurityAccess,
                                onCheckedChange = { hasSecurityAccess = it },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = primaryPurple,
                                    uncheckedThumbColor = Color.White,
                                    uncheckedTrackColor = Color.Gray.copy(alpha = 0.3f)
                                )
                            )
                        }
                    }

                    StyledTextField(
                        value = accessLevel,
                        onValueChange = { accessLevel = it },
                        label = "Уровень допуска",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = attestationResult,
                        onValueChange = { attestationResult = it },
                        label = "Результат аттестации",
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )

                    StyledTextField(
                        value = lastAttestationDate,
                        onValueChange = { lastAttestationDate = formatDateInput(it) },
                        label = "Дата аттестации",
                        isError = lastAttestationDateError != null,
                        errorText = lastAttestationDateError,
                        primaryPurple = primaryPurple,
                        lightPurple = lightPurple,
                        darkPurple = darkPurple
                    )
                }
            }

            /* СОХРАНЕНИЕ */
            item {
                Button(
                    onClick = {
                        if (!validate()) return@Button

                        val employee = EmployeeEntity(
                            id = employeeId ?: 0,
                            lastName = lastName,
                            firstName = firstName,
                            middleName = middleName,
                            gender = gender,
                            birthDate = birthDate.toLocalDateOrNull() ?: return@Button,
                            passportIssueDate = passportIssueDate.toLocalDateOrNull() ?: LocalDate.now(),
                            serviceStartDate = serviceStartDate.toLocalDateOrNull() ?: LocalDate.now(),
                            appointmentDate = appointmentDate.toLocalDateOrNull() ?: LocalDate.now(),
                            classRankDate = classRankDate.toLocalDateOrNull() ?: LocalDate.now(),
                            contractStart = contractStart.toLocalDateOrNull() ?: LocalDate.now(),
                            contractEnd = contractEnd.toLocalDateOrNull(),
                            lastTrainingDate = lastTrainingDate.toLocalDateOrNull(),
                            lastAttestationDate = lastAttestationDate.toLocalDateOrNull(),
                            snils = snils,
                            inn = inn,
                            passportSeries = passportSeries,
                            passportNumber = passportNumber,
                            passportIssuedBy = passportIssuedBy,
                            address = address,
                            phone = phone,
                            email = email,
                            positionCategory = positionCategory,
                            positionGroup = positionGroup,
                            positionName = positionName,
                            department = department,
                            classRank = classRank,
                            contractType = contractType,
                            workSchedule = workSchedule,
                            status = status,
                            educationLevel = educationLevel,
                            university = university,
                            specialty = specialty,
                            graduationYear = graduationYear.toIntOrNull() ?: 0,
                            additionalEducation = additionalEducation,
                            hasSecurityAccess = hasSecurityAccess,
                            accessLevel = accessLevel.ifBlank { null },
                            attestationResult = attestationResult.ifBlank { null }
                        )

                        if (employeeId == null)
                            viewModel.insertEmployee(employee)
                        else
                            viewModel.updateEmployee(employee)

                        onSave()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = primaryPurple,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.elevation(
                        defaultElevation = 6.dp,
                        pressedElevation = 8.dp
                    )
                ) {
                    Text(
                        "Сохранить",
                        style = MaterialTheme.typography.button.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = MaterialTheme.typography.button.fontSize * 1.1f
                        )
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun SectionCard(
    title: String,
    icon: ImageVector,
    primaryPurple: Color,
    darkPurple: Color,
    ultraLightPurple: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isError: Boolean = false,
    errorText: String? = null,
    primaryPurple: Color,
    lightPurple: Color,
    darkPurple: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            isError = isError,
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = primaryPurple,
                unfocusedBorderColor = lightPurple.copy(alpha = 0.4f),
                cursorColor = primaryPurple,
                focusedLabelColor = primaryPurple,
                unfocusedLabelColor = darkPurple.copy(alpha = 0.6f),
                textColor = darkPurple,
                errorBorderColor = Color(0xFFDC2626),
                errorLabelColor = Color(0xFFDC2626)
            ),
            shape = RoundedCornerShape(12.dp)
        )
        if (isError && errorText != null) {
            Text(
                text = errorText,
                color = Color(0xFFDC2626),
                style = MaterialTheme.typography.caption,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun <T : Any> EnumDropdown(
    label: String,
    selected: T,
    options: List<T>,
    primaryPurple: Color,
    darkPurple: Color,
    lightPurple: Color,
    ultraLightPurple: Color,
    onSelected: (T) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            text = label,
            style = MaterialTheme.typography.body2.copy(
                color = darkPurple.copy(alpha = 0.7f),
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
        )

        Card(
            shape = RoundedCornerShape(12.dp),
            backgroundColor = ultraLightPurple.copy(alpha = 0.2f),
            elevation = 0.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    backgroundColor = Color.Transparent,
                    contentColor = darkPurple
                ),
                border = androidx.compose.foundation.BorderStroke(
                    1.5.dp,
                    lightPurple.copy(alpha = 0.4f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        selected.toRussian(),
                        style = MaterialTheme.typography.body1.copy(
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text("▼", fontSize = MaterialTheme.typography.caption.fontSize)
                }
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                ) {
                    Text(
                        option.toRussian(),
                        style = MaterialTheme.typography.body1.copy(
                            color = if (option == selected) primaryPurple else darkPurple,
                            fontWeight = if (option == selected) FontWeight.Bold else FontWeight.Normal
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

}
fun Any.toRussian(): String {
    return when (this) {

        // Пол
        Gender.MALE -> "Мужчина"
        Gender.FEMALE -> "Женщина"

        // Категория должности
        PositionCategory.MANAGER -> "Руководитель"
        PositionCategory.ASSISTANT -> "Помощник руководителя"
        PositionCategory.SPECIALIST -> "Специалист"
        PositionCategory.SUPPORT_SPECIALIST -> "Обеспечивающий специалист"

        // Группа должности
        PositionGroup.MAIN -> "Главный"
        PositionGroup.HIGHEST -> "Высший"
        PositionGroup.LEADING -> "Ведущий"
        PositionGroup.SENIOR -> "Старший"
        PositionGroup.JUNIOR -> "Младший"

        // Тип контракта
        ContractType.PERMANENT -> "Бессрочный"
        ContractType.TEMPORARY -> "Срочный"

        // Статус
        EmployeeStatus.ACTIVE -> "Работает"
        EmployeeStatus.ON_VACATION -> "В отпуске"
        EmployeeStatus.BUSINESS_TRIP -> "В командировке"
        EmployeeStatus.TEMPORARY_ABSENT -> "Врмеенно отсутствует"
        EmployeeStatus.FIRED -> "Уволен"
        else -> this.toString()
    }
}
val formatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

fun LocalDate.toUi(): String = this.format(formatter)

fun String.toLocalDateOrNull(): LocalDate? {
    return try {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        val date = LocalDate.parse(this, formatter)

        // дополнительная проверка (например, год адекватный)
        if (date.year !in 1900..2100) return null

        date
    } catch (e: Exception) {
        null
    }
}

fun formatDateInput(input: String): String {
    val digits = input.filter { it.isDigit() }.take(8)

    return buildString {
        for (i in digits.indices) {
            append(digits[i])
            if ((i == 1 || i == 3) && i != digits.lastIndex) append(".")
        }
    }
}
