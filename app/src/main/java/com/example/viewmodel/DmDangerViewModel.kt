package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DmDangerCatalog
import com.example.model.DmDangerUiState
import com.example.model.EvaluationStep
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DmDangerViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(DmDangerUiState())
  val uiState: StateFlow<DmDangerUiState> = _uiState.asStateFlow()

  private var spinJob: Job? = null

  fun toggleInitialSymptom(optionId: String) {
    _uiState.update { state ->
      val updated =
        if (optionId in state.selectedInitialIds) {
          state.selectedInitialIds - optionId
        } else {
          state.selectedInitialIds + optionId
        }
      state.copy(selectedInitialIds = updated)
    }
  }

  fun selectNoSymptomsAndSummarize() {
    spinJob?.cancel()
    val emptyChecked = emptySet<String>()
    _uiState.update { state ->
      state.copy(
        currentStep = EvaluationStep.FINAL_SUMMARY,
        selectedInitialIds = emptySet(),
        checkedSymptomIds = emptyChecked,
        matchedGroupIds = emptySet(),
        activeGroupId = null,
        isSpinning = false,
        evaluationResult = DmDangerCatalog.calculateEvaluation(emptyChecked),
      )
    }
  }

  fun evaluateAndSpinWheel() {
    spinJob?.cancel()

    val currentSelected = _uiState.value.selectedInitialIds
    val matchedGroups = linkedSetOf<Int>()
    val autoChecked = linkedSetOf<String>()
    var primaryGroupId = 1
    var firstAssigned = false

    DmDangerCatalog.initialSymptoms.forEach { option ->
      if (option.id in currentSelected) {
        matchedGroups.addAll(option.targetGroupIds)
        autoChecked.addAll(option.autoCheckSymptomIds)
        if (!firstAssigned && option.targetGroupIds.isNotEmpty()) {
          primaryGroupId = option.targetGroupIds.first()
          firstAssigned = true
        }
      }
    }

    val sliceIndex =
      DmDangerCatalog.diseaseGroups.indexOfFirst { it.id == primaryGroupId }.coerceAtLeast(0)
    val sliceCenterOffset = sliceIndex * 72f + 36f
    val desiredModulo = 360f - sliceCenterOffset

    val currentRot = _uiState.value.wheelRotationDegrees
    val baseTurns = ((currentRot / 360f).toInt() + 3) * 360f
    val targetRotation = baseTurns + desiredModulo

    _uiState.update { state ->
      state.copy(
        currentStep = EvaluationStep.WHEEL_ASSESSMENT,
        matchedGroupIds = matchedGroups,
        checkedSymptomIds = autoChecked,
        activeGroupId = null,
        wheelRotationDegrees = targetRotation,
        isSpinning = true,
        evaluationResult = DmDangerCatalog.calculateEvaluation(autoChecked),
      )
    }

    spinJob =
      viewModelScope.launch {
        delay(1900L)
        _uiState.update { state ->
          state.copy(
            isSpinning = false,
            activeGroupId = state.activeGroupId ?: primaryGroupId,
          )
        }
      }
  }

  fun selectDiseaseGroup(groupId: Int) {
    _uiState.update { state -> state.copy(activeGroupId = groupId) }
  }

  fun toggleSymptom(symptomId: String) {
    _uiState.update { state ->
      val updated =
        if (symptomId in state.checkedSymptomIds) {
          state.checkedSymptomIds - symptomId
        } else {
          state.checkedSymptomIds + symptomId
        }
      state.copy(
        checkedSymptomIds = updated,
        evaluationResult = DmDangerCatalog.calculateEvaluation(updated),
      )
    }
  }

  fun goToSummary() {
    spinJob?.cancel()
    _uiState.update { state ->
      state.copy(
        isSpinning = false,
        currentStep = EvaluationStep.FINAL_SUMMARY,
      )
    }
  }

  fun goToStep(step: EvaluationStep) {
    spinJob?.cancel()
    _uiState.update { state ->
      state.copy(
        isSpinning = false,
        currentStep = step,
      )
    }
  }

  fun navigateBack() {
    when (_uiState.value.currentStep) {
      EvaluationStep.FINAL_SUMMARY -> goToStep(EvaluationStep.WHEEL_ASSESSMENT)
      EvaluationStep.WHEEL_ASSESSMENT -> goToStep(EvaluationStep.INITIAL_SYMPTOMS)
      EvaluationStep.INITIAL_SYMPTOMS -> Unit
    }
  }

  fun resetAll() {
    spinJob?.cancel()
    _uiState.value = DmDangerUiState()
  }
}
