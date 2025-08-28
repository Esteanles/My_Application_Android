package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.text.font.FontWeight
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.Black
) {

Surface(color = backgroundColor, modifier = modifier.fillMaxSize()){
    Column(verticalArrangement = Arrangement.Center, modifier = modifier.fillMaxSize()) {
        Row (
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ){
        Text(
            text = "♥",
            modifier = modifier.padding( all = 24.dp),
            fontSize = 30.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        }

        Text(
            text = " My childlike creativity, purity, and honesty is honestly being crowded by these grown thoughts/ Reality is catching up with me, taking my inner child, I'm fighting for custody",
            modifier = modifier.padding(all = 24.dp),
            color = Color.White,
            textAlign = TextAlign.Center,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )


        Text(
            text = " MBDTF",
            modifier = modifier.fillMaxWidth().padding(all = 24.dp),
            color = Color.Black,
            textAlign = TextAlign.Center,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

    }
  }
}


//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
    //MyApplicationTheme {
       // Greeting()
   // }
//}
@Composable
fun backgroundImage(modifier: Modifier = Modifier){
    val image = painterResource(id = R.drawable.imagen_fondo_de_pantalla)
    Box{

     Image(
    painter = image,
    modifier = modifier.fillMaxSize(),
    contentDescription = "",
    contentScale = ContentScale.Crop,

)
Greeting(backgroundColor = Color.Transparent, modifier = modifier)
    }
    }


@Preview(showBackground = true)
@Composable
fun BackgroundImagePreview() {
    MyApplicationTheme {
        backgroundImage()
    }
}