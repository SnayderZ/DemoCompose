package uta.edu.ec.composestatesdemo.state

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Componente: STATELES: Componente sin estado
//No tiene estado, no tiene remember ni un mutableStatOf propios
@Composable
fun Counter(count: Int,
            onIncrement: () -> Unit,
            onDecrement:()-> Unit,
            modifier: Modifier= Modifier){

    Column(modifier=modifier) {
        Text("Valor: $count", fontSize = 32.sp)
        Row() {
            Button(onClick = onIncrement) {Text("-") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onDecrement) {Text("+") }
        }
    }
}

//Componente: STATEFULL: Componente con estado
@Composable
fun MainScreen2(modifier: Modifier= Modifier){
    var count by remember { mutableStateOf(0) }
    Column(modifier=modifier.padding(16.dp)) {
        //El padre puede usar "count" para cualquier cosa
        Text("El padre puede variable count: $count | El Doble: ${count*2}" )
        Spacer(modifier= Modifier.height(16.dp))
        Counter(count=count, onIncrement = {count++}, onDecrement = {count--})
        Spacer(Modifier.height(16.dp))

        //Reutilizar el MISMO componente
        var count2 by remember { mutableStateOf(100) }
        Text("Segundo contador:")
        Spacer(Modifier.height(16.dp))
        Counter(count=count2, onIncrement = {count2++}, onDecrement = {count2--})

    }
}