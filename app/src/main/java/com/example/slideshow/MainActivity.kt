package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlideshowApp()
        }
    }
}
@Composable
fun Slideshow(modifier: Modifier = Modifier) {
    var result by remember { mutableStateOf(1) }
    val imageResource = when(result) {
        1 -> R.drawable.image1
        2 -> R.drawable.image2
        3 -> R.drawable.image3
        4 -> R.drawable.image4
        5 -> R.drawable.image5
        else -> R.drawable.image6
    }
    val caption = when(result) {
        1 -> stringResource(R.string.team1)
        2 -> stringResource(R.string.team2)
        3 -> stringResource(R.string.team3)
        4 -> stringResource(R.string.team4)
        5 -> stringResource(R.string.team5)
        else -> stringResource(R.string.team6)
    }
    if (result > 6) result = 1
    if (result < 1) result = 6
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = caption,
            modifier = Modifier.padding(8.dp)
        )
        Image(
            painter = painterResource(imageResource),
            contentDescription = "1",
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { result-- }
            ) {
                Text(stringResource(R.string.previous))
            }
            Button(
                onClick = { result++ }
            ) {
                Text(stringResource(R.string.next))

            }
        }
    }
}
@Preview
@Composable
fun SlideshowApp() {
    Slideshow(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
}

