package me.rhunk.snapenhance.ui.setup.screens.impl

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.rhunk.snapenhance.ui.setup.screens.SetupScreen

data class PermissionInfo(
    val icon: ImageVector,
    val titleKey: String,
    val descriptionKey: String,
    val category: String
)

class PermissionsExplanationScreen : SetupScreen() {
    override fun init() {
        // Allow progressing immediately since this is informational only
        allowNext(true)
    }

    @Composable
    override fun Content() {
        val scrollState = rememberScrollState()

        val permissions = remember {
            listOf(
                // Core Functionality
                PermissionInfo(
                    Icons.Default.Wifi,
                    "setup.permissions_explanation.permissions.internet.name",
                    "setup.permissions_explanation.permissions.internet.description",
                    "setup.permissions_explanation.categories.core_functionality"
                ),
                PermissionInfo(
                    Icons.Default.NetworkCheck,
                    "setup.permissions_explanation.permissions.network_state.name",
                    "setup.permissions_explanation.permissions.network_state.description",
                    "setup.permissions_explanation.categories.core_functionality"
                ),

                // Media Features
                PermissionInfo(
                    Icons.Default.CameraAlt,
                    "setup.permissions_explanation.permissions.camera.name",
                    "setup.permissions_explanation.permissions.camera.description",
                    "setup.permissions_explanation.categories.media_features"
                ),
                PermissionInfo(
                    Icons.Default.Mic,
                    "setup.permissions_explanation.permissions.audio.name",
                    "setup.permissions_explanation.permissions.audio.description",
                    "setup.permissions_explanation.categories.media_features"
                ),
                PermissionInfo(
                    Icons.Default.Storage,
                    "setup.permissions_explanation.permissions.storage.name",
                    "setup.permissions_explanation.permissions.storage.description",
                    "setup.permissions_explanation.categories.media_features"
                ),

                // Communication
                PermissionInfo(
                    Icons.Default.Contacts,
                    "setup.permissions_explanation.permissions.contacts.name",
                    "setup.permissions_explanation.permissions.contacts.description",
                    "setup.permissions_explanation.categories.communication"
                ),
                PermissionInfo(
                    Icons.Default.Message,
                    "setup.permissions_explanation.permissions.sms.name",
                    "setup.permissions_explanation.permissions.sms.description",
                    "setup.permissions_explanation.categories.communication"
                ),
                PermissionInfo(
                    Icons.Default.Phone,
                    "setup.permissions_explanation.permissions.phone_state.name",
                    "setup.permissions_explanation.permissions.phone_state.description",
                    "setup.permissions_explanation.categories.communication"
                ),
                PermissionInfo(
                    Icons.Default.PhoneInTalk,
                    "setup.permissions_explanation.permissions.call_logs.name",
                    "setup.permissions_explanation.permissions.call_logs.description",
                    "setup.permissions_explanation.categories.communication"
                ),

                // Location Features
                PermissionInfo(
                    Icons.Default.LocationOn,
                    "setup.permissions_explanation.permissions.location.name",
                    "setup.permissions_explanation.permissions.location.description",
                    "setup.permissions_explanation.categories.location_features"
                ),

                // System Integration
                PermissionInfo(
                    Icons.Default.Settings,
                    "setup.permissions_explanation.permissions.system_settings.name",
                    "setup.permissions_explanation.permissions.system_settings.description",
                    "setup.permissions_explanation.categories.system_integration"
                ),
                PermissionInfo(
                    Icons.Default.PowerSettingsNew,
                    "setup.permissions_explanation.permissions.boot.name",
                    "setup.permissions_explanation.permissions.boot.description",
                    "setup.permissions_explanation.categories.system_integration"
                ),
                PermissionInfo(
                    Icons.Default.BatteryChargingFull,
                    "setup.permissions_explanation.permissions.battery.name",
                    "setup.permissions_explanation.permissions.battery.description",
                    "setup.permissions_explanation.categories.system_integration"
                ),
                PermissionInfo(
                    Icons.Default.Wallpaper,
                    "setup.permissions_explanation.permissions.wallpaper.name",
                    "setup.permissions_explanation.permissions.wallpaper.description",
                    "setup.permissions_explanation.categories.system_integration"
                )
            )
        }

        val groupedPermissions = remember(permissions) {
            permissions.groupBy { context.translation[it.category] }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title
            Text(
                text = context.translation["setup.permissions_explanation.title"],
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Description
            Text(
                text = context.translation["setup.permissions_explanation.description"],
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Grouped permission cards
            groupedPermissions.forEach { (category, permissionsList) ->
                Text(
                    text = category,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                )

                OutlinedCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        permissionsList.forEach { permission ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = permission.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = context.translation[permission.titleKey],
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = context.translation[permission.descriptionKey],
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                    )
                                }
                            }

                            if (permission != permissionsList.last()) {
                                HorizontalDivider()
                            }
                        }
                    }
                }
            }

            // Important Notice Card
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.outlinedCardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = context.translation["setup.permissions_explanation.notice.title"],
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    Text(
                        text = context.translation["setup.permissions_explanation.notice.privacy"],
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )

                    Text(
                        text = context.translation["setup.permissions_explanation.notice.optional"],
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )

                    Text(
                        text = context.translation["setup.permissions_explanation.notice.control"],
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // Add some bottom padding for better scrolling
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
