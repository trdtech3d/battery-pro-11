package com.trdtech.batterypro

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.trdtech.batterypro.databinding.ActivityBatteryBinding
import kotlin.math.ceil
import kotlin.math.roundToInt

class BatteryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBatteryBinding

    private val cells = listOf(
        CellOption("18650 - 2500 mAh", 3.7, 2500),
        CellOption("18650 - 3200 mAh", 3.7, 3200),
        CellOption("18650 - 3500 mAh", 3.7, 3500),
        CellOption("21700 - 4000 mAh", 3.7, 4000),
        CellOption("21700 - 5000 mAh", 3.7, 5000),
        CellOption("LiFePO4 - 6000 mAh", 3.2, 6000)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBatteryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, cells.map { it.label })
        binding.spinnerCell.adapter = adapter

        binding.btnCalculate.setOnClickListener { calculate() }
    }

    private fun calculate() {
        val voltage = binding.etVoltage.text.toString().toDoubleOrNull() ?: 0.0
        val capacityMah = binding.etCapacityMah.text.toString().toIntOrNull() ?: 0
        val duration = binding.etDuration.text.toString().toDoubleOrNull() ?: 0.0
        val cell = cells[binding.spinnerCell.selectedItemPosition]

        if (voltage <= 0 || capacityMah <= 0 || duration <= 0) {
            binding.tvResult.text = "Lütfen tüm değerleri doğru girin."
            return
        }

        val series = ceil(voltage / cell.voltage).toInt().coerceAtLeast(1)
        val parallel = ceil(capacityMah.toDouble() / cell.capacityMah.toDouble()).toInt().coerceAtLeast(1)
        val totalCells = series * parallel
        val packAh = capacityMah / 1000.0
        val currentNeed = packAh / duration
        val bmsCurrent = when {
            currentNeed <= 10 -> 15
            currentNeed <= 20 -> 20
            currentNeed <= 30 -> 40
            currentNeed <= 60 -> 60
            else -> 100
        }
        val approxPrice = totalCells * referencePrice(cell)
        val graphPercent = ((currentNeed / bmsCurrent) * 100).roundToInt().coerceIn(1, 100)

        val result = """
            Hücre: ${cell.label}
            Dizilim: ${series}S ${parallel}P
            Toplam hücre: $totalCells
            Paket kapasitesi: ${capacityMah} mAh
            Tahmini akım ihtiyacı: ${"%.2f".format(currentNeed)} A
            Önerilen BMS: ${series}S ${bmsCurrent}A
            Referans hücre maliyeti: ${"%.0f".format(approxPrice)} TL
        """.trimIndent()

        binding.tvResult.text = result
        binding.progressNeed.progress = graphPercent
        binding.tvGraph.text = "Yük grafiği: ihtiyacın BMS kapasitesinin yaklaşık %$graphPercent'i"
        binding.tvPackVisual.text = buildVisual(series, parallel)

        Storage.addHistory(this, HistoryItem("Pil Hesabı - ${series}S ${parallel}P", result))
    }

    private fun referencePrice(cell: CellOption): Double = when {
        cell.label.contains("2500") -> 85.0
        cell.label.contains("3200") -> 113.0
        cell.label.contains("3500") -> 255.0
        cell.label.contains("4000") -> 179.0
        cell.label.contains("5000") -> 165.0
        else -> 220.0
    }

    private fun buildVisual(series: Int, parallel: Int): String {
        val sb = StringBuilder()
        sb.append("Yatay = Seri, Dikey = Paralel\n\n")
        for (p in 1..parallel) {
            for (s in 1..series) {
                sb.append("[S${s}|P${p}]")
                if (s < series) sb.append("-")
            }
            sb.append("\n")
        }
        sb.append("\nBağlantı: ${series} seri x ${parallel} paralel")
        return sb.toString()
    }
}
