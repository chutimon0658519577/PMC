package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.SeverityLevel
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateText
import com.example.ui.theme.SoftSurfaceVariant
import com.example.ui.theme.TealContainer
import com.example.ui.theme.TealPrimary

@Composable
fun DmDangerTopBar(
  totalScore: Int,
  severity: SeverityLevel,
  onResetClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    color = MaterialTheme.colorScheme.surface,
    shadowElevation = 2.dp,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .statusBarsPadding()
          .padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = stringResource(R.string.app_header_title),
              style = MaterialTheme.typography.titleLarge,
              color = TealPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              color = TealContainer,
              shape = CircleShape,
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Rounded.OfflinePin,
                  contentDescription = stringResource(R.string.cd_offline_icon),
                  tint = TealPrimary,
                  modifier = Modifier.size(13.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "ออฟไลน์",
                  style = MaterialTheme.typography.labelSmall,
                  color = TealPrimary,
                  fontWeight = FontWeight.SemiBold,
                )
              }
            }
          }
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = stringResource(R.string.app_header_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MutedSlateText,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Spacer(modifier = Modifier.width(8.dp))

        IconButton(
          onClick = onResetClick,
          modifier = Modifier.testTag("top_reset_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Refresh,
            contentDescription = stringResource(R.string.cd_reset_icon),
            tint = SlateText,
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // Live score pill bar
      Surface(
        shape = RoundedCornerShape(999.dp),
        color = SoftSurfaceVariant,
        border = BorderStroke(1.dp, BorderOutline),
      ) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = stringResource(R.string.current_score_label),
            style = MaterialTheme.typography.bodySmall,
            color = MutedSlateText,
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = stringResource(R.string.score_unit_format, totalScore),
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = SlateText,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              color = severity.containerColor,
              border = BorderStroke(1.dp, severity.borderColor),
              shape = CircleShape,
            ) {
              Text(
                text = severity.label,
                style = MaterialTheme.typography.labelMedium,
                color = severity.accentColor,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
              )
            }
          }
        }
      }
    }
  }
}
