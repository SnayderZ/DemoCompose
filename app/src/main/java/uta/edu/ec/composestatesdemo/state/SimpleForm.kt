package uta.edu.ec.composestatesdemo.state

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

//import java.lang.reflect.Modifier

@Composable
fun SingleForm(modifier: Modifier){
    var name by remember{ mutableStateOf("") }

    var acceptTerms by remember {  mutableStateOf(false)}

    var counter by remember { mutableStateOf(0) }

    Column(modifier=modifier.padding(16.dp)) {
        TextField(value = name, onValueChange = {name=it}, label = {Text("Tu nombre")}

        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = acceptTerms, onCheckedChange = {acceptTerms=it})
            Text("Acepto los terminos")
        }
        Button(onClick = {counter++}, enabled = name.isNotEmpty()) {
            Text("Enviado ${counter} veces")
        }
        Button(onClick = {counter--}, enabled = name.isNotEmpty() && counter>=0) {
            Text("Enviado ${counter} veces")
        }
        Button(onClick = {counter=0}, enabled = name.isNotEmpty()) {
            Text("Enviado ${counter} veces")
        }

    }

}