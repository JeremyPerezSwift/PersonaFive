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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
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
    val avatarPink = Color(0xFFE985A7)
    val density = LocalDensity.current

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
            Box(modifier = Modifier.padding(top = 120.dp))

            Row(
                modifier = Modifier.padding(
                    start = 16.dp,
                    end = 16.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val avatarPink = Color(0xFFE985A7)

                Box(
                    modifier = Modifier
                        .size(
                            width = 125.dp,
                            height = 95.dp
                        )
                        .padding(end = 10.dp)
                        .drawBehind {
                            drawOutline(outline = avatarBlackBox(), color = Color.Black)
                            drawOutline(outline = avatarWhiteBox(), color = Color.White)
                        }
                        .clip(density.avatarClipBox())
                ) {
                    Image(
                        painter = painterResource(R.drawable.ann),
                        contentDescription = "Ann",
                        //contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
//                            .padding(
//                                start = 18.dp,
//                                top = 4.dp,
//                                end = 7.dp,
//                                bottom = 8.dp
//                            )
                    )
                }

                Text(
                    text = "Aren't we meeting up today? I'm at the underground mall in Shibuya right now. Aren't we meeting up today? I'm at the underground mall in Shibuya right now.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    modifier = Modifier
                        .weight(1f)
                        .drawBehind {
                            drawOutline(
                                outline = messageOuterBox(),
                                color = Color.White
                            )

                            drawOutline(
                                outline = messageInnerBox(),
                                color = Color.Black
                            )
                        }
                        .padding(
                            start = 36.dp,
                            end = 30.dp,
                            top = 16.dp,
                            bottom = 18.dp
                        )
                )
            }

        }
    }
}
