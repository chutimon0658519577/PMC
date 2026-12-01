package com.example.data

import com.example.model.DiseaseGroup
import com.example.model.EvaluationResult
import com.example.model.InitialSymptomOption
import com.example.model.SelectedSymptomDetail
import com.example.model.SeverityLevel
import com.example.model.SymptomItem
import com.example.ui.theme.SliceDiabeticFoot
import com.example.ui.theme.SliceHyperglycemia
import com.example.ui.theme.SliceHypoglycemia
import com.example.ui.theme.SliceRetinopathy
import com.example.ui.theme.SliceStrokeNeuro

object DmDangerCatalog {

  val diseaseGroups: List<DiseaseGroup> =
    listOf(
      DiseaseGroup(
        id = 1,
        shortName = "1. หลอดเลือด/ประสาท",
        wheelLabel = "หลอดเลือด/\nประสาท",
        title = "กลุ่มที่ 1: ภาวะแทรกซ้อนหลอดเลือดสมองและระบบประสาท (Stroke / Neuropathy)",
        description = "อาการทางระบบประสาทส่วนกลางและส่วนปลายที่ต้องเฝ้าระวังภาวะหลอดเลือดสมองตีบหรือแตก",
        sliceColor = SliceStrokeNeuro,
        basicSymptoms =
          listOf(
            SymptomItem("g1_b1", "ปวดศีรษะ", 1),
            SymptomItem("g1_b2", "ตามัว / ตาพร่ามัว", 1, crossTag = "blur_vision"),
            SymptomItem("g1_b3", "หูอื้อ / เวียนศีรษะ", 1),
            SymptomItem("g1_b4", "ชาตามปลายมือหรือปลายเท้า", 1, crossTag = "numbness"),
            SymptomItem("g1_b5", "เดินเซ ทรงตัวลำบาก", 1),
          ),
        criticalSymptoms =
          listOf(
            SymptomItem(
              "g1_c1",
              "ปากเบี้ยว แขนขาอ่อนแรงครึ่งซีก พูดไม่ชัดเฉียบพลัน (FAST)",
              3,
              isCritical = true,
            ),
            SymptomItem("g1_c2", "ซึมลง หมดสติ หรือชัก", 3, isCritical = true),
          ),
        note =
          "Stroke เป็นภาวะฉุกเฉินที่มีการใช้คะแนนรวมเพื่อแยกการส่งต่อทันที หากพบอาการ FAST ต้องรีบนำส่งโรงพยาบาลโดยเร็วที่สุด",
        immediateCare =
          "ให้นอนพักในท่าที่ปลอดภัย ตะแคงหน้าหากมีอาการคลื่นไส้อาเจียน งดน้ำและอาหารทางปากเพื่อป้องกันการสำลัก และจดบันทึกเวลาที่เริ่มมีอาการ",
        longTermCare =
          "ควบคุมระดับความดันโลหิต ไขมันในเลือด และระดับน้ำตาลสะสม (HbA1c) ให้อยู่ในเกณฑ์เป้าหมาย รับประทานยาอย่างสม่ำเสมอและงดสูบบุหรี่",
      ),
      DiseaseGroup(
        id = 2,
        shortName = "2. น้ำตาลในเลือดสูง",
        wheelLabel = "น้ำตาล\nในเลือดสูง",
        title = "กลุ่มที่ 2: ภาวะน้ำตาลในเลือดสูงรุนแรง (Hyperglycemia / DKA / HHS)",
        description =
          "เกิดจากระดับน้ำตาลในเลือดสูงมากและร่างกายขาดอินซูลิน จนเกิดภาวะเลือดเป็นกรดหรือเลือดข้นรุนแรง",
        sliceColor = SliceHyperglycemia,
        basicSymptoms =
          listOf(
            SymptomItem("g2_b1", "กระหายน้ำมากผิดปกติ", 1),
            SymptomItem("g2_b2", "ปัสสาวะบ่อย", 1),
            SymptomItem("g2_b3", "อ่อนเพลียเหนื่อยง่ายผิดปกติ", 1),
            SymptomItem("g2_b4", "ตาพร่ามัว", 1, crossTag = "blur_vision"),
            SymptomItem("g2_b5", "คลื่นไส้ / ปวดท้อง", 1),
          ),
        criticalSymptoms =
          listOf(
            SymptomItem("g2_c1", "อาเจียนต่อเนื่อง", 2, isCritical = true),
            SymptomItem("g2_c2", "หายใจเร็วและลึกผิดปกติ (หอบลึก)", 3, isCritical = true),
            SymptomItem("g2_c3", "ซึม สับสน หรือปลุกตื่นยาก", 3, isCritical = true),
          ),
        note =
          "อาการพิเศษเหล่านี้บ่งชี้ถึงภาวะรุนแรงและอาจอันตรายถึงชีวิต เพราะอาจสัมพันธ์กับภาวะ DKA (Diabetic Ketoacidosis) หรือ HHS (Hyperosmolar Hyperglycemic State)",
        immediateCare =
          "หากยังรู้สึกตัวดีและไม่อาเจียน ให้จิบน้ำเปล่าสะอาดบ่อย ๆ เพื่อชดเชยภาวะขาดน้ำ ตรวจระดับน้ำตาลปลายนิ้ว (DTX) และงดออกกำลังกายหนัก",
        longTermCare =
          "ห้ามหยุดฉีดอินซูลินหรือหยุดยาลดน้ำตาลเองแม้ในวันที่ป่วยหรือรับประทานอาหารได้น้อย ควรปรึกษาแพทย์เพื่อปรับขนาดยาตามความเหมาะสม",
      ),
      DiseaseGroup(
        id = 3,
        shortName = "3. น้ำตาลในเลือดต่ำ",
        wheelLabel = "น้ำตาล\nในเลือดต่ำ",
        title = "กลุ่มที่ 3: ภาวะน้ำตาลในเลือดต่ำ (Hypoglycemia)",
        description = "ระดับน้ำตาลในเลือดลดต่ำกว่าเกณฑ์ปกติ ทำให้สมองและร่างกายขาดพลังงานเฉียบพลัน",
        sliceColor = SliceHypoglycemia,
        basicSymptoms =
          listOf(
            SymptomItem("g3_b1", "มือสั่น", 1),
            SymptomItem("g3_b2", "เหงื่อออกมากผิดปกติทั้งที่ไม่ได้ออกกำลังกาย", 1),
            SymptomItem("g3_b3", "ใจสั่น", 1),
            SymptomItem("g3_b4", "หิวมากผิดปกติ", 1),
            SymptomItem("g3_b5", "เวียนศีรษะหรือมึนงง", 1),
          ),
        criticalSymptoms =
          listOf(
            SymptomItem("g3_c1", "สับสนหรือพฤติกรรมเปลี่ยนแปลง", 2, isCritical = true),
            SymptomItem("g3_c2", "ชัก", 3, isCritical = true),
            SymptomItem("g3_c3", "หมดสติ", 3, isCritical = true),
          ),
        note =
          "ข้อควรระวัง: หากผู้ป่วยหมดสติหรือกลืนไม่ปลอดภัย ห้ามป้อนน้ำ อาหาร หรือน้ำหวานทางปากเด็ดขาด เพื่อป้องกันการสำลักเข้าหลอดลม",
        immediateCare =
          "หากรู้สึกตัวดี ให้ใช้หลักกฎ 15-15: ดื่มน้ำหวาน 1/2 แก้ว หรืออมลูกอม 3–4 เม็ด รอ 15 นาทีแล้วประเมินอาการซ้ำ หากดีขึ้นให้รับประทานอาหารมื้อหลักหรืออาหารว่างต่อ",
        longTermCare =
          "รับประทานอาหารให้ตรงเวลาตามมื้อยา พกพาของหวานหรือลูกอมติดตัวเสมอ และเรียนรู้วิธีสังเกตอาการเตือนเบื้องต้นก่อนที่น้ำตาลจะต่ำรุนแรง",
      ),
      DiseaseGroup(
        id = 4,
        shortName = "4. เบาหวานขึ้นตา",
        wheelLabel = "เบาหวาน\nขึ้นตา",
        title = "กลุ่มที่ 4: ภาวะเบาหวานขึ้นจอประสาทตา (Diabetic Retinopathy)",
        description = "ความผิดปกติของหลอดเลือดขนาดเล็กที่จอประสาทตาซึ่งอาจนำไปสู่การสูญเสียการมองเห็น",
        sliceColor = SliceRetinopathy,
        basicSymptoms =
          listOf(
            SymptomItem("g4_b1", "มองภาพไม่ชัด / ตาพร่ามัว", 1, crossTag = "blur_vision"),
            SymptomItem("g4_b2", "เห็นจุดดำหรือหยากไย่ลอยในสายตา", 1),
            SymptomItem("g4_b3", "เห็นภาพบิดเบี้ยวหรือเส้นตรงดูคดงอ", 1),
            SymptomItem("g4_b4", "มองเห็นภาพมืดมัวลง", 1),
            SymptomItem("g4_b5", "มองเห็นสีผิดเพี้ยนหรือความคมชัดลดลง", 1),
          ),
        criticalSymptoms =
          listOf(
            SymptomItem("g4_c1", "สูญเสียการมองเห็นเฉียบพลัน", 3, isCritical = true),
            SymptomItem("g4_c2", "มีเงาดำคล้ายม่านบังสายตาฉับพลัน", 3, isCritical = true),
          ),
        note =
          "ควรตรวจตาอย่างละเอียดโดยจักษุแพทย์อย่างน้อยปีละ 1 ครั้ง แม้จะยังไม่มีอาการผิดปกติ เพื่อตรวจหาความผิดปกติของจอประสาทตาแต่เนิ่น ๆ",
        immediateCare =
          "หลีกเลี่ยงการขับขี่ยานพาหนะหรือทำงานกับเครื่องจักรที่มีความเสี่ยง พักสายตาและรีบนัดหมายพบจักษุแพทย์เพื่อขยายม่านตาตรวจจอประสาทตา",
        longTermCare =
          "เข้ารับการตรวจคัดกรองจอประสาทตาประจำปีอย่างต่อเนื่อง ควบคุมระดับน้ำตาลสะสม (HbA1c) และความดันโลหิตให้คงที่เพื่อชะลอความเสื่อมของหลอดเลือดตา",
      ),
      DiseaseGroup(
        id = 5,
        shortName = "5. แผลที่เท้าเบาหวาน",
        wheelLabel = "แผลที่เท้า\nเบาหวาน",
        title = "กลุ่มที่ 5: ภาวะแผลที่เท้าและปลายประสาทเสื่อม (Diabetic Foot / Neuropathy)",
        description = "ภาวะปลายประสาทเสื่อมและการไหลเวียนเลือดที่เท้าลดลง ทำให้เกิดแผลและติดเชื้อได้ง่าย",
        sliceColor = SliceDiabeticFoot,
        basicSymptoms =
          listOf(
            SymptomItem("g5_b1", "มีแผลที่เท้าหรือปลายนิ้วเท้า", 1),
            SymptomItem("g5_b2", "ผิวหนังแตกแห้งบริเวณส้นเท้าหรือฝ่าเท้า", 1),
            SymptomItem("g5_b3", "มีน้ำ หนอง หรือสารคัดหลั่งออกจากแผล", 1),
            SymptomItem("g5_b4", "เท้าชา หรือรู้สึกสัมผัสลดลง", 1, crossTag = "numbness"),
            SymptomItem("g5_b5", "เท้าเริ่มเปลี่ยนสีหรือมีสีม่วงคล้ำ/แดง", 1),
          ),
        criticalSymptoms =
          listOf(
            SymptomItem(
              "g5_c1",
              "มีแผลหรือรอยแผลที่มีลักษณะติดเชื้อ (ปวด บวม แดง ร้อน)",
              2,
              isCritical = true,
            ),
            SymptomItem("g5_c2", "เท้าบวม แดง ร้อน โดยเฉพาะเมื่อเกิดขึ้นใหม่", 2, isCritical = true),
            SymptomItem("g5_c3", "เท้าดำ สีคล้ำ หรือเย็นผิดปกติ", 3, isCritical = true),
          ),
        note =
          "เท้าชาร่วมกับมีแผลหรือเลือดไหลเวียนไม่ดี ต้องได้รับการประเมินและดูแลแผลอย่างเร่งด่วนเพื่อป้องกันการลุกลาม",
        immediateCare =
          "ล้างทำความสะอาดเท้าด้วยน้ำสะอาดและสบู่อ่อน ๆ ซับให้แห้ง ปิดแผลด้วยผ้าก๊อซสะอาด ห้ามแช่เท้าในน้ำร้อน ห้ามใช้ยาหม่องหรือสมุนไพรพอกแผลเอง",
        longTermCare =
          "ตรวจดูฝ่าเท้าและซอกนิ้วเท้าทุกวัน สวมรองเท้าหุ้มส้นที่พอดีเท้าทั้งในและนอกบ้าน หลีกเลี่ยงการเดินเท้าเปล่า และตัดเล็บเท้าเป็นแนวตรงอย่างระมัดระวัง",
      ),
    )

  val initialSymptoms: List<InitialSymptomOption> =
    listOf(
      InitialSymptomOption(
        id = "init_thirst",
        label = "กระหายน้ำมาก / ปัสสาวะบ่อย / อ่อนเพลีย",
        hint = "เชื่อมโยงกลุ่มภาวะน้ำตาลในเลือดสูง (กรอบที่ 2)",
        targetGroupIds = listOf(2),
        autoCheckSymptomIds = listOf("g2_b1", "g2_b2"),
      ),
      InitialSymptomOption(
        id = "init_hypo",
        label = "มือสั่น / ใจสั่น / เหงื่อแตก / หิวจัด",
        hint = "เชื่อมโยงกลุ่มภาวะน้ำตาลในเลือดต่ำ (กรอบที่ 3)",
        targetGroupIds = listOf(3),
        autoCheckSymptomIds = listOf("g3_b1", "g3_b3"),
      ),
      InitialSymptomOption(
        id = "init_vision",
        label = "ตามัว / ตาพร่ามัว / เห็นจุดดำลอย",
        hint = "อาการร่วมที่ต้องตรวจดูกรอบที่ 1, 2 และ 4",
        targetGroupIds = listOf(4, 1, 2),
        autoCheckSymptomIds = listOf("g4_b1", "g1_b2", "g2_b4"),
      ),
      InitialSymptomOption(
        id = "init_numb",
        label = "เท้าชา / ปลายมือปลายเท้าชา",
        hint = "อาการร่วมที่ต้องตรวจดูกรอบที่ 1 และ 5",
        targetGroupIds = listOf(5, 1),
        autoCheckSymptomIds = listOf("g5_b4", "g1_b4"),
      ),
      InitialSymptomOption(
        id = "init_foot",
        label = "มีแผลที่เท้า / เท้าบวมแดง / ผิวเท้าแตก",
        hint = "เชื่อมโยงกลุ่มภาวะแผลที่เท้าเบาหวาน (กรอบที่ 5)",
        targetGroupIds = listOf(5),
        autoCheckSymptomIds = listOf("g5_b1"),
      ),
      InitialSymptomOption(
        id = "init_neuro",
        label = "ปวดศีรษะ / เวียนศีรษะ / ปากเบี้ยวหรืออ่อนแรง",
        hint = "เชื่อมโยงกลุ่มหลอดเลือดสมองและระบบประสาท (กรอบที่ 1)",
        targetGroupIds = listOf(1),
        autoCheckSymptomIds = listOf("g1_b1"),
      ),
    )

  fun findGroup(groupId: Int): DiseaseGroup? = diseaseGroups.find { it.id == groupId }

  fun calculateEvaluation(checkedSymptomIds: Set<String>): EvaluationResult {
    var totalScore = 0
    val selectedDetails = mutableListOf<SelectedSymptomDetail>()
    val activeGroupIds = linkedSetOf<Int>()

    diseaseGroups.forEach { group ->
      group.basicSymptoms.forEach { item ->
        if (item.id in checkedSymptomIds) {
          totalScore += item.score
          selectedDetails.add(
            SelectedSymptomDetail(
              groupId = group.id,
              groupTitle = "กรอบที่ ${group.id}",
              isCritical = false,
              text = item.text,
              score = item.score,
            )
          )
          activeGroupIds.add(group.id)
        }
      }
      group.criticalSymptoms.forEach { item ->
        if (item.id in checkedSymptomIds) {
          totalScore += item.score
          selectedDetails.add(
            SelectedSymptomDetail(
              groupId = group.id,
              groupTitle = "กรอบที่ ${group.id} (Critical Alert)",
              isCritical = true,
              text = item.text,
              score = item.score,
            )
          )
          activeGroupIds.add(group.id)
        }
      }
    }

    val severity: SeverityLevel
    val headline: String
    val action: String
    val doctorAdvice: String

    when {
      totalScore >= 5 -> {
        severity = SeverityLevel.RED
        headline = "$totalScore คะแนน (Red) — มีอาการเตือนรุนแรงหรือหลายอย่างร่วมกัน"
        action = "แจ้งพยาบาลทันทีและเข้าสู่ระบบคัดกรองเร่งด่วนตามอาการ"
        doctorAdvice =
          "ควรรีบไปโรงพยาบาลหรือแผนกฉุกเฉินทันที (หรือโทร 1669 หากมีอาการซึม หมดสติ ชัก ปากเบี้ยว แขนขาอ่อนแรง หรือหายใจหอบลึก) ห้ามขับรถไปเอง"
      }
      totalScore >= 3 -> {
        severity = SeverityLevel.ORANGE
        headline = "$totalScore คะแนน (Orange) — มีอาการเตือนหลายข้อหรือมีอาการวิกฤต"
        action = "แจ้งพยาบาลทันที เพื่อประเมินซ้ำและพิจารณาความเร่งด่วน"
        doctorAdvice =
          "ควรรีบไปพบแพทย์ที่โรงพยาบาลภายในวันนี้โดยเร็ว เพื่อให้แพทย์และพยาบาลตรวจประเมินสัญญาณชีพและระดับน้ำตาลในเลือดอย่างละเอียด"
      }
      totalScore >= 1 -> {
        severity = SeverityLevel.YELLOW
        headline = "$totalScore คะแนน (Yellow) — มีอาการเตือนเล็กน้อย"
        action = "แจ้งพยาบาล OPD เพื่อประเมินเพิ่มเติม"
        doctorAdvice =
          "ควรติดต่อคลินิกเบาหวานหรือแผนกผู้ป่วยนอก (OPD) เพื่อขอคำปรึกษาและประเมินอาการเพิ่มเติม ไม่ควรปล่อยทิ้งไว้จนอาการลุกลาม"
      }
      else -> {
        severity = SeverityLevel.GREEN
        headline = "0 คะแนน (Green) — ไม่พบอาการเตือนจากรายการ"
        action = "ให้ความรู้เรื่องการสังเกตอาการและดูแลตนเองตามปกติ"
        doctorAdvice =
          "ยังไม่จำเป็นต้องพบแพทย์เร่งด่วน สามารถดูแลตนเองที่บ้านและไปตรวจตามนัดปกติ แต่หากมีอาการผิดปกติเกิดขึ้นใหม่ให้รีบประเมินซ้ำทันที"
      }
    }

    return EvaluationResult(
      totalScore = totalScore,
      severity = severity,
      headline = headline,
      action = action,
      doctorAdvice = doctorAdvice,
      selectedDetails = selectedDetails,
      activeGroupIds = activeGroupIds,
    )
  }
}
