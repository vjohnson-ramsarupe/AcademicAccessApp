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
fun AdmissionsScreen(
    paddingValues: PaddingValues,
    onApplyClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Admissions Requirements", style = MaterialTheme.typography.headlineSmall)
        Text("1. Completed application form")
        Text("2. Valid identification")
        Text("3. Certified academic transcript")
        Text("4. Birth certificate or passport")
        Text("5. Passport-sized photograph")
        Text("6. Application fee receipt")

        Button(onClick = onApplyClick, modifier = Modifier.padding(top = 16.dp)) {
            Text("Apply to PU")
        }
    }
}