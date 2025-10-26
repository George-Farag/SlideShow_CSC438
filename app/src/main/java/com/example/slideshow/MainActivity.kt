package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.slideshow.ui.theme.SlideShowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlideShowTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SlideShowApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SlideShowApp(modifier: Modifier = Modifier) {
    val images = listOf(
        R.drawable.ephesus,
        R.drawable.hanging_gardens,
        R.drawable.lighthouse_of_alexandria,
        R.drawable.mausoleum_at_halicarnassus,
        R.drawable.pyramids,
        R.drawable.zues_sculpture,
        R.drawable.colossus_of_rhodes
    )

    val captions = listOf(
        "Temple of Artemis at Ephesus",
        "Hanging Gardens of Babylon",
        "Lighthouse of Alexandria",
        "Mausoleum at Halicarnassus",
        "Great Pyramid of Giza",
        "Statue of Zeus at Olympia",
        "Colossus of Rhodes"
    )

    var currentIndex by remember { mutableStateOf(0) }
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Image(
            painter = painterResource(id = images[currentIndex]),
            contentDescription = captions[currentIndex],
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Text(text = captions[currentIndex], style = MaterialTheme.typography.titleMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    currentIndex = if (currentIndex == 0) images.lastIndex else currentIndex - 1
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20)),
                modifier = Modifier
                    .width(120.dp)
                    .height(60.dp)
            ) {
                Text("Back", color = Color.White)
            }

            Button(
                onClick = {
                    currentIndex = if (currentIndex == images.lastIndex) 0 else currentIndex + 1
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20)),
                modifier = Modifier
                    .width(120.dp)
                    .height(60.dp)
            ) {
                Text("Next", color = Color.White)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Enter image number (1–${images.size})") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(200.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    val num = inputText.toIntOrNull()
                    if (num != null && num in 1..images.size) {
                        currentIndex = num - 1
                    }
                    inputText = ""
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20)),
                modifier = Modifier
                    .width(100.dp)
                    .height(50.dp)
            ) {
                Text("Go", color = Color.White)
            }
        }

        Text(text = "Image ${currentIndex + 1} of ${images.size}")
    }
}

@Preview(showBackground = true)
@Composable
fun SlideShowPreview() {
    SlideShowTheme {
        SlideShowApp()
    }
}
