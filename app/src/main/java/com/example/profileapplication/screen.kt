package com.example.profileapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun JustText(){
    Text("Humble Coders")
}

@Composable
fun TextWithModifier(){

    Text("Humble Coders",
        modifier = Modifier
            .background(Color.Blue)
            .padding(100.dp),
        fontSize = 50.sp,
        color = Color.White
    )
}

@Composable
fun TextInColumn(){
    Column(
        modifier = Modifier
            .background(Color.LightGray)
            .padding(50.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("First Text", fontSize = 25.sp, modifier = Modifier.padding(50.dp))
        Text("Second Text", fontSize = 25.sp, modifier = Modifier.padding(50.dp))
    }
}

@Composable
fun YoutubeThumbnail(){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            "",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(50.dp),
            color = Color.White
        )

        Text(
            "▶",
            modifier = Modifier
                .background(Color.Red)
                .padding(8.dp),
            color = Color.White
        )

    }
}

@Composable
fun Box(){

    androidx.compose.foundation.layout.Box (
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            "",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(50.dp),
            color = Color.White
        )

        Text(
            "▶",
            modifier = Modifier
                .background(Color.Red)
                .padding(8.dp),
            color = Color.White
        )

    }
}

// we can use box to center things quickly
@Composable
fun BoxForCentre(){
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            "I'm centered"
        )
    }
}

@Composable
fun Nested() {
    // a column to hold the header, content and the footer
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(50.dp)
    ){
        // header or top bar
        androidx.compose.foundation.layout.Box (
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Blue)
                .padding(10.dp)
        ) {
            Text(
                "Header",
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )

        }

        // content
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Humble Coders"

            )
        }

        // footer
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.DarkGray)
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(Color.Red)
                    .padding(8.dp)
            ) {
                Text(
                    "Button 1",
                    color = Color.White
                )
            }

            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(Color.Green)
                    .padding(8.dp)
            ) {
                Text(
                    "Button 2",
                    color = Color.White
                )
            }

            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(Color.Cyan)
                    .padding(8.dp)
            ) {
                Text(
                    "Button 3",
                    color = Color.White
                )
            }

        }

    }

}


@Composable
fun Card(){
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .padding(16.dp)
            .padding(top = 100.dp)
            .border(2.dp, Color.Gray)
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Delete Confirmation",
                fontSize = 20.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Text("Are you sure you want to delete this item?",
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ){
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .background(Color.Red)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text("Delete",
                        color = Color.White)
                }
            }
        }
    }

}

@Composable
fun Centre() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        ColorEx()
    }
}

@Composable
fun CounterExample(){
    //var count = 0
    var count by remember { mutableStateOf(0) }

    Column(
        horizontalAlignment =  Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ){
        Text("Count: $count",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            Button(
                onClick = {
                    count--
                    println("Decreased to $count")
                }
            ){
                Text("Decrease")
            }

            Button(
                onClick = {
                    count++
                    println("Increased to $count")
                }
            ){
                Text("Increase")
            }
        }

    }
}

@Composable
fun ColorEx(){
    var isBlue by remember { mutableStateOf(true) }

    val bgColor =
        if(isBlue == true){
            Color.Blue
        }
        else{
            Color.Red
        }

    Column(
        modifier = Modifier.fillMaxWidth() ,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .background(bgColor)
                .size(150.dp)
        ) {  }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                /*if(isBlue == true){
                    isBlue = false
                }
                else if(isBlue == false){
                    isBlue = true
                }*/

                isBlue = !isBlue
            }
        ){
            Text("Toggle Colour")
        }
    }
}