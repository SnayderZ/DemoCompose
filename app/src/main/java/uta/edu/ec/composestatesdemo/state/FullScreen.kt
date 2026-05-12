package uta.edu.ec.composestatesdemo.state

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun FullScreen(modifier: Modifier= Modifier){
    var counter by remember { mutableStateOf(0) }
    Column(modifier=modifier.padding(16.dp)) {
        Heading()
        HorizontalDivider()
        ShowCounter(counter)
        IncrementButton{counter++}
        HorizontalDivider()
        Footer()


    }
}

@Composable
fun ShowCounter(value: Int) {
    println(">>> Encabezado recompuesto: ${value}")
    Text("Contaador", fontSize = 32.sp)
}

@Composable
fun Heading(){
    println(">>> Encabezado recompuesto:")
    Text("Mi app", fontSize = 22.sp)
}
@Composable
fun IncrementButton(onClick: () -> Unit ){
    println(">>> Boton Incrementar")
    Button(onClick=onClick) {
        Text("+1")
    }
}

@Composable
fun Footer(){
    println(">>> Pie de pagina recompuesto")
    Text("Mi App-Pie de Pagina", fontSize = 22.sp)
}