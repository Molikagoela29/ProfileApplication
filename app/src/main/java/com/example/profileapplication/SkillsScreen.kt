package com.example.profileapplication

import android.app.AlertDialog
import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profileapplication.ui.theme.black
import com.example.profileapplication.ui.theme.blue
import com.example.profileapplication.ui.theme.blue2
import com.example.profileapplication.ui.theme.darkGray
import com.example.profileapplication.ui.theme.lightBlue2
import com.example.profileapplication.ui.theme.lightGray
import com.example.profileapplication.ui.theme.lightGray2
import com.example.profileapplication.ui.theme.lightGray4
import com.example.profileapplication.ui.theme.white2

data class SkillData(
    val imageIcon: Int = R.drawable.skill,
    val name: String,
    val level: Float //75/100=75%
)

@Composable
fun SkillScreen(){

    var showDialog by remember { mutableStateOf(false) }

    var skills by remember {
        mutableStateOf(
            listOf(
                SkillData(R.drawable.kotlin, "Kotlin", 0.9f),
                SkillData(R.drawable.jetpack, "Jetpack Compose", 0.85f),
                SkillData(R.drawable.android, "Android", 0.8f),
                SkillData(R.drawable.ui, "UI/UX", 0.7f),
                SkillData(R.drawable.java, "Java", 0.75f),
                SkillData(R.drawable.git, "Git", 0.8f)
            )
        )
    }

    Box (modifier = Modifier.fillMaxSize()){
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            ProfileHeader()

            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ){
                // section title
                Text(
                    text = "My Skills",
                    fontSize = 20.sp,
                    color = blue,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2), // Fix the no. of columns
                    contentPadding = PaddingValues(4.dp, 4.dp, 4.dp, 80.dp), // Bottom padding for navigation
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ){
                    items(skills) {skill ->
                        SkillCard(skill = skill)
                    }
                }

                Button(
                    onClick = { showDialog = true},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = buttonColors(
                        containerColor = blue2,
                        contentColor = white2
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Skill",
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "Add New Skill",
                        fontSize = 16.sp
                    )
                }
                if(showDialog == true){
                    AlertBox(
                        onAddSkill = { skillName ->
                            skills = skills + SkillData(name = skillName, level = 0.75f)
                            showDialog = false
                        },
                        onDismiss = { showDialog = false }
                    )
                }
            }
        }
    }
}
@Composable
fun SkillCard(
    skill: SkillData
){
    androidx.compose.material3.Card(
        modifier = Modifier.fillMaxWidth(),//(mystery)
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = lightGray2)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            // Icon in a circle
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(lightBlue2),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(id = skill.imageIcon),
                    contentDescription = null,
                    modifier = Modifier.size(36.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Skill Name
            Text(
                text = skill.name,
                fontSize = 16.sp,
                color = black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Skill level indicator
            LinearProgressIndicator(
                progress = {skill.level},
                modifier = Modifier.fillMaxWidth(),
                color = blue,
                trackColor = lightGray4,
                strokeCap = StrokeCap.Square
            )

            // Skill level as percentage
            Text(
                text = "${(skill.level * 100).toInt()}%", // toInt -> typecasting float to int
                fontSize = 12.sp,
                color = darkGray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun AlertBox(
    onDismiss: () -> Unit,
    onAddSkill: (String) -> Unit
){

    var skillName by remember { mutableStateOf("") }

    AlertDialog(
        title = { Text("Add New Skill") },
        text = {
            Column {
                OutlinedTextField(
                    value = skillName,
                    onValueChange = { skillName = it },
                    label = { Text("Skill Name") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        onDismissRequest = { onDismiss()},
        dismissButton = {
            TextButton(
                onClick = {onDismiss()}
            ) {
                Text(
                    text ="Cancel",
                    color = blue2
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onAddSkill(skillName) },
                colors = buttonColors(blue2)
            ) {
                Text("Add")
            }
        }
    )
}