package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.AppLanguage
import com.example.model.NavTab
import com.example.ui.theme.AgriError
import com.example.ui.theme.AgriOutlineVariant
import com.example.ui.theme.AgriSurfaceContainerLow
import com.example.ui.theme.EarthOnPrimary
import com.example.ui.theme.EarthOnPrimaryContainer
import com.example.ui.theme.EarthPrimary
import com.example.ui.theme.EarthPrimaryContainer
import com.example.ui.theme.SkyOnSecondaryContainer
import com.example.ui.theme.SkySecondary
import com.example.ui.theme.SkySecondaryContainer

const val FARMER_AVATAR_URL = "https://lh3.googleusercontent.com/aida-public/AB6AXuDNes_7T0byx8R4lxGBm6Fs1IobfmWLUpEmFFbl3yBXS6OYJ6EruWZICvZe7U4zh5sLrcRy0x1RcYZNLD4zGBl68pmInirg6ulyc3sz4_adTeCOaeOGexkV4w2K0cbY6iIQaSId7AkYzghsgXUhoWflVzo8YgnUEyoXC-fidMhbkESoOGjOC5bwiZ7JpLc0uMis3XoEO1EML0ki8QESV0Y6-qYq52NquW21yzjd5WT8xQM5JC-AMbi4"

@Composable
fun AgriTopAppBar(
    currentLanguage: AppLanguage,
    onLanguageClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    searchQuery: String = "",
    onSearchChange: (String) -> Unit = {},
    showSearchInHeader: Boolean = false,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.surface)
            .border(width = 0.5.dp, color = AgriOutlineVariant.copy(alpha = 0.6f))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Logo & App Name
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { onProfileClick() }
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(EarthPrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Eco,
                    contentDescription = "AgriSmart Logo",
                    tint = EarthOnPrimaryContainer,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "AgriSmart",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = EarthPrimary
                    )
                )
                Text(
                    text = "Farmer First AI",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = SkySecondary,
                        fontSize = 10.sp
                    )
                )
            }
        }

        // Right actions
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Language Button
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(AgriSurfaceContainerLow)
                    .clickable { onLanguageClick() }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = "Language",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = currentLanguage.code,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = EarthPrimary
                        )
                    )
                }
            }

            // Notification with Red Dot
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable { onNotificationsClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
                // Red badge
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .align(Alignment.TopEnd)
                        .padding(top = 6.dp, end = 6.dp)
                        .clip(CircleShape)
                        .background(AgriError)
                )
            }

            // Profile Avatar
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .border(1.dp, AgriOutlineVariant, CircleShape)
                    .clickable { onProfileClick() }
            ) {
                AsyncImage(
                    model = FARMER_AVATAR_URL,
                    contentDescription = "Farmer Profile",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun AgriBottomNavigationBar(
    currentTab: NavTab,
    onTabSelected: (NavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.surface)
            .border(width = 0.5.dp, color = AgriOutlineVariant.copy(alpha = 0.7f))
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavTab.entries.forEach { tab ->
            val isSelected = tab == currentTab
            val (icon, label) = when (tab) {
                NavTab.HOME -> (if (isSelected) Icons.Default.Home else Icons.Outlined.Home) to "Home"
                NavTab.FIELDS -> (if (isSelected) Icons.Default.Eco else Icons.Outlined.Eco) to "Fields"
                NavTab.AI_CHAT -> (if (isSelected) Icons.Default.QrCode2 else Icons.Outlined.QrCode2) to "AI Chat"
                NavTab.WEATHER -> (if (isSelected) Icons.Default.Cloud else Icons.Outlined.Cloud) to "Weather"
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(24.dp))
                    .background(if (isSelected) SkySecondaryContainer else Color.Transparent)
                    .clickable { onTabSelected(tab) }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .testTag("tab_${tab.name.lowercase()}"),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = if (isSelected) SkyOnSecondaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) SkyOnSecondaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun AgriSideNavigationDrawer(
    currentTab: NavTab,
    onTabSelected: (NavTab) -> Unit,
    onAskAiClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(260.dp)
            .background(MaterialTheme.colorScheme.surface)
            .border(width = 0.5.dp, color = AgriOutlineVariant.copy(alpha = 0.7f))
            .padding(vertical = 24.dp, horizontal = 16.dp)
    ) {
        // App header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(EarthPrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Eco,
                    contentDescription = null,
                    tint = EarthOnPrimaryContainer,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "AgriSmart",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = EarthPrimary
                    )
                )
                Text(
                    text = "Farmer First AI",
                    style = MaterialTheme.typography.labelSmall.copy(color = SkySecondary)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation Tabs
        NavTab.entries.forEach { tab ->
            val isSelected = tab == currentTab
            val (icon, label) = when (tab) {
                NavTab.HOME -> (if (isSelected) Icons.Default.Home else Icons.Outlined.Home) to "Home"
                NavTab.FIELDS -> (if (isSelected) Icons.Default.Eco else Icons.Outlined.Eco) to "Fields"
                NavTab.AI_CHAT -> (if (isSelected) Icons.Default.QrCode2 else Icons.Outlined.QrCode2) to "AI Chat"
                NavTab.WEATHER -> (if (isSelected) Icons.Default.Cloud else Icons.Outlined.Cloud) to "Weather"
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isSelected) SkySecondaryContainer else Color.Transparent)
                    .clickable { onTabSelected(tab) }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = if (isSelected) SkyOnSecondaryContainer else SkySecondary,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) SkyOnSecondaryContainer else SkySecondary
                    )
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        // Ask AI Big Button
        Button(
            onClick = onAskAiClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EarthPrimaryContainer,
                contentColor = EarthOnPrimaryContainer
            )
        ) {
            Icon(
                imageVector = Icons.Default.QrCode2,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Ask AI",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(AgriOutlineVariant.copy(alpha = 0.5f))
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Profile & Settings
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .clickable { onProfileClick() }
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Profile",
                tint = SkySecondary,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = "Profile",
                style = MaterialTheme.typography.labelLarge.copy(color = SkySecondary)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .clickable { onSettingsClick() }
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings",
                tint = SkySecondary,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = "Settings",
                style = MaterialTheme.typography.labelLarge.copy(color = SkySecondary)
            )
        }
    }
}
