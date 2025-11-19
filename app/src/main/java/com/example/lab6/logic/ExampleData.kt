package com.example.lab6.logic

object ExampleData {

    fun controlExampleReceivers(): List<ElectricReceiver> {
        return listOf(
            ElectricReceiver(
                name = "Шліфувальні верстати (1–4)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 4,
                pnKW = 20.0,
                kv = 0.15,
                tgPhi = 1.33
            ),
            ElectricReceiver(
                name = "Свердлильні верстати (5–6)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 2,
                pnKW = 14.0,
                kv = 0.12,
                tgPhi = 1.0
            ),
            ElectricReceiver(
                name = "Фугувальні верстати (9–12)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 4,
                pnKW = 42.0,
                kv = 0.15,
                tgPhi = 1.33
            ),
            ElectricReceiver(
                name = "Циркулярна пила (13)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 1,
                pnKW = 36.0,
                kv = 0.30,
                tgPhi = 1.52
            ),
            ElectricReceiver(
                name = "Прес (16)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 1,
                pnKW = 20.0,
                kv = 0.50,
                tgPhi = 0.75
            ),
            ElectricReceiver(
                name = "Полірувальний верстат (24)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 1,
                pnKW = 40.0,
                kv = 0.20,
                tgPhi = 1.0
            ),
            ElectricReceiver(
                name = "Фрезерні верстати (26–27)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 2,
                pnKW = 32.0,
                kv = 0.20,
                tgPhi = 1.0
            ),
            ElectricReceiver(
                name = "Вентилятор (36)",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 1,
                pnKW = 20.0,
                kv = 0.65,
                tgPhi = 0.75
            ),
            ElectricReceiver(
                name = "Зварювальний трансформатор",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 2,
                pnKW = 100.0,
                kv = 0.20,
                tgPhi = 3.0
            ),
            ElectricReceiver(
                name = "Сушильна шафа",
                eta = 0.92,
                cosPhi = 0.9,
                voltageKV = 0.38,
                count = 2,
                pnKW = 120.0,
                kv = 0.80,
                tgPhi = 0.0
            )
        )
    }


    fun receiversForVariant7(): List<ElectricReceiver> {
        val base = controlExampleReceivers()
        return base.map { ep ->
            when {
                ep.name.startsWith("Шліфувальні") ->
                    ep.copy(pnKW = 26.0)
                ep.name.startsWith("Полірувальний") ->
                    ep.copy(kv = 0.27)
                ep.name.startsWith("Циркулярна пила") ->
                    ep.copy(tgPhi = 1.62)
                else -> ep
            }
        }
    }
}
