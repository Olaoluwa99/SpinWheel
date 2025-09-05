package com.lyh.spintest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chargemap.compose.numberpicker.NumberPicker
import com.lyh.spintest.ui.theme.SpinTestTheme
import com.lyh.spintest.util.toColor
import kotlinx.collections.immutable.toPersistentList
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpinTestTheme {
                //595f13
                val colorsMainW = remember {
                    listOf(
                        "4f6d15",
                        "4f7914",
                        "6a8e1a",
                        "779a1c"
                    ).map { it.toColor() }
                }

                val colorsMain = remember {
                    listOf(
                        "779a1c",
//                        "6a8e1a",
//                        "4f7914",
                        "4f6d15",
                        "4f6d15",
                        "4f6d15",
                        "4d6e14"
                    ).map { it.toColor() }
                }

                val items = remember {
                    List(7) { index ->
                        val colors = if (index % 2 == 0) colorsMain else colorsMain

                        SpinWheelItem(
                            colors = colors.toPersistentList()
                        ) {
                            when(index){
                                0 -> Image(
                                    painter = painterResource(R.drawable.item1),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                                1 -> Image(
                                    painter = painterResource(R.drawable.item2),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                                2 -> Image(
                                    painter = painterResource(R.drawable.item3),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                                3 -> Image(
                                    painter = painterResource(R.drawable.item4),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                                4 -> Image(
                                    painter = painterResource(R.drawable.item5),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                                5 -> Image(
                                    painter = painterResource(R.drawable.item6),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                                6 -> Image(
                                    painter = painterResource(R.drawable.item7),
                                    contentDescription = "Image",
                                    modifier = Modifier.size(60.dp)
                                )
                            }
                        }

                    }.toPersistentList()
                }
                var pickerValue by remember { mutableIntStateOf(0) }

                val spinState = rememberSpinWheelState(
                    items = items,
                    backgroundImage = R.drawable.frame,
                    centerImage = R.drawable.spin_wheel_center,
                    indicatorImage = R.drawable.picker,
                    onSpinningFinished = null,
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(40.dp)
                ) {


                    Box(modifier = Modifier) {
                        SpinWheelComponent(spinState)
                    }
                    Spacer(modifier = Modifier.size(20.dp))
                    Button(onClick = {
                        spinState.goto(pickerValue)
                    }) {
                        Text(text = "Goto")
                    }
                    Spacer(modifier = Modifier.size(20.dp))
                    Button(onClick = {
                        spinState.launchInfinite()
                    }
                    ) {
                        Text(text = "Infinite")
                    }
                    Spacer(modifier = Modifier.size(20.dp))
                    Button(onClick = {
                        spinState.stoppingWheel(pickerValue)
                    }) {
                        Text(text = "Stop")
                    }
                    Spacer(modifier = Modifier.size(20.dp))




                    NumberPicker(
                        value = pickerValue,
                        range = items.indices,
                        onValueChange = {
                            pickerValue = it
                        }
                    )
                }

            }
        }
    }
}

fun getDegreeFromSection(items: List<SpinWheelItem>, section: Int): Float {
    val pieDegree = 360f / items.size
    return pieDegree * section.times(-1)
}

fun getDegreeFromSectionWithRandom(items: List<SpinWheelItem>, section: Int): Float {
    val pieDegree = 360f / items.size
    val exactDegree = pieDegree * section.times(-1)

    val pieReduced = pieDegree * 0.9f //to avoid stop near border
    val multiplier = if (Random.nextBoolean()) 1f else -1f //before or after exact degree
    val randomDegrees = Random.nextDouble(0.0, pieReduced / 2.0)
    return exactDegree + (randomDegrees.toFloat() * multiplier)
}