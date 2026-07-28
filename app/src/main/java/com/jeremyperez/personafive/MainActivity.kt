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

private fun DrawScope.avatarBlackBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(0f, 8.dp.toPx())
        lineTo(size.width - 12.dp.toPx(), 40f)
        lineTo(size.width, size.height - 30.dp.toPx())
        lineTo(18.dp.toPx(), size.height)
        close()
    }
    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

private fun DrawScope.avatarWhiteBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(12.dp.toPx(), 14.dp.toPx())
        lineTo(size.width - 22.dp.toPx(), 8.dp.toPx())
        lineTo(size.width - 10.dp.toPx(), size.height - 18.dp.toPx())
        lineTo(27.dp.toPx(), size.height - 8.dp.toPx())
        close()
    }

    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

private fun DrawScope.avatarColoredBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(20.dp.toPx(), 20.dp.toPx())
        lineTo(size.width - 30.dp.toPx(), 13.dp.toPx())
        lineTo(size.width - 19.dp.toPx(), size.height - 25.dp.toPx())
        lineTo(35.dp.toPx(), size.height - 15.dp.toPx())
        close()
    }
    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

@Composable
fun Greeting() {
    val personaRed = Color(0xFFC41001)
    val avatarPink = Color(0xFFE985A7)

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
                            height = 105.dp
                        )
                        .drawBehind {
                            drawOutline(
                                outline = avatarBlackBox(),
                                color = Color.Black
                            )

//                            drawOutline(
//                                outline = avatarWhiteBox(),
//                                color = Color.White
//                            )
//
//                            drawOutline(
//                                outline = avatarColoredBox(),
//                                color = avatarPink
//                            )
                        }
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
                    text = "Aren't we meeting up today? I'm at the underground mall in Shibuya right now.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    modifier = Modifier
                        .weight(1f)
                        .drawBehind {
                            val outerOutline = outerBox().createOutline(
                                size = size,
                                layoutDirection = layoutDirection,
                                density = this
                            )

                            val innerOutline = innerBox().createOutline(
                                size = size,
                                layoutDirection = layoutDirection,
                                density = this
                            )

                            drawOutline(
                                outline = outerOutline,
                                color = Color.White
                            )

                            drawOutline(
                                outline = innerOutline,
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
