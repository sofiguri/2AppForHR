package com.example.appforhr.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import android.app.Application
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.platform.LocalContext
import com.example.appforhr.data.viewmodel.EmployeeViewModel

@Composable
fun EmployeesScreen(
    onAddClick: () -> Unit
) {

    val context = LocalContext.current
    val viewModel: EmployeeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(
            context.applicationContext as Application
        )
    )

    val employees by viewModel.employees.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Сотрудники ВСЕ", style = MaterialTheme.typography.h5)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(employees) { employee ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            text = "${employee.lastName} ${employee.firstName}",
                            style = MaterialTheme.typography.subtitle1
                        )

                        Text(text = employee.positionName)
                        Text(text = employee.department)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onAddClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Добавить сотрудника")
        }
    }
}
