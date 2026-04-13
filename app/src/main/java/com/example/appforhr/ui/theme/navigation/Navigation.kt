package com.example.appforhr.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.appforhr.ui.theme.*
import com.example.appforhr.ui.LoginScreen
import com.example.appforhr.ui.RegisterScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("employees") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.popBackStack()
                },
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable("employees") {
            EmployeeListScreen(
                onAddClick = { navController.navigate("add_employee") },
                onEmployeeClick = { id ->
                    navController.navigate("detail/$id")
                },
                onVacationCalendar = {
                    navController.navigate("vacation_calendar")
                },
                onArchiveClick = {
                    navController.navigate("archive")
                }
            )
        }

        composable("add_employee") {
            EmployeeFormScreen(
                onSave = { navController.popBackStack() }
            )
        }

        composable("edit_employee/{employeeId}") { backStackEntry ->
            val id =
                backStackEntry.arguments?.getString("employeeId")?.toInt() ?: 0

            EmployeeFormScreen(
                employeeId = id,
                onSave = { navController.popBackStack() }
            )
        }

        composable("vacation_calendar") {
            VacationCalendarScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable("detail/{employeeId}") { backStackEntry ->

            val id =
                backStackEntry.arguments?.getString("employeeId")?.toInt() ?: 0

            EmployeeDetailScreen(
                employeeId = id,
                onBack = { navController.popBackStack() },
                onEdit = { empId ->
                    navController.navigate("edit_employee/$empId")
                },
                onWorkTime = { empId ->
                    navController.navigate("work_time/$empId")
                },
                onTraining = { empId -> navController.navigate("training/$empId") } //
            )
        }

        composable("archive") {

            FiredEmployeesScreen(
                onBack = { navController.popBackStack() }
            )

        }
        composable("training/{employeeId}") { backStackEntry ->

            val id = backStackEntry.arguments?.getString("employeeId")?.toInt() ?: 0

            TrainingFormScreen(
                employeeId = id,
                onTraining = {}, // ничего не делаем, лямбда нужна для сигнатуры
                onSave = { navController.popBackStack() }, // возвращаемся после сохранения
                onBack = { navController.popBackStack() }  // возвращаемся по кнопке Назад
            )
        }

        composable("work_time/{employeeId}") { backStackEntry ->

            val employeeId =
                backStackEntry.arguments?.getString("employeeId")?.toInt() ?: 0

            WorkTimeScreen(
                employeeId = employeeId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
