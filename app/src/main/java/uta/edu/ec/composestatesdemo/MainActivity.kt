package uta.edu.ec.composestatesdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import uta.edu.ec.composestatesdemo.state.CounterComponent
import uta.edu.ec.composestatesdemo.state.FullScreen
import uta.edu.ec.composestatesdemo.state.MainScreen
import uta.edu.ec.composestatesdemo.state.MainScreen2
import uta.edu.ec.composestatesdemo.state.MyState
import uta.edu.ec.composestatesdemo.state.SingleForm
import uta.edu.ec.composestatesdemo.state.Temperatuta
import uta.edu.ec.composestatesdemo.ui.theme.ComposeStatesDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeStatesDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //MyState(Modifier.padding(innerPadding))
                    //CounterComponent(Modifier.padding(innerPadding))
                    //SingleForm(Modifier.padding(innerPadding))
                    //FullScreen(Modifier.padding(innerPadding))
                    //MainScreen()
                    //Temperatuta(Modifier.padding(innerPadding))
                    MainScreen2(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeStatesDemoTheme {
        Greeting("Android")
    }
}