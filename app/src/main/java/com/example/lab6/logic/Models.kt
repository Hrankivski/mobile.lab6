package com.example.lab6.logic

data class ElectricReceiver(
    val name: String,
    val eta: Double,          // ηн
    val cosPhi: Double,       // cos phi
    val voltageKV: Double,    // Uн, кВ
    val count: Int,           // n
    val pnKW: Double,         // Рн, кВт
    val kv: Double,           // КВ
    val tgPhi: Double         // tg phi
)

data class ReceiverCalc(
    val receiver: ElectricReceiver,
    val nPn: Double,      // n * Pн
    val pAvg: Double,     // n * Pн * КВ
    val qAvg: Double,     // pAvg * tg phi
    val nPn2: Double,     // n * Pн^2
    val ip: Double        // розрахунковий струм, А
)

data class GroupResult(
    val name: String,
    val kvGroup: Double,
    val ne: Double,
    val kr: Double,
    val pNomTotal: Double,
    val pAvgTotal: Double,
    val qAvgTotal: Double,
    val pRated: Double,
    val qRated: Double,
    val sRated: Double,
    val iRated: Double
)

data class WorkshopResult(
    val shchitResult: GroupResult,
    val workshopResult: GroupResult,
    val highVoltageResult: GroupResult
)

data class FullCalculationResult(
    val receivers: List<ReceiverCalc>,
    val shchitResult: GroupResult,
    val workshopResult: GroupResult,
    val highVoltageResult: GroupResult,
    val textDetails: String
)
