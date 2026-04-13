package com.example.appforhr.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appforhr.data.entity.EmployeeEntity

@Composable
fun EmployeeDropdown(
    employees: List<EmployeeEntity>,
    onSelected: (EmployeeEntity) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Выберите сотрудника") }

    Column {

        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(selectedText)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {

            employees.forEach { employee ->

                val name =
                    "${employee.lastName} ${employee.firstName.first()}."

                DropdownMenuItem(
                    onClick = {

                        selectedText = name
                        expanded = false
                        onSelected(employee)

                    }
                ) {
                    Text(name)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}