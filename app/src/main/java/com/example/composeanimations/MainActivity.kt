package com.example.composeanimations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeanimations.animations.ArcRotationAnimation
import com.example.composeanimations.animations.CircleOffsetAnimation
import com.example.composeanimations.animations.ClockLoading
import com.example.composeanimations.animations.HeartAnimation
import com.example.composeanimations.animations.PacmanAnimation
import com.example.composeanimations.animations.ProgressAnimation
import com.example.composeanimations.animations.RotateDotAnimation
import com.example.composeanimations.animations.RotateTwoDotsAnimation
import com.example.composeanimations.animations.RotatingCircle
import com.example.composeanimations.animations.RotatingSquare
import com.example.composeanimations.animations.SquareFillLoaderAnimation
import com.example.composeanimations.animations.StepperAnimation
import com.example.composeanimations.animations.ThreeBounceAnimation
import com.example.composeanimations.animations.TwinCircleAnimation
import com.example.composeanimations.animations.WavesAnimation
import com.example.composeanimations.ui.theme.ComposeAnimationsTheme
import com.example.composeanimations.ui.theme.Purple80

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeAnimationsTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize(),
                    color = Purple80
                ) {
                    Animations()
                }

            }
        }
    }

    @Composable
    fun Animations() {
        LazyColumn(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { ArcRotationAnimation() }
            item { CircleOffsetAnimation() }
            item { ClockLoading() }
            item { HeartAnimation() }
            item { PacmanAnimation() }
            item { ProgressAnimation() }
            item { RotateDotAnimation() }
            item { RotateTwoDotsAnimation() }
            item { RotatingCircle() }
            item { RotatingSquare() }
            item { SquareFillLoaderAnimation() }
            item { StepperAnimation(modifier = Modifier) }
            item { ThreeBounceAnimation() }
            item { TwinCircleAnimation() }
            item { WavesAnimation() }
        }
    }
}