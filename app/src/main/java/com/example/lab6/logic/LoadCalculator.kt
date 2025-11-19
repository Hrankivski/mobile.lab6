package com.example.lab6.logic

import kotlin.math.pow
import kotlin.math.sqrt

object LoadCalculator {

    fun calculateAll(
        receivers: List<ElectricReceiver>,
        krShchit: Double,
        krWorkshop: Double,
        ko10kV: Double
    ): FullCalculationResult {

        // 1. Розрахунок по кожному ЕП
        val receiverCalcs = receivers.map { ep ->
            val nPn = ep.count * ep.pnKW
            val pAvg = nPn * ep.kv
            val qAvg = pAvg * ep.tgPhi
            val nPn2 = ep.count * ep.pnKW.pow(2.0)

            val ip = nPn / (sqrt(3.0) * ep.voltageKV * ep.cosPhi * ep.eta)

            ReceiverCalc(
                receiver = ep,
                nPn = nPn,
                pAvg = pAvg,
                qAvg = qAvg,
                nPn2 = nPn2,
                ip = ip
            )
        }

        // Розіб’ємо на "дрібні" від ШР (перші 8 рядків) та "крупні" ЕП (останні 2)
        val smallCalcs = receiverCalcs.take(8)
        val largeCalcs = receiverCalcs.drop(8)

        // 2. Груповий розрахунок для одного ШР
        val shchitResult = buildGroupResult(
            name = "ШР типового цеху",
            receiverCalcs = smallCalcs,
            kr = krShchit
        )

        // 3. Загальне навантаження цеху
        // 3 однакові ШР + крупні ЕП
        val shchitTotalPNom = shchitResult.pNomTotal * 3.0
        val shchitTotalPAvg = shchitResult.pAvgTotal * 3.0
        val shchitTotalQAvg = shchitResult.qAvgTotal * 3.0

        val largePNom = largeCalcs.sumOf { it.nPn }
        val largePAvg = largeCalcs.sumOf { it.pAvg }
        val largeQAvg = largeCalcs.sumOf { it.qAvg }
        val largeNPn2 = largeCalcs.sumOf { it.nPn2 }

        val smallNPn2 = smallCalcs.sumOf { it.nPn2 }
        val shchitNPn2 = smallNPn2 * 3.0

        val totalPNom = shchitTotalPNom + largePNom
        val totalPAvg = shchitTotalPAvg + largePAvg
        val totalQAvg = shchitTotalQAvg + largeQAvg
        val totalNPn2 = shchitNPn2 + largeNPn2

        val workshopResult = buildGroupResultFromTotals(
            name = "Всього цех (3 ШР + крупні ЕП)",
            pNomTotal = totalPNom,
            pAvgTotal = totalPAvg,
            qAvgTotal = totalQAvg,
            sumNPn2 = totalNPn2,
            kr = krWorkshop
        )

        // 4. Рівень 10 кВ: беремо коефіцієнт одночасності КО як введений користувачем
        val p10 = workshopResult.pRated * ko10kV
        val q10 = workshopResult.qRated * ko10kV
        val s10 = sqrt(p10 * p10 + q10 * q10)
        // Напруга 10 кВ, трифазний струм
        val i10 = s10 / (sqrt(3.0) * 10.0)

        val hvResult = GroupResult(
            name = "Шини 10 кВ",
            kvGroup = workshopResult.kvGroup,
            ne = workshopResult.ne,
            kr = ko10kV,
            pNomTotal = workshopResult.pNomTotal,
            pAvgTotal = p10 / ko10kV,
            qAvgTotal = q10 / ko10kV,
            pRated = p10,
            qRated = q10,
            sRated = s10,
            iRated = i10
        )

        val text = buildDetailsText(receiverCalcs, shchitResult, workshopResult, hvResult)

        return FullCalculationResult(
            receivers = receiverCalcs,
            shchitResult = shchitResult,
            workshopResult = workshopResult,
            highVoltageResult = hvResult,
            textDetails = text
        )
    }

    private fun buildGroupResult(
        name: String,
        receiverCalcs: List<ReceiverCalc>,
        kr: Double
    ): GroupResult {
        val pNomTotal = receiverCalcs.sumOf { it.nPn }
        val pAvgTotal = receiverCalcs.sumOf { it.pAvg }
        val qAvgTotal = receiverCalcs.sumOf { it.qAvg }
        val sumNPn2 = receiverCalcs.sumOf { it.nPn2 }

        return buildGroupResultFromTotals(name, pNomTotal, pAvgTotal, qAvgTotal, sumNPn2, kr)
    }

    private fun buildGroupResultFromTotals(
        name: String,
        pNomTotal: Double,
        pAvgTotal: Double,
        qAvgTotal: Double,
        sumNPn2: Double,
        kr: Double
    ): GroupResult {
        val kvGroup = if (pNomTotal > 0) pAvgTotal / pNomTotal else 0.0
        val ne = if (sumNPn2 > 0) (pNomTotal * pNomTotal) / sumNPn2 else 0.0

        val pRated = kr * pAvgTotal
        val qRated = kr * qAvgTotal
        val sRated = sqrt(pRated * pRated + qRated * qRated)
        val iRated = sRated / (sqrt(3.0) * 0.38)

        return GroupResult(
            name = name,
            kvGroup = kvGroup,
            ne = ne,
            kr = kr,
            pNomTotal = pNomTotal,
            pAvgTotal = pAvgTotal,
            qAvgTotal = qAvgTotal,
            pRated = pRated,
            qRated = qRated,
            sRated = sRated,
            iRated = iRated
        )
    }

    private fun buildDetailsText(
        receivers: List<ReceiverCalc>,
        shchit: GroupResult,
        workshop: GroupResult,
        hv: GroupResult
    ): String {
        val sb = StringBuilder()

        sb.appendLine("Крок 1. Розрахунок для ШР типового цеху:")
        sb.appendLine("PнΣ(ШР) = ${"%.1f".format(shchit.pNomTotal)} кВт")
        sb.appendLine("PсрΣ(ШР) = ${"%.2f".format(shchit.pAvgTotal)} кВт")
        sb.appendLine("QсрΣ(ШР) = ${"%.2f".format(shchit.qAvgTotal)} квар")
        sb.appendLine("Kᵥ(ШР) = ${"%.4f".format(shchit.kvGroup)}")
        sb.appendLine("nₑ(ШР) = ${"%.2f".format(shchit.ne)}")
        sb.appendLine("Kᵣ(ШР) = ${"%.2f".format(shchit.kr)}")
        sb.appendLine("Pₚ(ШР) = ${"%.2f".format(shchit.pRated)} кВт")
        sb.appendLine("Qₚ(ШР) = ${"%.2f".format(shchit.qRated)} квар")
        sb.appendLine("Sₚ(ШР) = ${"%.2f".format(shchit.sRated)} кВА")
        sb.appendLine("Iₚ(ШР, 0.38 кВ) = ${"%.1f".format(shchit.iRated)} А")

        sb.appendLine()
        sb.appendLine("Крок 2. Загальне навантаження цеху (3 ШР + крупні ЕП):")
        sb.appendLine("PнΣ(цех) = ${"%.1f".format(workshop.pNomTotal)} кВт")
        sb.appendLine("PсрΣ(цех) = ${"%.2f".format(workshop.pAvgTotal)} кВт")
        sb.appendLine("QсрΣ(цех) = ${"%.2f".format(workshop.qAvgTotal)} квар")
        sb.appendLine("Kᵥ(цех) = ${"%.4f".format(workshop.kvGroup)}")
        sb.appendLine("nₑ(цех) = ${"%.2f".format(workshop.ne)}")
        sb.appendLine("Kᵣ(цех) = ${"%.2f".format(workshop.kr)}")
        sb.appendLine("Pₚ(цех) = ${"%.2f".format(workshop.pRated)} кВт")
        sb.appendLine("Qₚ(цех) = ${"%.2f".format(workshop.qRated)} квар")
        sb.appendLine("Sₚ(цех) = ${"%.2f".format(workshop.sRated)} кВА")
        sb.appendLine("Iₚ(цех, 0.38 кВ) = ${"%.1f".format(workshop.iRated)} А")

        sb.appendLine()
        sb.appendLine("Крок 3. Навантаження на шинах 10 кВ:")
        sb.appendLine("Pₚ(10 кВ) = ${"%.2f".format(hv.pRated)} кВт")
        sb.appendLine("Qₚ(10 кВ) = ${"%.2f".format(hv.qRated)} квар")
        sb.appendLine("Sₚ(10 кВ) = ${"%.2f".format(hv.sRated)} кВА")
        sb.appendLine("Iₚ(10 кВ) = ${"%.2f".format(hv.iRated)} А")

        return sb.toString()
    }

}
