package uta.edu.ec.composestatesdemo.state

import android.os.Debug
import android.widget.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun MainScreen(modifier: Modifier= Modifier){
    var count by remember { mutableStateOf(0) }
    Column(
        modifier=modifier.padding(16.dp)
    ) {
        Spacer(modifier= Modifier.height(25.dp))
        Text(text = "Total combinado: $count")
        Spacer(modifier= Modifier.height(8.dp))
        Row() {
            CountButton("A",count){count++}
            Spacer(modifier= Modifier.height(8.dp))
            CountButton("B",count){count++}
            Spacer(modifier=Modifier.height(8.dp))
            CountButton("Restar",count) {count-- }
            Spacer(modifier= Modifier.height(8.dp))

            Spacer(modifier= Modifier.height(8.dp))
            CountButton("Multiplicar", count) {count*=2 }

        }
        Button(onClick = {
            count=0
        }){
            Text(text = "Resetear")
        }
    }
}
@Composable
fun CountButton(label: String,count:Int,onClick:()->Unit){
    Button(onClick=onClick, modifier= Modifier.padding(horizontal = 6.dp)){
        Text("$label:$count")
    }

}
@Composable
fun Temperatuta(modifier: Modifier= Modifier){
    var celsius by remember { mutableStateOf("0") }
    //La siguiente variable no es un ESTADO INDEPENDIENTE, es un estado DERIVADO
    val fahreinheit by remember { derivedStateOf { val c = celsius.toFloatOrNull() ?: 0f
        "%.1f".format(c*9f/5f + 32f)} }
    Column(modifier= modifier.padding(16.dp)) {
        TextField(value = celsius, onValueChange = {celsius=it}, label = {Text(text = "Celsius")})
        Spacer(modifier= Modifier.height(8.dp))
        Text(text = "Fahreinheit: $fahreinheit", fontSize = 16.sp)
    }
}
