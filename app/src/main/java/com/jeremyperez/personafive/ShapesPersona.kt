package com.jeremyperez.personafive

import androidx.compose.foundation.shape.GenericShape
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Density

/// MARK: Message Shape

fun DrawScope.messageOuterBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(12f.dp.toPx(), 4f.dp.toPx()) // top left
        lineTo(size.width, 4f)
        lineTo(size.width - 23f.dp.toPx(), size.height)
        lineTo(0f, size.height - 8f.dp.toPx()) // bottom left
        close()
    }

    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

fun DrawScope.messageInnerBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(23f.dp.toPx(), 7.7f.dp.toPx())
        lineTo(size.width - 13f.dp.toPx(), 3.7f.dp.toPx())
        lineTo(size.width - 25.7f.dp.toPx(), size.height - 4.6f.dp.toPx())
        lineTo(9.4f.dp.toPx(), size.height - 12f.dp.toPx())
        close()
    }

    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

/// MARK: Avatar Shape

fun DrawScope.avatarBlackBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(-30f, 8.dp.toPx()) // top left
        lineTo(size.width - 12.dp.toPx(), 40f)
        lineTo(size.width, size.height - 20.dp.toPx())
        lineTo(18.dp.toPx(), size.height) // bottom left
        close()
    }

    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

fun DrawScope.avatarWhiteBox(): Outline {
    val shape: Shape = GenericShape { size, _ ->
        moveTo(3f.dp.toPx(), 18.dp.toPx()) // top left
        lineTo(size.width - 18.dp.toPx(), 55f) // top right
        lineTo(size.width - 15, size.height - 28.dp.toPx())
        lineTo(25.dp.toPx(), size.height - 15) // bottom left
        close()
    }

    return shape.createOutline(
        size = size,
        layoutDirection = layoutDirection,
        density = this
    )
}

fun DrawScope.avatarColoredBox(): Outline {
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

fun Density.avatarClipBox(): Shape = GenericShape { size, _ ->
    moveTo(0f, 0f) // coin supérieur gauche
    lineTo(size.width, 0f) // coin supérieur droit
    lineTo(size.width, size.height - 29.dp.toPx()) // bas droit remonté
    lineTo(33.dp.toPx(), size.height - 14.dp.toPx()) // bas gauche incliné
    lineTo(0f, size.height - 8.dp.toPx())
    close()
}