package uta.edu.ec.composestatesdemo.state

import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun MyState(modifier: Modifier){
    //Proposito:
    //Al presionar (clic) en el Tet que desea
    //que un contador que inicializa en 0 vaya sumando 1

    var number: String ="0";

    Text(text = "Presione aqui : $number" , modifier = Modifier.clickable{
        number+=1;
    })
}