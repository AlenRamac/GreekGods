
package hr.ferit.greekgods.ui

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.grckamitologija.ui.HomeScreen

@Composable
fun AppNavigation() {

    var currentScreen by rememberSaveable {
        mutableStateOf("home")
    }

    when (currentScreen) {

        "home" -> HomeScreen(
            onGodsClick = { currentScreen = "gods" },
            onFavoritesClick = { currentScreen = "favorites" },
            onQuizClick = { currentScreen = "quiz" }
        )

        "gods" -> PlaceholderScreen(
            title = "Grčki bogovi",
            onBack = { currentScreen = "home" }
        )

        "favorites" -> PlaceholderScreen(
            title = "Moji favoriti",
            onBack = { currentScreen = "home" }
        )

        "quiz" -> PlaceholderScreen(
            title = "Kviz znanja",
            onBack = { currentScreen = "home" }
        )
    }
}

@Composable
fun PlaceholderScreen(
    title: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        TextButton(
            onClick = onBack
        ) {
            Text(
                text = "← Natrag",
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
