package com.example.appforhr.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Send
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.ui.platform.LocalContext
import android.app.Application
import kotlinx.coroutines.launch
import com.example.appforhr.data.viewmodel.AuthViewModel
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import android.util.Patterns

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onBackToLogin: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: AuthViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val scope = rememberCoroutineScope()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeatPassword by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var passwordVisible by remember { mutableStateOf(false) }
    var repeatPasswordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    // Цветовая палитра - точно такая же как в авторизации
    val primaryPurple = Color(0xFF7C3AED)
    val darkPurple = Color(0xFF5B21B6)
    val lightPurple = Color(0xFFA78BFA)
    val ultraLightPurple = Color(0xFFEDE9FE)
    val accentPurple = Color(0xFF8B5CF6)

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF5F3FF),
            Color(0xFFFFFFFF),
            Color(0xFFF5F3FF)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {
        // Декоративный фон с геометрическими фигурами - точно такой же
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            val width = size.width
            val height = size.height

            // Легкая прозрачность для фигур
            val figureAlpha = 0.08f

            // Круги
            drawCircle(
                color = primaryPurple.copy(alpha = figureAlpha),
                radius = 150f,
                center = Offset(width * 0.1f, height * 0.15f)
            )

            drawCircle(
                color = accentPurple.copy(alpha = figureAlpha),
                radius = 100f,
                center = Offset(width * 0.85f, height * 0.25f)
            )

            drawCircle(
                color = lightPurple.copy(alpha = figureAlpha),
                radius = 80f,
                center = Offset(width * 0.9f, height * 0.75f)
            )

            // Полукруги (дуги)
            drawCircle(
                color = Color.Transparent,
                radius = 200f,
                center = Offset(width * 0.15f, height * 0.8f),
                style = Stroke(width = 3f)
            )

            drawCircle(
                color = primaryPurple.copy(alpha = figureAlpha * 1.5f),
                radius = 200f,
                center = Offset(width * 0.15f, height * 0.8f),
                style = Stroke(width = 2f)
            )

            // Треугольники
            val trianglePath1 = Path().apply {
                moveTo(width * 0.75f, height * 0.1f)
                lineTo(width * 0.85f, height * 0.15f)
                lineTo(width * 0.7f, height * 0.18f)
                close()
            }
            drawPath(
                path = trianglePath1,
                color = accentPurple.copy(alpha = figureAlpha * 2f)
            )

            val trianglePath2 = Path().apply {
                moveTo(width * 0.05f, height * 0.5f)
                lineTo(width * 0.12f, height * 0.55f)
                lineTo(width * 0.03f, height * 0.58f)
                close()
            }
            drawPath(
                path = trianglePath2,
                color = lightPurple.copy(alpha = figureAlpha * 2f)
            )

            // Квадраты/прямоугольники повернутые
            rotate(degrees = 25f, pivot = Offset(width * 0.2f, height * 0.3f)) {
                drawRect(
                    color = primaryPurple.copy(alpha = figureAlpha),
                    topLeft = Offset(width * 0.18f, height * 0.28f),
                    size = androidx.compose.ui.geometry.Size(60f, 60f)
                )
            }

            rotate(degrees = -15f, pivot = Offset(width * 0.88f, height * 0.6f)) {
                drawRect(
                    color = accentPurple.copy(alpha = figureAlpha),
                    topLeft = Offset(width * 0.86f, height * 0.58f),
                    size = androidx.compose.ui.geometry.Size(45f, 45f)
                )
            }

            // Волнистые линии
            val wavePath1 = Path().apply {
                moveTo(0f, height * 0.4f)
                var x = 0f
                while (x < width) {
                    val y = height * 0.4f + sin(x * 0.01f) * 20f
                    lineTo(x, y)
                    x += 10f
                }
            }
            drawPath(
                path = wavePath1,
                color = lightPurple.copy(alpha = figureAlpha * 1.5f),
                style = Stroke(width = 2f)
            )

            val wavePath2 = Path().apply {
                moveTo(0f, height * 0.65f)
                var x = 0f
                while (x < width) {
                    val y = height * 0.65f + cos(x * 0.008f) * 25f
                    lineTo(x, y)
                    x += 10f
                }
            }
            drawPath(
                path = wavePath2,
                color = primaryPurple.copy(alpha = figureAlpha * 1.2f),
                style = Stroke(width = 2f)
            )

            // Диагональные линии
            drawLine(
                color = accentPurple.copy(alpha = figureAlpha * 1.3f),
                start = Offset(width * 0.6f, height * 0.05f),
                end = Offset(width * 0.95f, height * 0.2f),
                strokeWidth = 2f
            )

            drawLine(
                color = primaryPurple.copy(alpha = figureAlpha * 1.3f),
                start = Offset(width * 0.05f, height * 0.85f),
                end = Offset(width * 0.3f, height * 0.95f),
                strokeWidth = 2f
            )

            // Пунктирные круги
            drawCircle(
                color = lightPurple.copy(alpha = figureAlpha * 2f),
                radius = 60f,
                center = Offset(width * 0.3f, height * 0.12f),
                style = Stroke(
                    width = 2f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )
            )

            drawCircle(
                color = accentPurple.copy(alpha = figureAlpha * 2f),
                radius = 70f,
                center = Offset(width * 0.15f, height * 0.9f),
                style = Stroke(
                    width = 2f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f)
                )
            )

            // Маленькие точки разбросаны по фону
            val dots = listOf(
                Offset(width * 0.25f, height * 0.22f),
                Offset(width * 0.65f, height * 0.35f),
                Offset(width * 0.82f, height * 0.45f),
                Offset(width * 0.12f, height * 0.62f),
                Offset(width * 0.45f, height * 0.78f),
                Offset(width * 0.72f, height * 0.88f),
                Offset(width * 0.93f, height * 0.92f),
                Offset(width * 0.38f, height * 0.08f),
            )

            dots.forEach { offset ->
                drawCircle(
                    color = primaryPurple.copy(alpha = figureAlpha * 3f),
                    radius = 4f,
                    center = offset
                )
            }

            // Полигон (шестиугольник)
            val hexagonPath = Path().apply {
                val centerX = width * 0.55f
                val centerY = height * 0.2f
                val radius = 35f
                for (i in 0..5) {
                    val angle = (PI / 3.0 * i).toFloat()
                    val x = centerX + radius * cos(angle)
                    val y = centerY + radius * sin(angle)
                    if (i == 0) {
                        moveTo(x, y)
                    } else {
                        lineTo(x, y)
                    }
                }
                close()
            }
            drawPath(
                path = hexagonPath,
                color = lightPurple.copy(alpha = figureAlpha * 1.5f)
            )
        }


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Иконка приложения
            Card(
                shape = RoundedCornerShape(20.dp),
                backgroundColor = primaryPurple,
                elevation = 8.dp,
                modifier = Modifier
                    .size(80.dp)
                    .padding(bottom = 18.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    accentPurple,
                                    primaryPurple,
                                    darkPurple
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }

            // Заголовок приложения
            Text(
                text = "Учет трудовых",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = darkPurple,
                modifier = Modifier.padding(bottom = 2.dp)
            )

            Text(
                text = "ресурсов",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = primaryPurple,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "HR Management System",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = darkPurple.copy(alpha = 0.6f),
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // Карточка с формой регистрации
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                elevation = 3.dp,
                shape = RoundedCornerShape(16.dp),
                backgroundColor = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                ) {
                    Text(
                        text = "Регистрация",
                        style = MaterialTheme.typography.h5.copy(
                            fontWeight = FontWeight.Bold,
                            color = darkPurple
                        ),
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Поле Email
                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            error = null
                        },
                        label = { Text("Email") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = primaryPurple
                            )
                        },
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
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        isError = error != null
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Поле пароля
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            error = null
                        },
                        label = { Text("Пароль") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = primaryPurple
                            )
                        },
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible)
                                        Icons.Default.Check
                                    else
                                        Icons.Default.Clear,
                                    contentDescription = if (passwordVisible)
                                        "Скрыть пароль"
                                    else
                                        "Показать пароль",
                                    tint = darkPurple.copy(alpha = 0.6f)
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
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
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        isError = error != null
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Поле повторения пароля
                    OutlinedTextField(
                        value = repeatPassword,
                        onValueChange = {
                            repeatPassword = it
                            error = null
                        },
                        label = { Text("Повторите пароль") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = primaryPurple
                            )
                        },
                        trailingIcon = {
                            IconButton(onClick = { repeatPasswordVisible = !repeatPasswordVisible }) {
                                Icon(
                                    imageVector = if (repeatPasswordVisible)
                                        Icons.Default.Check
                                    else
                                        Icons.Default.Clear,
                                    contentDescription = if (repeatPasswordVisible)
                                        "Скрыть пароль"
                                    else
                                        "Показать пароль",
                                    tint = darkPurple.copy(alpha = 0.6f)
                                )
                            }
                        },
                        visualTransformation = if (repeatPasswordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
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
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        isError = error != null
                    )

                    // Сообщение об ошибке
                    if (error != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            backgroundColor = Color(0xFFDC2626).copy(alpha = 0.1f),
                            elevation = 0.dp
                        ) {
                            Text(
                                text = error ?: "",
                                color = Color(0xFFDC2626),
                                style = MaterialTheme.typography.body2.copy(
                                    fontWeight = FontWeight.Medium
                                ),
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    // Кнопка регистрации
                    Button(
                        onClick = {
                            if (email.isBlank() || password.isBlank() || repeatPassword.isBlank()) {
                                error = "Заполните все поля"
                                return@Button
                            }
                            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                                error = "Некорректный email"
                                return@Button
                            }
                            if (password.length < 6) {
                                error = "Пароль должен быть не менее 6 символов"
                                return@Button
                            }
                            if (password != repeatPassword) {
                                error = "Пароли не совпадают"
                                return@Button
                            }

                            isLoading = true
                            scope.launch {
                                val result = viewModel.register(email, password)
                                isLoading = false
                                if (result == null) {
                                    onRegisterSuccess()
                                } else {
                                    error = result
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = primaryPurple,
                            contentColor = Color.White,
                            disabledBackgroundColor = lightPurple.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(14.dp),
                        elevation = ButtonDefaults.elevation(
                            defaultElevation = 4.dp,
                            pressedElevation = 8.dp,
                            disabledElevation = 0.dp
                        ),
                        enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = Color.White,
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(
                                "Зарегистрироваться",
                                style = MaterialTheme.typography.button.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            )
                        }
                    }


                    Spacer(modifier = Modifier.height(16.dp))

                    // Кнопка назад к входу
                    OutlinedButton(
                        onClick = { onBackToLogin() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            backgroundColor = Color.Transparent,
                            contentColor = primaryPurple
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            2.dp,
                            primaryPurple
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            "Назад к входу",
                            style = MaterialTheme.typography.button.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Футер
            Text(
                text = "© 2026 Guryanova Sophia PI22-2",
                style = MaterialTheme.typography.caption.copy(
                    color = darkPurple.copy(alpha = 0.5f),
                    fontWeight = FontWeight.Medium
                ),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

