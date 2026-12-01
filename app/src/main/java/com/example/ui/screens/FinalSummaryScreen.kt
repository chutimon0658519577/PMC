package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DmDangerCatalog
import com.example.model.DmDangerUiState
import com.example.model.SeverityLevel
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.CriticalAccent
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateText
import com.example.ui.theme.SoftSurfaceVariant
import com.example.ui.theme.TealContainer
import com.example.ui.theme.TealPrimary

@Composable
fun FinalSummaryScreen(
  uiState: DmDangerUiState,
  onBackToWheel: () -> Unit,
  onRestartCase: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBackToWheel)

  val result = uiState.evaluationResult
  val severity = result.severity
  val scrollState = rememberScrollState()

  val targetGroups =
    if (result.activeGroupIds.isNotEmpty()) {
      result.activeGroupIds.mapNotNull { DmDangerCatalog.findGroup(it) }
    } else {
      listOfNotNull(DmDangerCatalog.findGroup(uiState.activeGroupId ?: 2))
    }

  val immediateAdvice =
    targetGroups.joinToString("\n\n") { "• [${it.shortName}] ${it.immediateCare}" }
  val longTermAdvice =
    targetGroups.joinToString("\n\n") { "• [${it.shortName}] ${it.longTermCare}" }

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(scrollState)
        .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Surface(
      modifier = Modifier.fillMaxWidth().widthIn(max = 980.dp),
      shape = MaterialTheme.shapes.large,
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, BorderOutline),
      shadowElevation = 2.dp,
    ) {
      Column(modifier = Modifier.padding(20.dp)) {
        Surface(color = TealContainer, shape = CircleShape) {
          Text(
            text = stringResource(R.string.step_3_tag),
            style = MaterialTheme.typography.labelMedium,
            color = TealPrimary,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
          )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = stringResource(R.string.step_3_title),
          style = MaterialTheme.typography.headlineMedium,
          color = SlateText,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Severity Hero Card
        Surface(
          modifier = Modifier.fillMaxWidth().testTag("final_severity_card"),
          shape = MaterialTheme.shapes.medium,
          color = severity.containerColor,
          border = BorderStroke(1.5.dp, severity.borderColor),
        ) {
          Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Surface(
              modifier = Modifier.size(80.dp),
              shape = CircleShape,
              color = Color.White,
              shadowElevation = 3.dp,
            ) {
              Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
              ) {
                Text(
                  text = result.totalScore.toString(),
                  style = MaterialTheme.typography.headlineMedium,
                  fontWeight = FontWeight.Bold,
                  color = SlateText,
                )
                Text(
                  text = "คะแนน",
                  style = MaterialTheme.typography.labelSmall,
                  color = MutedSlateText,
                )
              }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
              Surface(color = Color.White, shape = CircleShape) {
                Text(
                  text = severity.label,
                  style = MaterialTheme.typography.labelLarge,
                  color = severity.accentColor,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 3.dp),
                )
              }
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = result.headline,
                style = MaterialTheme.typography.titleMedium,
                color = SlateText,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = stringResource(R.string.action_prefix, result.action),
                style = MaterialTheme.typography.bodyMedium,
                color = SlateText,
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 4-Level Severity Scale Bar
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val columns = if (maxWidth >= 520.dp) 4 else 2
          val rows = SeverityLevel.entries.chunked(columns)
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            rows.forEach { rowItems ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                rowItems.forEach { level ->
                  val isCurrent = level == severity
                  Surface(
                    modifier =
                      Modifier.weight(1f).alpha(if (isCurrent) 1f else 0.45f),
                    shape = RoundedCornerShape(10.dp),
                    color = level.containerColor,
                    border =
                      BorderStroke(
                        width = if (isCurrent) 2.dp else 1.dp,
                        color = if (isCurrent) SlateText else level.borderColor,
                      ),
                  ) {
                    Column(
                      modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                      horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                      Text(
                        text = level.scoreRange,
                        style = MaterialTheme.typography.labelLarge,
                        color = level.accentColor,
                        textAlign = TextAlign.Center,
                      )
                      Text(
                        text = level.label,
                        style = MaterialTheme.typography.bodySmall,
                        color = level.accentColor,
                        fontWeight = FontWeight.Medium,
                      )
                    }
                  }
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // 3-Stage Care Advice Cards
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val wideAdvice = maxWidth >= 760.dp
          if (wideAdvice) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              AdviceCard(
                icon = Icons.Rounded.LocalHospital,
                title = stringResource(R.string.advice_doctor_title),
                body = result.doctorAdvice,
                modifier = Modifier.weight(1f),
              )
              AdviceCard(
                icon = Icons.Rounded.MedicalServices,
                title = stringResource(R.string.advice_immediate_title),
                body = immediateAdvice,
                modifier = Modifier.weight(1f),
              )
              AdviceCard(
                icon = Icons.Rounded.Shield,
                title = stringResource(R.string.advice_longterm_title),
                body = longTermAdvice,
                modifier = Modifier.weight(1f),
              )
            }
          } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
              AdviceCard(
                icon = Icons.Rounded.LocalHospital,
                title = stringResource(R.string.advice_doctor_title),
                body = result.doctorAdvice,
                modifier = Modifier.fillMaxWidth(),
              )
              AdviceCard(
                icon = Icons.Rounded.MedicalServices,
                title = stringResource(R.string.advice_immediate_title),
                body = immediateAdvice,
                modifier = Modifier.fillMaxWidth(),
              )
              AdviceCard(
                icon = Icons.Rounded.Shield,
                title = stringResource(R.string.advice_longterm_title),
                body = longTermAdvice,
                modifier = Modifier.fillMaxWidth(),
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Summary Breakdown List
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = MaterialTheme.shapes.medium,
          color = SoftSurfaceVariant,
          border = BorderStroke(1.dp, BorderOutline),
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = stringResource(R.string.summary_breakdown_title),
              style = MaterialTheme.typography.titleSmall,
              color = SlateText,
            )
            Spacer(modifier = Modifier.height(8.dp))
            if (result.selectedDetails.isEmpty()) {
              Text(
                text = "• ${stringResource(R.string.summary_no_symptoms)}",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedSlateText,
              )
            } else {
              Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                result.selectedDetails.forEach { detail ->
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                  ) {
                    Text(
                      text = "• ${detail.groupTitle}: ${detail.text}",
                      style = MaterialTheme.typography.bodyMedium,
                      color = SlateText,
                      modifier = Modifier.weight(1f),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                      text = stringResource(R.string.score_plus_format, detail.score),
                      style = MaterialTheme.typography.labelLarge,
                      color = if (detail.isCritical) CriticalAccent else TealPrimary,
                    )
                  }
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(
            onClick = onBackToWheel,
            modifier =
              Modifier.weight(1f)
                .heightIn(min = 48.dp)
                .testTag("back_to_wheel_button"),
            shape = RoundedCornerShape(12.dp),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = stringResource(R.string.cd_back_icon),
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = stringResource(R.string.btn_back_wheel))
          }

          Button(
            onClick = onRestartCase,
            modifier =
              Modifier.weight(1f)
                .heightIn(min = 48.dp)
                .testTag("restart_case_button"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
          ) {
            Icon(
              imageVector = Icons.Rounded.Refresh,
              contentDescription = stringResource(R.string.cd_reset_icon),
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = stringResource(R.string.btn_restart_case))
          }
        }
      }
    }
  }
}

@Composable
private fun AdviceCard(
  icon: ImageVector,
  title: String,
  body: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = MaterialTheme.shapes.medium,
    color = SoftSurfaceVariant,
    border = BorderStroke(1.dp, BorderOutline),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = TealPrimary,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          color = TealPrimary,
        )
      }
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = body,
        style = MaterialTheme.typography.bodyMedium,
        color = SlateText,
      )
    }
  }
}
