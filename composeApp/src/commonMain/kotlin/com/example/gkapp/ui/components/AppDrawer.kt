package com.example.gkapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gkapp.data.model.MenuItem
import gkapp.composeapp.generated.resources.Res
import gkapp.composeapp.generated.resources.compose_multiplatform
import gkapp.composeapp.generated.resources.gkapplogo
import org.jetbrains.compose.resources.painterResource

@Composable
fun AppDrawer(
    onItemClick: (MenuItem) -> Unit,
    onClose: () -> Unit
) {
    ModalDrawerSheet(
        drawerContainerColor = Color.White,
        windowInsets = WindowInsets(0)
    ) {
        DrawerHeader()
        DrawerBody(
            items = listOf(
                MenuItem("home", "Home", Icons.Filled.Home),
                MenuItem("profile", "Profile", Icons.Filled.Person),
                MenuItem("settings", "Settings", Icons.Filled.Settings),
                MenuItem("rate", "Rate Us", Icons.Filled.Star),
                MenuItem("share", "Share", Icons.Filled.Share),
                MenuItem("about", "About", Icons.Filled.Info)
            ),
            onItemClick = {
                onItemClick(it)
                onClose()
            }
        )
    }
}

@Composable
fun DrawerHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp) // increased height
            .background(Color(0xFF255E9F)) // blue
            .statusBarsPadding(), // IMPORTANT: removes white area at top
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(Res.drawable.gkapplogo),
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Gujarat GK",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Learn & Grow",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 14.sp
            )
        }
    }
}


@Composable
fun DrawerBody(
    items: List<MenuItem>,
    onItemClick: (MenuItem) -> Unit
) {
    LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
        item {
            Text(
                text = "Others",
                modifier = Modifier.padding(16.dp),
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
        items(items) { item ->
            NavigationDrawerItem(
                label = { Text(text = item.title, color = Color.Black) },
                selected = false,
                onClick = { onItemClick(item) },
                icon = {
                    item.icon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = item.title,
                            tint = Color.Gray
                        )
                    }
                },
                modifier = Modifier.padding(horizontal = 12.dp),
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = Color.Transparent
                )
            )
        }
    }
}
