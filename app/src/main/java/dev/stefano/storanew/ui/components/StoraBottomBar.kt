package dev.stefano.storanew.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.R
import dev.stefano.storanew.ui.theme.StoraNewTheme

private data class StoraTabInternalItem(
    val title: String,
    val iconRes: Int,
    val badgeCount: Int = 0 
)

@Composable
fun StoraBottomBar(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    previewBadges: Map<String, Int>? = null
){
    val tabs = listOf(
        StoraTabInternalItem(
            title = "Checkout",
            iconRes = R.drawable.ic_checkout,
            badgeCount = previewBadges?.get("Checkout") ?: 0
        ),
        StoraTabInternalItem(
            title = "Transaction",
            iconRes = R.drawable.ic_transaction,
            badgeCount = previewBadges?.get("Transaction") ?: 0
        ),
        StoraTabInternalItem(
            title = "Setup",
            iconRes = R.drawable.ic_setup,
            badgeCount = previewBadges?.get("Setup") ?: 0
        ),
        StoraTabInternalItem(
            title = "More",
            iconRes = R.drawable.ic_more,
            badgeCount = previewBadges?.get("More") ?: 0
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .navigationBarsPadding()
    ) {
        HorizontalDivider(
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f),
            thickness = 1.dp
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEachIndexed { index, tab ->
                val isSelected = selectedIndex == index

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(
                            color = if (isSelected) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.06f) else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onTabSelected(index) },
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        if (tab.badgeCount > 0) {
                            BadgedBox(
                                badge = {
                                    Badge(
                                        containerColor = Color.Blue,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier
                                            .offset(x = 1.dp, y = (-1).dp)
                                            .border(
                                                width = 2.dp,
                                                color = MaterialTheme.colorScheme.background,
                                                shape = CircleShape
                                            )
                                    ) {
                                        Text(text = tab.badgeCount.toString(), fontSize = 10.sp)
                                    }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(id = tab.iconRes),
                                    contentDescription = tab.title,
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        } else {
                            Icon(
                                painter = painterResource(id = tab.iconRes),
                                contentDescription = tab.title,
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.size(26.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = tab.title,
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun StoraBottomBarPreview() {
    StoraNewTheme(darkTheme = false) {
        StoraBottomBar(
            selectedIndex = 0,
            onTabSelected = {},
            previewBadges = mapOf(
                "Transaction" to 1,
                "Notifications" to 3
            )
        )
    }
}

@Preview(name = "Dark Mode")
@Composable
fun StoraBottomBarDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        StoraBottomBar(
            selectedIndex = 0,
            onTabSelected = {},
            previewBadges = mapOf(
                "Transaction" to 1,
                "Notifications" to 3
            )
        )
    }
}

