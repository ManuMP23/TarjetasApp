package com.example.tarjetasapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.example.tarjetasapp.data.Habit
import com.example.tarjetasapp.ui.components.HabitCard


@Composable
fun HabitScreen() {
    val habits = remember {
        listOf(
            Habit(1, "Caminar 15 min", "Sal a dar una vuelta corta después de comer."),
            Habit(2, "Leer 10 páginas", "Algo que no sea doomscrolling, por favor."),
            Habit(3, "Beber agua", "Sí, agua. No café. No Monster. Agua."),
            Habit(4, "Estirar", "Cuello, espalda y muñecas. Tu yo del futuro te lo agradece.")
        )
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "Animaciones: Habit Cards",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(habits, key = { it.id }) { habit ->
                HabitCard(habit = habit)
            }
        }
    }
}
