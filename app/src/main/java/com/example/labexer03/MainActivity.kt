package com.example.labexer03

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animate
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.labexer03.ui.theme.Labexer03Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Labexer03Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyDeck(
                        messages = SampleData.items,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


    data class Message(val author:String , val body:String)


@Composable
fun MyCard(msg : Message , modifier: Modifier){
    Row(modifier = modifier){
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription ="Logo",
            modifier = Modifier.size(50.dp).clip(CircleShape).border(2.dp, MaterialTheme.colorScheme.primary,CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))

        var isSelected by remember { mutableStateOf(false) }
         val surfaceBk by animateColorAsState(
             if(isSelected) MaterialTheme.colorScheme.primary
             else
                 MaterialTheme.colorScheme.surface
         )
        Surface(modifier= Modifier.fillMaxSize()) {
            Column(modifier=Modifier.clickable{isSelected=!isSelected}) {
                Text(
                    msg.author,
                    color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(4.dp))

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    shadowElevation = 10.dp,
                    modifier = Modifier.animateContentSize().padding(3.dp),
                    color = surfaceBk
                ) {
                    Text(
                        msg.body,
                        modifier = Modifier.padding(10.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

    }
}

@Preview
@Composable
fun PreviewMyCard() {
    Labexer03Theme(dynamicColor = false){
        MyCard(msg = Message("Joe"
            , "Hello world")
            , modifier = Modifier.padding(10.dp))
    }

}

@Composable
fun MyDeck(messages:List<Message>,modifier: Modifier){

    LazyColumn {
        items(messages){
            message -> MyCard(msg=message , modifier = Modifier.padding(10.dp))
        }
    }
}

@Preview
@Composable
fun PreviewMyDeck(){
    Labexer03Theme(dynamicColor = true){
        MyDeck(messages = SampleData.items,
            modifier = Modifier.padding(10.dp))
    }
}







