package uta.edu.ec.composestatesdemo.state


import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun CounterComponent(modifier: Modifier= Modifier){
    var count by remember() { mutableStateOf(0) }
    Column() {
        Button(
            onClick = {count ++}, modifier = modifier
        ){
            Text("Click: $count")
        }
        Button(
            onClick = {count --}, modifier = modifier
        ){
            Text("Click: $count")
        }
        Button(
            onClick = {count = 0}, modifier = modifier
        ){
            Text("Click: $count")
        }
    }

}