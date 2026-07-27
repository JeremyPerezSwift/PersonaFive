package com.jeremyperez.personafive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.jeremyperez.personafive.ui.theme.PersonaFiveTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PersonaFiveTheme {
                Greeting()
            }
        }
    }
}

@Composable
fun Greeting() {
    val personaRed = Color(0xFFC41001)

    fun outerBox(): Shape = GenericShape { size, _ ->
        moveTo(31.7f, 3.1f)
        lineTo(size.width, 0f)
        lineTo(size.width - 23f, size.height)
        lineTo(0f, size.height - 8f)
        close()
    }

    fun Density.outerBox(): Shape = GenericShape { size, _ ->
        moveTo(1.7f.dp.toPx(), 3.1f.dp.toPx())
        lineTo(size.width, 0f)
        lineTo(size.width - 23f.dp.toPx(), size.height)
        lineTo(0f, size.height - 8f.dp.toPx())
        close()
    }

    fun Density.innerBox(): Shape = GenericShape { size, _ ->
        moveTo(33f.dp.toPx(), 7.7f.dp.toPx())
        lineTo(size.width - 13f.dp.toPx(), 3.7f.dp.toPx())
        lineTo(size.width - 25.7f.dp.toPx(), size.height - 4.6f.dp.toPx())
        lineTo(20.4f.dp.toPx(), size.height - 12f.dp.toPx())
        close()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(personaRed)
    ) {
        Image(
            painter = painterResource(R.drawable.bg_splatter),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )

        Column(
            modifier = Modifier
                .padding()
        ) {
            Row() {
                Text(
                    text = "Aren't we meeting up today ? I'm at the underground mall in shibuya right now.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    modifier = Modifier
                        .padding(16.dp)
                        .drawBehind {
                            val outerOutline = outerBox().createOutline(size = size, layoutDirection = layoutDirection, density = this)
                            val innerOutline = innerBox().createOutline(size = size, layoutDirection = layoutDirection, density = this)

                            drawOutline(outline = outerOutline, color = Color.White)

                            drawOutline(outline = innerOutline, color = Color.Black)
                        }
                        .padding(
                            horizontal = 36.dp,
                            vertical = 16.dp
                        )
                )
            }

        }
    }


}
