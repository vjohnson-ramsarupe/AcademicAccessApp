package org.example.academicaccessapp.screens



import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.example.academicaccessapp.model.StaffMember


@Composable
fun DirectoryScreen(
    paddingValues: PaddingValues,
    staffMembers: List<StaffMember>,
    onCallClick: (String) -> Unit,
    onEmailClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.padding(paddingValues),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(staffMembers) { member ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    AsyncImage(
                        model = member.photoUrl,
                        contentDescription = member.name,
                        modifier = Modifier.size(100.dp)
                    )

                    Text(member.name, style = MaterialTheme.typography.titleMedium)
                    Text(member.title, style = MaterialTheme.typography.bodyMedium)
                    Text("Phone: ${member.phone}")
                    Text("Email: ${member.email}")

                    Row(
                        modifier = Modifier.padding(top = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(onClick = { onCallClick(member.phone) }) {
                            Icon(Icons.Default.Phone, contentDescription = "Call")
                            Text(" Call")
                        }

                        Button(onClick = { onEmailClick(member.email) }) {
                            Icon(Icons.Default.Email, contentDescription = "Email")
                            Text(" Email")
                        }
                    }
                }
            }
        }
    }
}