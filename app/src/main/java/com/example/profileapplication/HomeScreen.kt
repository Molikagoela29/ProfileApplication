package com.example.profileapplication


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profileapplication.ui.theme.blue
import com.example.profileapplication.ui.theme.darkGray
import com.example.profileapplication.ui.theme.lightGray
import com.example.profileapplication.ui.theme.white
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.ui.graphics.Color
import com.example.profileapplication.ui.theme.black
import com.example.profileapplication.ui.theme.gray
import com.example.profileapplication.ui.theme.lightGray2
import com.example.profileapplication.ui.theme.lightGray3

@Composable
fun HomeScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 40.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ProfileHeader()
        // this column is made for content area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SectionTitle("Bio")

            ContentCard {
                Text("Hi, I am John Doe. I am a professional App Developer, I have developed multiple industry level apps.",
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    color = black
                )
            }

            SectionTitle("Education")

            ContentCard {
                Column {
                    Column(modifier = Modifier.fillMaxWidth()){
                        Text("Bachelor of Computer Science",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = black
                        )
                        Text("TIET, Patiala",
                            fontSize = 14.sp,
                            color = darkGray
                        )
                        Text("2018-2022",
                            fontSize = 14.sp,
                            color = gray
                        )

                    }

                    Divider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        thickness = 1.dp,
                        color = lightGray3
                    )

                    Column(modifier = Modifier.fillMaxWidth()){
                        Text("Android Development Certification",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = black
                        )
                        Text("Google Developers",
                            fontSize = 14.sp,
                            color = darkGray
                        )
                        Text("2022",
                            fontSize = 14.sp,
                            color = gray
                        )

                    }

                    Divider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        thickness = 1.dp,
                        color = lightGray3
                    )

                    Column(modifier = Modifier.fillMaxWidth()){
                        Text("Kotlin Masterclass",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = black
                        )
                        Text("Online Course Platform",
                            fontSize = 14.sp,
                            color = darkGray
                        )
                        Text("2023",
                            fontSize = 14.sp,
                            color = gray
                        )

                    }
                }
            }

            SectionTitle("Achievements")

            ContentCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("->",
                            fontSize = 16.sp,
                            modifier = Modifier.padding(end = 8.dp),
                            color = black
                        )
                        Text("Completed 200+ Leetcode Problems",
                            fontSize = 16.sp,
                            color = black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("->",
                            fontSize = 16.sp,
                            modifier = Modifier.padding(end = 8.dp),
                            color = black
                        )
                        Text("Published 3 apps on Google Play Store",
                            fontSize = 16.sp,
                            color = black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("->",
                            fontSize = 16.sp,
                            modifier = Modifier.padding(end = 8.dp),
                            color = black
                        )
                        Text("Winner of Regional Hackathon 2023",
                            fontSize = 16.sp,
                            color = black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("->",
                            fontSize = 16.sp,
                            modifier = Modifier.padding(end = 8.dp),
                            color = black
                        )
                        Text("Open Source Contributor",
                            fontSize = 16.sp,
                            color = black
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileHeader(){
    Card (
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical =8.dp)
            .fillMaxWidth(),
        colors = cardColors(containerColor = white),
        elevation = cardElevation(8.dp)
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
              painter = painterResource(id = R.drawable.ceo),
                contentDescription = "profile picture",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "John Doe",
                color = blue,
                style = typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Text(
                "Android App Developer",
                color = darkGray,
                style = typography.bodyLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SectionTitle(title: String){
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = blue,
        modifier = Modifier.padding(bottom = 4.dp)
    )
}

@Composable
fun ContentCard(content: @Composable () -> Unit){
    Card (
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = cardColors(containerColor = lightGray2),
        elevation = cardElevation(2.dp)
    ){
        Box(
            modifier = Modifier.padding(16.dp)
        ) {
            content()
        }
    }

}