package com.alarmmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alarmmanager.design_system.CustomButtom
import com.alarmmanager.ui.theme.AlarmManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val notifications = listOf(
            NotificationsItem("a", 1),
            NotificationsItem("b", 2),
            NotificationsItem("c", 3)
        )
        setContent {
            AlarmManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Screen(
                        modifier = Modifier
                            .padding(innerPadding),
                        notifications = notifications
                    )
                }
            }
        }
    }
}

@Composable
fun Screen(
    notifications: List<NotificationsItem>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Gerenciador de notificações",
            modifier = modifier
        )
        LazyColumn() {
            items (5) {
                Card(
                    modifier = Modifier
                        .size(240.dp, 70.dp)
                        .padding(8.dp)
                ){
                    Box (
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text (
                            text = "Notificação",
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }
        CustomButtom { }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    val fakeList = listOf(
        NotificationsItem("erik", 123)
    )
    AlarmManagerTheme {
        Screen(notifications = fakeList)
    }
}