package com.calebragaven.developertoolkit3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.calebragaven.developertoolkit3.viewmodel.UserViewModel

@Composable
fun FormScreen(
    personVm: UserViewModel,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {
    val state = personVm.uiState.collectAsState().value
    val canContinue = state.name.isNotBlank() && state.surname.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Fill to continue", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = state.name,
            onValueChange = personVm::setName,
            label = { Text("Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = state.surname,
            onValueChange = personVm::setSurname,
            label = { Text("Surname") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onContinue,
            enabled = canContinue
        ) {
            Text("Continue")
        }

        Spacer(Modifier.height(24.dp))

        OutlinedButton(onClick = onBack) {
            Text("Back")
        }
    }
}