package com.example.appforhr.ui.theme

import androidx.compose.runtime.*
import androidx.compose.material.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.ui.platform.LocalContext
import android.app.Application
import com.example.appforhr.data.viewmodel.EmployeeViewModel
import com.example.appforhr.data.entity.EmployeeEntity
@Composable
fun EditEmployeeScreen(
    employeeId: Int,
    onSave: () -> Unit
) {

    EmployeeFormScreen(
        employeeId = employeeId,
        onSave = onSave
    )
}