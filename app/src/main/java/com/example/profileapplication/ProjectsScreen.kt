package com.example.profileapplication

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.profileapplication.ui.theme.blue
import com.example.profileapplication.ui.theme.white
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.profileapplication.ui.theme.amberText
import com.example.profileapplication.ui.theme.black
import com.example.profileapplication.ui.theme.blue2
import com.example.profileapplication.ui.theme.greenText
import com.example.profileapplication.ui.theme.lightAmber
import com.example.profileapplication.ui.theme.lightGray3
import com.example.profileapplication.ui.theme.lightGreen

data class ProjectData(
    val name: String,
    val techStack: String,
    val description: String,
    val completed: Boolean
)

@Composable
fun ProjectsScreen(){

    var selectedCategoryInParent by remember { mutableStateOf("Completed") }
    var projects by remember { mutableStateOf(ProjectList) }
    var showAddDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxSize()) {

            Spacer(modifier = Modifier.height(40.dp))

            ProfileHeader()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ){
                ProjectCategoryTabs(
                    selectedCategoryInParent,
                    selectedCategoryInParent = { sentCategory ->
                        selectedCategoryInParent = sentCategory
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                var filteredProjects = projects.filter{
                    if(selectedCategoryInParent == "Completed") {
                        it.completed
                    } else {
                        !it.completed
                    }
                }

                LazyColumn (
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ){
                    items(filteredProjects){ project ->
                        ProjectCard(project = project)
                    }
                }

                Button(
                    onClick = {
                        showAddDialog = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(blue)
                    ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Project",
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text("Add New Project")
                }
                if(showAddDialog == true) {
                    AlertBox(
                        onDismiss = { showAddDialog = false },
                        onAddProject = { projectNameInAlert, techStackInAlert, descriptionInAlert ->
                            projects = projects + ProjectData(projectNameInAlert, techStackInAlert, descriptionInAlert, if(selectedCategoryInParent == "Completed") true else false)
                            showAddDialog = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProjectCategoryTabs(
    selectedCategoryInChild : String,
    selectedCategoryInParent : (String) -> Unit
){
    TabRow(
        selectedTabIndex = if(selectedCategoryInChild == "Completed") 0 else 1,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        containerColor = white,
        contentColor = blue
    ) {
        Tab(
            selected = if(selectedCategoryInChild == "Completed") true else false,
            onClick = {selectedCategoryInParent("Completed")},
            text = {Text("Completed")}
        )

        Tab(
            selected = if(selectedCategoryInChild == "In Progress") true else false,
            onClick = {selectedCategoryInParent("In Progress")},
            text = {Text("In Progress")}
        )
    }
}

var ProjectList = listOf(

    ProjectData(
        name = "CGPA Calculator",
        techStack = "Kotlin, Jetpack Compose",
        description = "An app to calculate CGPA based on course credits and grades.",
        completed = true
    ),
    ProjectData(
        name = "Wishlist App",
        techStack = "Kotlin, Firebase, Material Design",
        description = "An app to create and manage your wishlist with cloud synchronization.",
        completed = true
    ),
    ProjectData(
        name = "Portfolio App",
        techStack = "Jetpack Compose, Room Database",
        description = "A portfolio management app to showcase your projects and skills.",
        completed = false
    ),
    ProjectData(
        name = "E-commerce App",
        techStack = "Kotlin, Retrofit, MVVM",
        description = "An online shopping app with product catalog and cart functionality.",
        completed = false
    )

)

@Composable
fun ProjectCard(
    project: ProjectData
){

    val backgroundColor = if (project.completed == true) lightGreen else lightAmber
    val statusTextColor = if(project.completed) greenText else amberText

    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.fillMaxWidth()){
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ){
                    Text(
                        text = project.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = black
                    )
                    Text(
                        text = if(project.completed) "Completed" else "In Progress",
                        fontSize = 14.sp,
                        color = statusTextColor
                    )
                }

                IconButton(
                    onClick = { expanded = !expanded },
                ) {
                   Icon(
                       imageVector = if(expanded == true) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                       contentDescription = if(expanded == true) "Show Less" else "Show More",
                       tint = black
                   )
                }
            }

            AnimatedVisibility(
                visible = if(expanded == true) true else false,
                enter = expandVertically(animationSpec = tween(200)),
                exit = shrinkVertically(animationSpec = tween(200))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Divider(color = lightGray3)

                    Spacer(modifier = Modifier.height(8.dp))

                    //Tech Stack
                    Row (){
                        Text(
                            text = "Tech Stack: ",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(100.dp),
                            color = black
                        )
                        Text(
                            text = project.techStack,
                            color = black
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Description
                    Row (){
                        Text(
                            text = "Description: ",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(100.dp),
                            color = black
                        )
                        Text(
                            text = project.description,
                            color = black
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun AlertBox(
    onDismiss: () -> Unit,
    onAddProject: (String, String, String) -> Unit
) {

    var projectNameInAlert by remember { mutableStateOf("") }
    var techStackInAlert by remember { mutableStateOf("") }
    var descriptionInAlert by remember { mutableStateOf("") }

    AlertDialog(
        title = { Text("Add New Project") },
        text = {
            Column {
                TextField(
                    value = projectNameInAlert,
                    onValueChange = { projectNameInAlert = it },
                    label = { Text("Project Name") },
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = techStackInAlert,
                    onValueChange = { techStackInAlert = it },
                    label = { Text("Tech Stack") },
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = descriptionInAlert,
                    onValueChange = { descriptionInAlert = it },
                    label = { Text("Project Description") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        onDismissRequest = {
            onDismiss()
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismiss()
                }
            ) {
                Text(text ="Cancel",
                    color = blue2
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onAddProject(projectNameInAlert, techStackInAlert, descriptionInAlert)
                },
                colors = ButtonDefaults.buttonColors(blue2)
            ) {
                Text("Add Project")
            }
        }
    )
}