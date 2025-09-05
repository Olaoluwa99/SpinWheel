package com.lyh.spintest

import android.graphics.BlurMaskFilter
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.lyh.spintest.util.toColor
import kotlinx.collections.immutable.toPersistentList

@Composable
internal fun SpinWheelComponent(spinWheelState: SpinWheelState) {

    Box(
        modifier = Modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .circleShadow(
                        color = Color.LightGray,
                        blurRadius = 12.dp,
                        offsetX = 0.dp,
                        offsetY = 8.dp,
                        spread = 2.dp
                    )
                    .padding(6.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.35f),
                                    Color(0xFFD8AC3C)
                                ),
                                radius = 400f
                            )
                        )
                        .padding(12.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    SpinWheel(
                        modifier = Modifier.graphicsLayer {
                            rotationZ = spinWheelState.rotation.value
                        },
                        items = spinWheelState.items
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .innerCircleShadow()
                    )
                }
            }
        }



        Image(
            modifier = Modifier
                .size(72.dp)
                .aspectRatio(1f),
            painter = painterResource(id = spinWheelState.indicatorImage),
            contentDescription = null
        )
    }
}

fun Modifier.circleShadow(
    color: Color = Color.Black,
    blurRadius: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp,
    spread: Dp = 0.dp
) = this.then(
    Modifier.drawBehind {
        drawIntoCanvas { canvas ->
            val paint = Paint()
            val frameworkPaint = paint.asFrameworkPaint()

            if (blurRadius != 0.dp) {
                frameworkPaint.maskFilter = BlurMaskFilter(
                    blurRadius.toPx(),
                    BlurMaskFilter.Blur.NORMAL
                )
            }

            frameworkPaint.color = color.toArgb()

            // Calculate radius automatically from composable size
            val circleRadius = (size.minDimension / 2f) + spread.toPx()

            canvas.drawCircle(
                center = Offset(
                    x = size.width / 2f + offsetX.toPx(),
                    y = size.height / 2f + offsetY.toPx()
                ),
                radius = circleRadius,
                paint = paint
            )
        }
    }
)

fun Modifier.innerCircleShadow(
    color: Color = Color.DarkGray,
    edgeThickness: Dp = 8.dp
) = this.then(
    Modifier.drawBehind {
        val radius = size.minDimension / 2f
        val thicknessPx = edgeThickness.toPx()

        drawCircle(
            brush = Brush.radialGradient(
                    0f to Color.Transparent,
                    ((radius - thicknessPx) / radius) to Color.Transparent,
                    1f to color.copy(alpha = 0.85f),
                    center = center,
                    radius = radius,
                    tileMode = TileMode.Clamp
                )
            ,
            radius = radius,
            center = center
        )
    }
)

@Composable
internal fun SpinWheelComponentOriginal(spinWheelState: SpinWheelState) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.769f)
    ) {
        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(id = spinWheelState.backgroundImage),
            //contentScale = ContentScale.FillBounds,
            contentDescription = null,
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .aspectRatio(0.769f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(27f))
            Image(
                modifier = Modifier
                    .weight(12f)
                    .aspectRatio(1f),
                painter = painterResource(id = spinWheelState.indicatorImage),
                contentDescription = null
            )
            BoxWithConstraints(
                modifier = Modifier
                    .weight(82f)
                    .aspectRatio(1f)
            ) {
                val imageSize = this.maxHeight.times(0.14f)
                SpinWheel(modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        rotationZ = spinWheelState.rotation.value
                    }, items = spinWheelState.items)
                Image(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(imageSize),
                    painter = painterResource(id = spinWheelState.centerImage),
                    contentDescription = null
                )
            }
            Spacer(modifier = Modifier.weight(9f))
        }
    }
}


/*
@Preview
@Composable
private fun SpinWheelComponentPreview() {
    Box(modifier = Modifier.fillMaxSize()) {

        val colors1 = remember {
            listOf(
                "380048",
                "2B003D",
                "40004A",
                "590058",
                "730067"
            ).map { it.toColor() }
        }

        val colors2 = remember {
            listOf(
                "F9A114",
                "FD7D1B",
                "F9901A",
                "F6A019",
                "EFC017"
            ).map { it.toColor() }
        }

        val items = remember {
            List(6) { index ->
                val colors = if (index % 2 == 0) colors1 else colors2

                SpinWheelItem(
                    colors = colors.toPersistentList()
                ) {
                    Text(text = "$$index")
                }

            }.toPersistentList()
        }

        val state = rememberSpinWheelState(
            items = items,
            backgroundImage = R.drawable.spin_wheel_background,
            centerImage = R.drawable.spin_wheel_center,
            indicatorImage = R.drawable.spin_wheel_tick,
            onSpinningFinished = {},
        )
        SpinWheelComponent(state)
    }
}*/
