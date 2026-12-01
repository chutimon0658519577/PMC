package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.SeverityGreen
import com.example.ui.theme.SeverityGreenBg
import com.example.ui.theme.SeverityGreenBorder
import com.example.ui.theme.SeverityOrange
import com.example.ui.theme.SeverityOrangeBg
import com.example.ui.theme.SeverityOrangeBorder
import com.example.ui.theme.SeverityRed
import com.example.ui.theme.SeverityRedBg
import com.example.ui.theme.SeverityRedBorder
import com.example.ui.theme.SeverityYellow
import com.example.ui.theme.SeverityYellowBg
import com.example.ui.theme.SeverityYellowBorder

enum class EvaluationStep {
  INITIAL_SYMPTOMS,
  WHEEL_ASSESSMENT,
  FINAL_SUMMARY,
}

enum class SeverityLevel(
  val label: String,
  val scoreRange: String,
  val accentColor: Color,
  val containerColor: Color,
  val borderColor: Color,
) {
  GREEN(
    label = "Green",
    scoreRange = "0 คะแนน",
    accentColor = SeverityGreen,
    containerColor = SeverityGreenBg,
    borderColor = SeverityGreenBorder,
  ),
  YELLOW(
    label = "Yellow",
    scoreRange = "1–2 คะแนน",
    accentColor = SeverityYellow,
    containerColor = SeverityYellowBg,
    borderColor = SeverityYellowBorder,
  ),
  ORANGE(
    label = "Orange",
    scoreRange = "3–4 คะแนน",
    accentColor = SeverityOrange,
    containerColor = SeverityOrangeBg,
    borderColor = SeverityOrangeBorder,
  ),
  RED(
    label = "Red",
    scoreRange = "≥ 5 คะแนน",
    accentColor = SeverityRed,
    containerColor = SeverityRedBg,
    borderColor = SeverityRedBorder,
  ),
}

data class SymptomItem(
  val id: String,
  val text: String,
  val score: Int,
  val isCritical: Boolean = false,
  val crossTag: String? = null,
)

data class DiseaseGroup(
  val id: Int,
  val shortName: String,
  val wheelLabel: String,
  val title: String,
  val description: String,
  val sliceColor: Color,
  val basicSymptoms: List<SymptomItem>,
  val criticalSymptoms: List<SymptomItem>,
  val note: String?,
  val immediateCare: String,
  val longTermCare: String,
)

data class InitialSymptomOption(
  val id: String,
  val label: String,
  val hint: String,
  val targetGroupIds: List<Int>,
  val autoCheckSymptomIds: List<String>,
)

data class SelectedSymptomDetail(
  val groupId: Int,
  val groupTitle: String,
  val isCritical: Boolean,
  val text: String,
  val score: Int,
)

data class EvaluationResult(
  val totalScore: Int,
  val severity: SeverityLevel,
  val headline: String,
  val action: String,
  val doctorAdvice: String,
  val selectedDetails: List<SelectedSymptomDetail>,
  val activeGroupIds: Set<Int>,
)

data class DmDangerUiState(
  val currentStep: EvaluationStep = EvaluationStep.INITIAL_SYMPTOMS,
  val selectedInitialIds: Set<String> = emptySet(),
  val checkedSymptomIds: Set<String> = emptySet(),
  val matchedGroupIds: Set<Int> = emptySet(),
  val activeGroupId: Int? = null,
  val wheelRotationDegrees: Float = 0f,
  val isSpinning: Boolean = false,
  val evaluationResult: EvaluationResult = EvaluationResult(
    totalScore = 0,
    severity = SeverityLevel.GREEN,
    headline = "0 คะแนน (Green) — ไม่พบอาการเตือนจากรายการ",
    action = "ให้ความรู้เรื่องการสังเกตอาการและดูแลตนเองตามปกติ",
    doctorAdvice =
      "ยังไม่จำเป็นต้องพบแพทย์เร่งด่วน สามารถดูแลตนเองที่บ้านและไปตรวจตามนัดปกติ แต่หากมีอาการผิดปกติเกิดขึ้นใหม่ให้รีบประเมินซ้ำทันที",
    selectedDetails = emptyList(),
    activeGroupIds = emptySet(),
  ),
)
