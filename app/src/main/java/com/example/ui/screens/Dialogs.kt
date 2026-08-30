package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.AppLanguage
import com.example.model.FieldItem
import com.example.ui.components.FARMER_AVATAR_URL
import com.example.ui.theme.AgriError
import com.example.ui.theme.AgriErrorContainer
import com.example.ui.theme.AgriFrostContainer
import com.example.ui.theme.AgriOnError
import com.example.ui.theme.AgriOnErrorContainer
import com.example.ui.theme.AgriOutlineVariant
import com.example.ui.theme.AgriSurfaceContainer
import com.example.ui.theme.AgriSurfaceContainerHigh
import com.example.ui.theme.AgriSurfaceContainerLow
import com.example.ui.theme.AgriSurfaceContainerLowest
import com.example.ui.theme.EarthOnPrimary
import com.example.ui.theme.EarthOnPrimaryContainer
import com.example.ui.theme.EarthPrimary
import com.example.ui.theme.EarthPrimaryContainer
import com.example.ui.theme.SkySecondary

@Composable
fun AddPlantingDialog(
    onDismiss: () -> Unit,
    onConfirm: (name: String, crop: String, acres: Double, sowedDate: String) -> Unit
) {
    var fieldName by remember { mutableStateOf("") }
    var cropType by remember { mutableStateOf("") }
    var acres by remember { mutableStateOf("") }
    var sowedDate by remember { mutableStateOf("Oct 25, 2023") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = Icons.Default.Eco, contentDescription = null, tint = EarthPrimary)
                Text(
                    text = "Log New Planting",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = fieldName,
                    onValueChange = { fieldName = it },
                    label = { Text("Field Name (e.g. South Valley)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("input_field_name")
                )

                OutlinedTextField(
                    value = cropType,
                    onValueChange = { cropType = it },
                    label = { Text("Crop & Variety (e.g. Maize Pioneer 33Y)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("input_crop_type")
                )

                OutlinedTextField(
                    value = acres,
                    onValueChange = { acres = it },
                    label = { Text("Acres") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("input_acres")
                )

                OutlinedTextField(
                    value = sowedDate,
                    onValueChange = { sowedDate = it },
                    label = { Text("Sowing Date") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val acresVal = acres.toDoubleOrNull() ?: 20.0
                    val nameVal = if (fieldName.isNotBlank()) fieldName else "New Field Sector"
                    val cropVal = if (cropType.isNotBlank()) cropType else "Maize Pioneer"
                    onConfirm(nameVal, cropVal, acresVal, sowedDate)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = EarthPrimary,
                    contentColor = EarthOnPrimary
                ),
                modifier = Modifier.testTag("submit_add_field_btn")
            ) {
                Text("Save Planting", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun IrrigationProtocolDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = Icons.Default.WaterDrop, contentDescription = null, tint = AgriError)
                Text(
                    text = "Irrigation Protocol: North Sector",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(AgriErrorContainer)
                        .padding(12.dp)
                ) {
                    Text(
                        text = "Soil moisture is currently at 22% (Root zone threshold is 45%). Yield risk elevates significantly if unwatered within 24 hours.",
                        style = MaterialTheme.typography.bodySmall.copy(color = AgriOnErrorContainer)
                    )
                }

                Text(
                    text = "Recommended Actions:",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )

                Text("1. Initiate Center Pivot #2 irrigation delivering 1.25 inches of water.")
                Text("2. Wednesday rain (15mm) will supplement subsurface reserves.")
                Text("3. Apply post-watering urea nitrogen (40 lbs/ac) once ground firms on Thursday.")
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = EarthPrimary)
            ) {
                Text("Acknowledge & Schedule", fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
fun FrostProtocolDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = Icons.Default.AcUnit, contentDescription = null, tint = AgriError)
                Text(
                    text = "Frost Protection Protocol",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(AgriFrostContainer)
                        .padding(12.dp)
                ) {
                    Text(
                        text = "Sub-freezing temperatures (31°F) forecast between 3:00 AM and 6:30 AM tonight.",
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF93000A), fontWeight = FontWeight.Bold)
                    )
                }

                Text(
                    text = "Protective Steps:",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
                Text("• Run overhead micro-sprinklers in Sector B starting at 2:00 AM (latent heat release protects foliage).")
                Text("• Cover delicate nursery beds and seedlings with row covers.")
                Text("• Ensure tractor block heaters are plugged in for early morning operations.")
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = EarthPrimary)
            ) {
                Text("Understood", fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
fun ReportPestDialog(
    onDismiss: () -> Unit,
    onNavigateToChat: () -> Unit
) {
    var notes by remember { mutableStateOf("") }
    var selectedPestType by remember { mutableStateOf("Fungal Leaf Spots") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = Icons.Default.BugReport, contentDescription = null, tint = EarthPrimary)
                Text(
                    text = "Report Pest / Disease",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Select symptom observed:",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold)
                )

                listOf("Fungal Leaf Spots", "Aphids / Stem Borers", "Yellowing Foliage", "Root Rot / Wilt").forEach { pest ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedPestType = pest },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedPestType == pest,
                            onClick = { selectedPestType = pest },
                            colors = RadioButtonDefaults.colors(selectedColor = EarthPrimary)
                        )
                        Text(text = pest, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Field Location & Observation notes") },
                    placeholder = { Text("e.g. West Field corner showing orange spots...") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onDismiss()
                    onNavigateToChat()
                },
                colors = ButtonDefaults.buttonColors(containerColor = EarthPrimary)
            ) {
                Text("Analyze with AI Chat", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun ProfileDialog(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Farmer Profile",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .border(2.dp, EarthPrimary, CircleShape)
                ) {
                    AsyncImage(
                        model = FARMER_AVATAR_URL,
                        contentDescription = "John Miller",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "John Miller",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Miller Valley Farms • AgriSmart Pro Member",
                        style = MaterialTheme.typography.bodySmall.copy(color = SkySecondary)
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AgriSurfaceContainerLow)
                        .padding(14.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Managed Land:", style = MaterialTheme.typography.bodySmall)
                            Text("215.0 Acres", fontWeight = FontWeight.Bold)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Active Crops:", style = MaterialTheme.typography.bodySmall)
                            Text("Wheat, Soybeans, Groundnut", fontWeight = FontWeight.Bold)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Sensors Connected:", style = MaterialTheme.typography.bodySmall)
                            Text("14 Telemetry Nodes", fontWeight = FontWeight.Bold, color = EarthPrimary)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Location:", style = MaterialTheme.typography.bodySmall)
                            Text("Midwest Sector B", fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = EarthPrimary)
            ) {
                Text("Done")
            }
        }
    )
}

@Composable
fun FilterDialog(
    currentFilter: String,
    onSelectFilter: (String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Filter Fields",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Critical", "Optimal", "Fallow").forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onSelectFilter(option) }
                            .padding(vertical = 10.dp, horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = if (currentFilter == option) FontWeight.Bold else FontWeight.Normal,
                                color = if (currentFilter == option) EarthPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        )
                        if (currentFilter == option) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = EarthPrimary)
                        }
                    }
                }
            }
        },
        confirmButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun LanguageDialog(
    currentLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Select Language / भाषा चुनें",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppLanguage.entries.forEach { lang ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onSelectLanguage(lang) }
                            .padding(vertical = 10.dp, horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = lang.displayName,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = if (currentLanguage == lang) FontWeight.Bold else FontWeight.Normal,
                                color = if (currentLanguage == lang) EarthPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        )
                        if (currentLanguage == lang) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = EarthPrimary)
                        }
                    }
                }
            }
        },
        confirmButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun FieldDetailDialog(
    field: FieldItem,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = field.name,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Crop: ${field.crop} (${field.acres.toInt()} Acres)",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                )
                Text(
                    text = "Sowed: ${field.sowedDate} • Growth Stage: ${field.growthStage}",
                    style = MaterialTheme.typography.bodySmall.copy(color = SkySecondary)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(AgriSurfaceContainerLow)
                        .padding(12.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("NDVI Satellite Health: ${field.ndviHealth}", fontWeight = FontWeight.Bold)
                        Text("Soil Moisture: ${field.soilMoistureLabel}", fontWeight = FontWeight.Bold)
                        Text("Current Growth: ${(field.growthProgress * 100).toInt()}% completed")
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(EarthPrimaryContainer.copy(alpha = 0.2f))
                        .padding(12.dp)
                ) {
                    Text(
                        text = field.aiInsight,
                        style = MaterialTheme.typography.bodySmall.copy(color = EarthPrimary, lineHeight = 18.sp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = EarthPrimary)
            ) {
                Text("Done")
            }
        }
    )
}
