package org.example.academicaccessapp.screens



import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SocialScreen(
    paddingValues: PaddingValues,
    onFacebookClick: () -> Unit,
    onTwitterClick: () -> Unit,
    onInstagramClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("PU Social Media", style = MaterialTheme.typography.headlineSmall)

        Button(onClick = onFacebookClick) { Text("Facebook") }
        Button(onClick = onTwitterClick) { Text("Twitter / X") }
        Button(onClick = onInstagramClick) { Text("Instagram") }
    }
}