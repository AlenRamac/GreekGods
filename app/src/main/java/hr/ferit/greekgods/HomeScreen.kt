
package com.example.grckamitologija.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onGodsClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onQuizClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Naslov
        Text(
            text = "Grčka mitologija",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Svijet grčkih bogova",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Dobrodošli na Olimp!",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Uvod
        Text(
            text = "Grčka mitologija skup je drevnih priča i legendi " +
                    "kojima su stari Grci objašnjavali nastanak svijeta, " +
                    "prirodne pojave i ljudsku sudbinu. U njezinu središtu " +
                    "nalaze se bogovi, junaci i mitska bića.",

            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Otkrijte svijet grčke mitologije, upoznajte " +
                    "moćne bogove, njihove priče, sposobnosti i simbole.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Glavne funkcionalnosti
        Text(
            text = "Istražite",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        FeatureCard(
            title = "Grčki bogovi",
            description = "Upoznajte najpoznatije grčke bogove i saznajte više o njima.",
            onClick = onGodsClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            title = "Favoriti",
            description = "Pregledajte popis svojih omiljenih bogova.",
            onClick = onFavoritesClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            title = "Kviz znanja",
            description = "Provjerite svoje znanje o grčkoj mitologiji.",
            onClick = onQuizClick
        )
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}