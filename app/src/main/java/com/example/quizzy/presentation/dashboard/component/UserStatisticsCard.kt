package com.example.quizzy.presentation.dashboard.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quizzy.presentation.theme.customBlue
import com.example.quizzy.presentation.theme.customPink

@Composable
fun UserStatisticsCard(
    modifier: Modifier = Modifier,
    questionsAttempted: Int,
    correctAnswers: Int
) {
    // Progress Bar
    val barProgress = if(questionsAttempted > 0) {
    correctAnswers.toFloat() / questionsAttempted
    } else 0f

    ProgressBar(
        modifier = modifier
            .fillMaxWidth()
            .height(15.dp),
        barProgress = barProgress
    )

    // User Statistics
}

@Composable
private fun ProgressBar(
    modifier: Modifier = Modifier,
    barProgress: Float,
    gradientColors: List<Color> = listOf(customPink, customBlue)
) {
    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraSmall)
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(barProgress)
                .fillMaxHeight()
                .clip(MaterialTheme.shapes.extraSmall)
                .background(Brush.linearGradient(gradientColors))
        )
        Box(
            modifier = Modifier
                .offset(x = (-5).dp)
                .align(Alignment.CenterEnd)
                .size(7.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(gradientColors))
        )
    }
}

@Composable
private fun UserStatistics(
    modifier: Modifier = Modifier
) {

}

@Preview
@Composable
fun UserStatisticsCardPreview() {
    UserStatisticsCard(
        questionsAttempted = 10,
        correctAnswers = 7
    )
}