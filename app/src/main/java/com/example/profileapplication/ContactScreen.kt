package com.example.profileapplication

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profileapplication.ui.theme.black
import com.example.profileapplication.ui.theme.blue
import com.example.profileapplication.ui.theme.blue3
import com.example.profileapplication.ui.theme.darkGray
import com.example.profileapplication.ui.theme.lightBlue
import compose.icons.FeatherIcons
import compose.icons.feathericons.Github
import compose.icons.feathericons.Linkedin

@Composable
fun ContactScreen() {

    val context = LocalContext.current

    val contacts = listOf(
        Contact(Icons.Default.Email, "Email", "molikagoela@gmail.com", "Email"),
        Contact(Icons.Default.Phone, "Phone", "9306213394", "Phone"),
        Contact(FeatherIcons.Linkedin, "LinkedIn", "https://www.linkedin.com/in/molika-goela-728b2b328/", "Url"),
        Contact(FeatherIcons.Github, "GitHub", "https://github.com/molika-goela", "Url")
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            ProfileHeader()

            LazyColumn(
                contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    Text(
                        text = "Contact Me",
                        fontSize = 24.sp,
                        color = blue
                    )
                }
                items(contacts) { contact ->
                    ContactCard(contact, context)
                }
            }
        }
    }
}

data class Contact(
    val icon: ImageVector,
    val label: String,
    val value: String,
    val action: String
)

@Composable
fun ContactCard(
    contact: Contact,
    context: Context
){
    androidx.compose.material3.Card(
        onClick = {
            when(contact.action){
                "Url" -> {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(contact.value))
                    context.startActivity(intent)
                }
                "Email" -> {
                    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${contact.value}"))
                    context.startActivity(intent)
                }
                "Phone" -> {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.value}"))
                    context.startActivity(intent)
                }
            }
        },
        colors = cardColors(
            containerColor = lightBlue
        ),
        elevation = CardDefaults.cardElevation(2.dp),
        shape = RoundedCornerShape(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                contact.icon,
                contentDescription = null,
                tint = blue3,
                modifier = Modifier.padding(16.dp)
            )
            Column(modifier = Modifier.weight(1f)){
                Text(
                    text = contact.label,
                    fontSize = 20.sp,
                    color = black,
                    modifier = Modifier.padding(top = 16.dp, end = 16.dp)
                )
                Text(
                    text = contact.value,
                    fontSize = 14.sp,
                    color = darkGray,
                    modifier = Modifier.padding(top = 8.dp, end = 16.dp, bottom = 16.dp)
                )
            }
        }
    }
}