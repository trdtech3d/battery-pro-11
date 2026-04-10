package com.trdtech.batterypro

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.trdtech.batterypro.databinding.ActivityCrateBinding
import kotlin.math.roundToInt

class CRateActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCrateBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCrateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculateC.setOnClickListener {
            val mah = binding.etCellMah.text.toString().toIntOrNull() ?: 0
            val c = binding.etCValue.text.toString().toDoubleOrNull() ?: 0.0
            if (mah <= 0 || c <= 0) {
                binding.tvCResult.text = "Lütfen tüm değerleri doğru girin."
                return@setOnClickListener
            }
            val ah = mah / 1000.0
            val current = ah * c
            val chargeTime = 1.0 / c
            val result = "Maks sürekli akım: ${"%.2f".format(current)} A\nYaklaşık şarj/deşarj süresi: ${"%.2f".format(chargeTime)} saat"
            binding.tvCResult.text = result
            binding.progressCurrent.progress = (current * 5).roundToInt().coerceIn(0, 100)
            Storage.addHistory(this, HistoryItem("C Değeri", "$mah mAh / ${c}C = ${"%.2f".format(current)} A"))
        }
    }
}
