package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.model.DiseaseGroup
import com.example.model.SeverityLevel
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateText
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.min
import kotlin.math.sin

@Composable
fun DmWheelCanvas(
  groups: List<DiseaseGroup>,
  matchedGroupIds: Set<Int>,
  activeGroupId: Int?,
  targetRotationDegrees: Float,
  totalScore: Int,
  severity: SeverityLevel,
  onSelectGroup: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val animatedRotation by
    animateFloatAsState(
      targetValue = targetRotationDegrees,
      animationSpec = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
      label = "wheel_spin",
    )

  val currentRotation by rememberUpdatedState(animatedRotation)
  val currentGroups by rememberUpdatedState(groups)

  val context = LocalContext.current
  val density = LocalDensity.current
  val promptTypeface =
    remember(context) {
      ResourcesCompat.getFont(context, R.font.prompt) ?: Typeface.DEFAULT
    }

  val titlePaint =
    remember(promptTypeface, density) {
      Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = SlateText.toArgb()
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(promptTypeface, Typeface.BOLD)
        textSize = with(density) { 14.sp.toPx() }
      }
    }

  val subtitlePaint =
    remember(promptTypeface, density) {
      Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = SlateText.toArgb()
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(promptTypeface, Typeface.NORMAL)
        textSize = with(density) { 10.5.sp.toPx() }
      }
    }

  val wheelContentDesc = stringResource(R.string.cd_wheel_pointer)

  BoxWithConstraints(
    modifier = modifier.padding(top = 12.dp),
    contentAlignment = Alignment.Center,
  ) {
    val diameter = min(maxWidth.value, 350f).dp
    val hubSize = diameter * 0.33f

    Box(
      modifier = Modifier.size(diameter),
      contentAlignment = Alignment.Center,
    ) {
      Canvas(
        modifier =
          Modifier.fillMaxSize()
            .testTag("dm_wheel_canvas")
            .semantics { contentDescription = wheelContentDesc }
            .pointerInput(Unit) {
              detectTapGestures { offset ->
                val cx = size.width / 2f
                val cy = size.height / 2f
                val maxR = min(cx, cy) * 0.94f
                val minR = maxR * 0.34f
                val dx = offset.x - cx
                val dy = offset.y - cy
                val dist = hypot(dx, dy)
                if (dist in minR..maxR && currentGroups.isNotEmpty()) {
                  val sliceSweep = 360f / currentGroups.size
                  val tapAngle = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat()
                  val relative = ((tapAngle - (-90f + currentRotation)) % 360f + 360f) % 360f
                  val index = (relative / sliceSweep).toInt().coerceIn(0, currentGroups.lastIndex)
                  onSelectGroup(currentGroups[index].id)
                }
              }
            },
      ) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val rOuter = min(cx, cy) * 0.94f
        val rInner = rOuter * 0.35f
        val sliceSweep = 360f / groups.size

        val outerRect = Rect(cx - rOuter, cy - rOuter, cx + rOuter, cy + rOuter)
        val innerRect = Rect(cx - rInner, cy - rInner, cx + rInner, cy + rInner)

        // Subtle base halo
        drawCircle(
          color = Color(0x140F172A),
          radius = rOuter + 4.dp.toPx(),
          center = Offset(cx, cy),
        )

        groups.forEachIndexed { index, group ->
          val startDeg = -90f + index * sliceSweep + animatedRotation
          val endDeg = startDeg + sliceSweep
          val midDeg = startDeg + sliceSweep / 2f

          val isMatched = matchedGroupIds.isEmpty() || group.id in matchedGroupIds
          val isSelected = group.id == activeGroupId

          val fillColor =
            if (isMatched) {
              group.sliceColor
            } else {
              lerp(group.sliceColor, Color(0xFFCBD5E1), 0.65f).copy(alpha = 0.55f)
            }

          val slicePath =
            Path().apply {
              val startRad = startDeg * (PI / 180.0)
              val endRad = endDeg * (PI / 180.0)
              moveTo(
                cx + (rOuter * cos(startRad)).toFloat(),
                cy + (rOuter * sin(startRad)).toFloat(),
              )
              arcTo(outerRect, startDeg, sliceSweep, forceMoveTo = false)
              lineTo(
                cx + (rInner * cos(endRad)).toFloat(),
                cy + (rInner * sin(endRad)).toFloat(),
              )
              arcTo(innerRect, endDeg, -sliceSweep, forceMoveTo = false)
              close()
            }

          drawPath(path = slicePath, color = fillColor)
          drawPath(
            path = slicePath,
            color = if (isSelected) SlateText else Color.White,
            style = Stroke(width = if (isSelected) 3.5.dp.toPx() else 2.5.dp.toPx()),
          )

          // Upright Thai labels positioned inside each rotated slice
          val labelR = (rInner + rOuter) / 2f + 2.dp.toPx()
          val midRad = midDeg * (PI / 180.0)
          val lx = cx + (labelR * cos(midRad)).toFloat()
          val ly = cy + (labelR * sin(midRad)).toFloat()

          titlePaint.alpha = if (isMatched) 255 else 155
          subtitlePaint.alpha = if (isMatched) 245 else 145

          drawIntoCanvas { canvas ->
            canvas.nativeCanvas.drawText(
              "กรอบ ${group.id}",
              lx,
              ly - 8.dp.toPx(),
              titlePaint,
            )
            val lines = group.wheelLabel.split("\n")
            lines.forEachIndexed { lineIdx, line ->
              canvas.nativeCanvas.drawText(
                line,
                lx,
                ly + (7.dp.toPx() + lineIdx * 12.5.dp.toPx()),
                subtitlePaint,
              )
            }
          }
        }
      }

      // Center Hub showing live score and severity
      Surface(
        modifier =
          Modifier.size(hubSize)
            .border(width = 3.dp, color = BorderOutline, shape = CircleShape),
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 6.dp,
      ) {
        Column(
          modifier = Modifier.fillMaxSize().padding(4.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center,
        ) {
          Text(
            text = stringResource(R.string.wheel_center_score_label),
            style = MaterialTheme.typography.labelSmall,
            color = MutedSlateText,
          )
          Text(
            text = totalScore.toString(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = SlateText,
          )
          Box(
            modifier =
              Modifier.background(
                  color = severity.containerColor,
                  shape = CircleShape,
                )
                .padding(horizontal = 8.dp, vertical = 2.dp),
          ) {
            Text(
              text = severity.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = severity.accentColor,
            )
          }
        }
      }

      // Top pointer triangle
      Canvas(
        modifier =
          Modifier.align(Alignment.TopCenter)
            .offset(y = (-6).dp)
            .size(width = 24.dp, height = 20.dp),
      ) {
        val pointerPath =
          Path().apply {
            moveTo(0f, 0f)
            lineTo(size.width, 0f)
            lineTo(size.width / 2f, size.height)
            close()
          }
        drawPath(path = pointerPath, color = SlateText)
        drawPath(
          path = pointerPath,
          color = Color.White,
          style = Stroke(width = 1.5.dp.toPx()),
        )
      }
    }
  }
}
