package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DmDangerCatalog
import com.example.model.InitialSymptomOption
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.OnTealContainer
import com.example.ui.theme.SlateText
import com.example.ui.theme.TealContainer
import com.example.ui.theme.TealPrimary

@Composable
fun InitialSymptomsScreen(
  selectedInitialIds: Set<String>,
  onToggleInitialSymptom: (String) -> Unit,
  onNoSymptomsClick: () -> Unit,
  onSpinWheelClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(scrollState)
        .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Surface(
      modifier = Modifier.fillMaxWidth().widthIn(max = 880.dp),
      shape = MaterialTheme.shapes.large,
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, BorderOutline),
      shadowElevation = 2.dp,
    ) {
      Column(modifier = Modifier.padding(20.dp)) {
        Surface(
          color = TealContainer,
          shape = CircleShape,
        ) {
          Text(
            text = stringResource(R.string.step_1_tag),
            style = MaterialTheme.typography.labelMedium,
            color = TealPrimary,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
          text = stringResource(R.string.step_1_title),
          style = MaterialTheme.typography.headlineMedium,
          color = SlateText,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = stringResource(R.string.step_1_desc),
          style = MaterialTheme.typography.bodyMedium,
          color = MutedSlateText,
        )

        Spacer(modifier = Modifier.height(18.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val columns = if (maxWidth >= 600.dp) 2 else 1
          val options = DmDangerCatalog.initialSymptoms
          val rows = options.chunked(columns)

          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            rows.forEach { rowItems ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                rowItems.forEach { option ->
                  InitialSymptomCard(
                    option = option,
                    selected = option.id in selectedInitialIds,
                    onClick = { onToggleInitialSymptom(option.id) },
                    modifier = Modifier.weight(1f),
                  )
                }
                if (rowItems.size < columns) {
                  Spacer(modifier = Modifier.weight(1f))
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(22.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val wideActions = maxWidth >= 520.dp
          if (wideActions) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End),
            ) {
              OutlinedButton(
                onClick = onNoSymptomsClick,
                modifier = Modifier.heightIn(min = 48.dp).testTag("no_symptom_button"),
                shape = RoundedCornerShape(12.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.CheckCircle,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = stringResource(R.string.btn_no_symptom))
              }
              Button(
                onClick = onSpinWheelClick,
                modifier = Modifier.heightIn(min = 48.dp).testTag("spin_wheel_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
              ) {
                Text(text = stringResource(R.string.btn_spin_wheel))
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
              }
            }
          } else {
            Column(
              modifier = Modifier.fillMaxWidth(),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Button(
                onClick = onSpinWheelClick,
                modifier =
                  Modifier.fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("spin_wheel_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
              ) {
                Text(text = stringResource(R.string.btn_spin_wheel))
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
              }
              OutlinedButton(
                onClick = onNoSymptomsClick,
                modifier =
                  Modifier.fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("no_symptom_button"),
                shape = RoundedCornerShape(12.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.CheckCircle,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = stringResource(R.string.btn_no_symptom))
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun InitialSymptomCard(
  option: InitialSymptomOption,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val bgColor = if (selected) Color(0xFFF0FDFA) else Color.White
  val borderColor = if (selected) TealPrimary else BorderOutline
  val borderWidth = if (selected) 2.dp else 1.dp

  Surface(
    modifier =
      modifier
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick)
        .testTag("init_card_${option.id}"),
    shape = RoundedCornerShape(14.dp),
    color = bgColor,
    border = BorderStroke(borderWidth, borderColor),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Checkbox(
        checked = selected,
        onCheckedChange = null,
        colors =
          CheckboxDefaults.colors(
            checkedColor = TealPrimary,
            uncheckedColor = MutedSlateText,
          ),
        modifier = Modifier.padding(top = 2.dp),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Column {
        Text(
          text = option.label,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
          color = if (selected) OnTealContainer else SlateText,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = option.hint,
          style = MaterialTheme.typography.bodySmall,
          color = MutedSlateText,
        )
      }
    }
  }
}
