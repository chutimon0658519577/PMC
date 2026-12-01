package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.EvaluationStep
import com.example.ui.components.DmDangerTopBar
import com.example.ui.screens.FinalSummaryScreen
import com.example.ui.screens.InitialSymptomsScreen
import com.example.ui.screens.WheelAssessmentScreen
import com.example.ui.theme.DmDangerTheme
import com.example.viewmodel.DmDangerViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      DmDangerTheme {
        DmDangerApp()
      }
    }
  }
}

@Composable
fun DmDangerApp(viewModel: DmDangerViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    contentWindowInsets = WindowInsets.safeDrawing,
    topBar = {
      DmDangerTopBar(
        totalScore = uiState.evaluationResult.totalScore,
        severity = uiState.evaluationResult.severity,
        onResetClick = viewModel::resetAll,
      )
    },
  ) { innerPadding ->
    AnimatedContent(
      targetState = uiState.currentStep,
      transitionSpec = { fadeIn() togetherWith fadeOut() },
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      label = "evaluation_step_transition",
    ) { step ->
      when (step) {
        EvaluationStep.INITIAL_SYMPTOMS -> {
          InitialSymptomsScreen(
            selectedInitialIds = uiState.selectedInitialIds,
            onToggleInitialSymptom = viewModel::toggleInitialSymptom,
            onNoSymptomsClick = viewModel::selectNoSymptomsAndSummarize,
            onSpinWheelClick = viewModel::evaluateAndSpinWheel,
          )
        }
        EvaluationStep.WHEEL_ASSESSMENT -> {
          WheelAssessmentScreen(
            uiState = uiState,
            onSelectGroup = viewModel::selectDiseaseGroup,
            onToggleSymptom = viewModel::toggleSymptom,
            onBackToStep1 = { viewModel.goToStep(EvaluationStep.INITIAL_SYMPTOMS) },
            onGoSummary = viewModel::goToSummary,
          )
        }
        EvaluationStep.FINAL_SUMMARY -> {
          FinalSummaryScreen(
            uiState = uiState,
            onBackToWheel = { viewModel.goToStep(EvaluationStep.WHEEL_ASSESSMENT) },
            onRestartCase = viewModel::resetAll,
          )
        }
      }
    }
  }
}
