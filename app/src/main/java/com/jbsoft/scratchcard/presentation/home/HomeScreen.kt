package com.jbsoft.scratchcard.presentation.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jbsoft.scratchcard.domain.model.ScratchCardState
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    onNavigateToScratch: () -> Unit,
    onNavigateToActivation: (String) -> Unit
) {
    val viewModel: HomeViewModel = koinViewModel()
    val scratchCard by viewModel.scratchCard.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Scratch Card Status",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            ScratchCardStatus(
                state = scratchCard.state,
                code = scratchCard.code
            )

            Spacer(modifier = Modifier.height(48.dp))

            ScratchCardActions(
                state = scratchCard.state,
                code = scratchCard.code,
                onNavigateToScratch = onNavigateToScratch,
                onNavigateToActivation = onNavigateToActivation
            )
        }
    }
}

@Composable
private fun ScratchCardStatus(
    state: ScratchCardState,
    code: String?
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Current State: $state",
                style = MaterialTheme.typography.bodyLarge
            )
            if (code != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Code: $code",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun ScratchCardActions(
    state: ScratchCardState,
    code: String?,
    onNavigateToScratch: () -> Unit,
    onNavigateToActivation: (String) -> Unit
) {
    Button(
        onClick = onNavigateToScratch,
        modifier = Modifier.fillMaxWidth(),
        enabled = state == ScratchCardState.UNSCRATCHED
    ) {
        Text("Go to Scratch Screen")
    }

    Spacer(modifier = Modifier.height(16.dp))

    Button(
        onClick = { code?.let { onNavigateToActivation(it) } },
        modifier = Modifier.fillMaxWidth(),
        enabled = state == ScratchCardState.SCRATCHED
    ) {
        Text("Go to Activation Screen")
    }

    if (state == ScratchCardState.ACTIVATED) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Card is already activated!",
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Medium
        )
    }
}
