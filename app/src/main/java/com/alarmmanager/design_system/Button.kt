package com.alarmmanager.design_system

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CustomButtom( onClick: () -> Unit ){
    Button(onClick = { onClick() }) {
        Text("Criar nova notificação")
    }
}