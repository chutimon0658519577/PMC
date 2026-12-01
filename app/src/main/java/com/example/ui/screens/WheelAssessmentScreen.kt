package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DmDangerCatalog
import com.example.model.DiseaseGroup
import com.example.model.DmDangerUiState
import com.example.model.SymptomItem
import com.example.ui.components.DmWheelCanvas
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.CriticalAccent
import com.example.ui.theme.CriticalBadgeBg
import com.example.ui.theme.CriticalZoneBg
import com.example.ui.theme.CriticalZoneBorder
import com.example.ui.theme.CrossBannerBg
import com.example.ui.theme.CrossBannerBorder
import com.example.ui.theme.CrossBannerText
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.NoteBannerBg
import com.example.ui.theme.NoteBannerBorder
import com.example.ui.theme.NoteBannerText
import com.example.ui.theme.SlateText
import com.example.ui.theme.SoftSurfaceVariant
import com.example.ui.theme.TealContainer
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSecondary

@Composable
fun WheelAssessmentScreen(
  uiState: DmDangerUiState,
  onSelectGroup: (Int) -> Unit,
  onToggleSymptom: (String) -> Unit,
  onBackToStep1: () -> Unit,
  onGoSummary: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBackToStep1)

  val scrollState = rememberScrollState()

  BoxWithConstraints(
    modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(16.dp),
  ) {
    val isWideLayout = maxWidth >= 780.dp

    if (isWideLayout) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.Top,
      ) {
        WheelCard(
          uiState = uiState,
          onSelectGroup = onSelectGroup,
          modifier = Modifier.weight(1f),
        )
        ChecklistCard(
          uiState = uiState,
          onSelectGroup = onSelectGroup,
          onToggleSymptom = onToggleSymptom,
          onBackToStep1 = onBackToStep1,
          onGoSummary = onGoSummary,
          modifier = Modifier.weight(1.15f),
        )
      }
    } else {
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        WheelCard(
          uiState = uiState,
          onSelectGroup = onSelectGroup,
          modifier = Modifier.fillMaxWidth(),
        )
        ChecklistCard(
          uiState = uiState,
          onSelectGroup = onSelectGroup,
          onToggleSymptom = onToggleSymptom,
          onBackToStep1 = onBackToStep1,
          onGoSummary = onGoSummary,
          modifier = Modifier.fillMaxWidth(),
        )
      }
    }
  }
}

@Composable
private fun WheelCard(
  uiState: DmDangerUiState,
  onSelectGroup: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val instructionText =
    when {
      uiState.isSpinning -> stringResource(R.string.wheel_spinning_status)
      uiState.matchedGroupIds.isNotEmpty() -> {
        val groupList =
          uiState.matchedGroupIds.sorted().joinToString(", ") { "กรอบที่ $it" }
        stringResource(R.string.wheel_matched_format, groupList)
      }
      else -> stringResource(R.string.wheel_no_match_status)
    }

  val hasVisionCross = "init_vision" in uiState.selectedInitialIds
  val hasNumbCross = "init_numb" in uiState.selectedInitialIds

  Surface(
    modifier = modifier,
    shape = MaterialTheme.shapes.large,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, BorderOutline),
    shadowElevation = 2.dp,
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(modifier = Modifier.fillMaxWidth()) {
        Surface(color = TealContainer, shape = CircleShape) {
          Text(
            text = stringResource(R.string.step_2_tag),
            style = MaterialTheme.typography.labelMedium,
            color = TealPrimary,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
          )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = stringResource(R.string.step_2_title),
          style = MaterialTheme.typography.titleLarge,
          color = SlateText,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = instructionText,
          style = MaterialTheme.typography.bodySmall,
          color = MutedSlateText,
        )
      }

      Spacer(modifier = Modifier.height(8.dp))

      DmWheelCanvas(
        groups = DmDangerCatalog.diseaseGroups,
        matchedGroupIds = uiState.matchedGroupIds,
        activeGroupId = uiState.activeGroupId,
        targetRotationDegrees = uiState.wheelRotationDegrees,
        totalScore = uiState.evaluationResult.totalScore,
        severity = uiState.evaluationResult.severity,
        onSelectGroup = onSelectGroup,
        modifier = Modifier.fillMaxWidth(),
      )

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        LegendDotItem(
          color = TealSecondary,
          label = stringResource(R.string.legend_matched),
        )
        LegendDotItem(
          color = Color(0xFFCBD5E1),
          label = stringResource(R.string.legend_other),
        )
      }

      AnimatedVisibility(visible = hasVisionCross || hasNumbCross) {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(top = 14.dp),
          color = CrossBannerBg,
          border = BorderStroke(1.dp, CrossBannerBorder),
          shape = MaterialTheme.shapes.small,
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text(
              text = stringResource(R.string.cross_check_title),
              style = MaterialTheme.typography.labelLarge,
              color = CrossBannerText,
            )
            if (hasVisionCross) {
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = stringResource(R.string.cross_check_vision),
                style = MaterialTheme.typography.bodySmall,
                color = CrossBannerText,
              )
            }
            if (hasNumbCross) {
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = stringResource(R.string.cross_check_numb),
                style = MaterialTheme.typography.bodySmall,
                color = CrossBannerText,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun LegendDotItem(color: Color, label: String) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Box(modifier = Modifier.size(10.dp).background(color, CircleShape))
    Spacer(modifier = Modifier.width(6.dp))
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MutedSlateText,
    )
  }
}

@Composable
private fun ChecklistCard(
  uiState: DmDangerUiState,
  onSelectGroup: (Int) -> Unit,
  onToggleSymptom: (String) -> Unit,
  onBackToStep1: () -> Unit,
  onGoSummary: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val activeGroup = uiState.activeGroupId?.let { DmDangerCatalog.findGroup(it) }

  Surface(
    modifier = modifier,
    shape = MaterialTheme.shapes.large,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, BorderOutline),
    shadowElevation = 2.dp,
  ) {
    Column(modifier = Modifier.padding(18.dp)) {
      // Quick group selector chips for effortless one-thumb switching
      Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        DmDangerCatalog.diseaseGroups.forEach { group ->
          val isSelected = group.id == uiState.activeGroupId
          val isMatched = group.id in uiState.matchedGroupIds
          FilterChip(
            selected = isSelected,
            onClick = { onSelectGroup(group.id) },
            label = {
              Text(
                text = if (isMatched) "★ ${group.shortName}" else group.shortName,
                style = MaterialTheme.typography.labelMedium,
              )
            },
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = TealContainer,
                selectedLabelColor = TealPrimary,
              ),
            modifier = Modifier.testTag("group_chip_${group.id}"),
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      if (activeGroup == null) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(vertical = 36.dp, horizontal = 12.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Text(
            text = stringResource(R.string.checklist_placeholder_title),
            style = MaterialTheme.typography.titleMedium,
            color = SlateText,
            textAlign = TextAlign.Center,
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = stringResource(R.string.checklist_placeholder_desc),
            style = MaterialTheme.typography.bodySmall,
            color = MutedSlateText,
            textAlign = TextAlign.Center,
          )
        }
      } else {
        DiseaseGroupBanner(group = activeGroup)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
          text = stringResource(R.string.basic_symptoms_header),
          style = MaterialTheme.typography.titleSmall,
          color = SlateText,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          activeGroup.basicSymptoms.forEach { item ->
            SymptomCheckRow(
              item = item,
              checked = item.id in uiState.checkedSymptomIds,
              onToggle = { onToggleSymptom(item.id) },
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Critical Alert zone
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = CriticalZoneBg,
          border = BorderStroke(1.dp, CriticalZoneBorder),
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Rounded.WarningAmber,
                contentDescription = stringResource(R.string.cd_critical_icon),
                tint = CriticalAccent,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = stringResource(R.string.critical_symptoms_header),
                style = MaterialTheme.typography.titleSmall,
                color = CriticalAccent,
              )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              activeGroup.criticalSymptoms.forEach { item ->
                SymptomCheckRow(
                  item = item,
                  checked = item.id in uiState.checkedSymptomIds,
                  onToggle = { onToggleSymptom(item.id) },
                )
              }
            }
          }
        }

        if (!activeGroup.note.isNullOrBlank()) {
          Spacer(modifier = Modifier.height(14.dp))
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = NoteBannerBg,
            border = BorderStroke(1.dp, NoteBannerBorder),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = NoteBannerText,
                modifier = Modifier.size(18.dp).padding(top = 2.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = activeGroup.note,
                style = MaterialTheme.typography.bodySmall,
                color = NoteBannerText,
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedButton(
          onClick = onBackToStep1,
          modifier =
            Modifier.weight(1f)
              .heightIn(min = 48.dp)
              .testTag("back_to_step1_button"),
          shape = RoundedCornerShape(12.dp),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_icon),
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = stringResource(R.string.btn_back_step1),
            style = MaterialTheme.typography.labelLarge,
          )
        }

        Button(
          onClick = onGoSummary,
          modifier =
            Modifier.weight(1f)
              .heightIn(min = 48.dp)
              .testTag("go_summary_button"),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
        ) {
          Text(
            text = stringResource(R.string.btn_go_summary),
            style = MaterialTheme.typography.labelLarge,
          )
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun DiseaseGroupBanner(group: DiseaseGroup) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = SoftSurfaceVariant,
    border = BorderStroke(1.dp, BorderOutline),
  ) {
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
      Box(
        modifier =
          Modifier.width(6.dp)
            .fillMaxHeight()
            .background(group.sliceColor),
      )
      Column(modifier = Modifier.padding(14.dp)) {
        Text(
          text = stringResource(R.string.group_badge_format, group.id),
          style = MaterialTheme.typography.labelMedium,
          color = TealPrimary,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = group.title,
          style = MaterialTheme.typography.titleMedium,
          color = SlateText,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = group.description,
          style = MaterialTheme.typography.bodySmall,
          color = MutedSlateText,
        )
      }
    }
  }
}

@Composable
private fun SymptomCheckRow(
  item: SymptomItem,
  checked: Boolean,
  onToggle: () -> Unit,
) {
  Surface(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(10.dp))
        .clickable(onClick = onToggle)
        .testTag("symptom_row_${item.id}"),
    shape = RoundedCornerShape(10.dp),
    color = Color.White,
    border = BorderStroke(1.dp, if (checked) TealPrimary else BorderOutline),
  ) {
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .heightIn(min = 48.dp)
          .padding(horizontal = 10.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        modifier = Modifier.weight(1f),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Checkbox(
          checked = checked,
          onCheckedChange = null,
          colors =
            CheckboxDefaults.colors(
              checkedColor = if (item.isCritical) CriticalAccent else TealPrimary,
              uncheckedColor = MutedSlateText,
            ),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = item.text,
          style = MaterialTheme.typography.bodyMedium,
          color = SlateText,
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Surface(
        shape = RoundedCornerShape(6.dp),
        color = if (item.isCritical) CriticalBadgeBg else Color(0xFFE2E8F0),
      ) {
        Text(
          text = stringResource(R.string.score_plus_format, item.score),
          style = MaterialTheme.typography.labelMedium,
          color = if (item.isCritical) CriticalAccent else SlateText,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
        )
      }
    }
  }
}
