package com.example

import com.example.data.DmDangerCatalog
import com.example.model.EvaluationStep
import com.example.model.SeverityLevel
import com.example.viewmodel.DmDangerViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DmDangerUnitTest {

  private val testDispatcher = StandardTestDispatcher()

  @Before
  fun setup() {
    Dispatchers.setMain(testDispatcher)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun `scoring thresholds match Green Yellow Orange Red rules`() {
    val green = DmDangerCatalog.calculateEvaluation(emptySet())
    assertEquals(0, green.totalScore)
    assertEquals(SeverityLevel.GREEN, green.severity)

    val yellow = DmDangerCatalog.calculateEvaluation(setOf("g2_b1", "g2_b2"))
    assertEquals(2, yellow.totalScore)
    assertEquals(SeverityLevel.YELLOW, yellow.severity)

    val orange = DmDangerCatalog.calculateEvaluation(setOf("g1_c1"))
    assertEquals(3, orange.totalScore)
    assertEquals(SeverityLevel.ORANGE, orange.severity)

    val red = DmDangerCatalog.calculateEvaluation(setOf("g1_c1", "g2_c1"))
    assertEquals(5, red.totalScore)
    assertEquals(SeverityLevel.RED, red.severity)
  }

  @Test
  fun `vision initial symptom matches cross groups 4 1 2 and auto-checks blur symptoms`() =
    runTest {
      val vm = DmDangerViewModel()
      vm.toggleInitialSymptom("init_vision")
      vm.evaluateAndSpinWheel()
      advanceUntilIdle()

      val state = vm.uiState.value
      assertEquals(EvaluationStep.WHEEL_ASSESSMENT, state.currentStep)
      assertEquals(setOf(4, 1, 2), state.matchedGroupIds)
      assertEquals(4, state.activeGroupId)
      assertTrue("g4_b1" in state.checkedSymptomIds)
      assertTrue("g1_b2" in state.checkedSymptomIds)
      assertTrue("g2_b4" in state.checkedSymptomIds)
      assertEquals(3, state.evaluationResult.totalScore)
      assertEquals(SeverityLevel.ORANGE, state.evaluationResult.severity)
    }

  @Test
  fun `no symptoms button jumps directly to green summary`() {
    val vm = DmDangerViewModel()
    vm.toggleInitialSymptom("init_thirst")
    vm.selectNoSymptomsAndSummarize()

    val state = vm.uiState.value
    assertEquals(EvaluationStep.FINAL_SUMMARY, state.currentStep)
    assertEquals(0, state.evaluationResult.totalScore)
    assertEquals(SeverityLevel.GREEN, state.evaluationResult.severity)
  }
}
