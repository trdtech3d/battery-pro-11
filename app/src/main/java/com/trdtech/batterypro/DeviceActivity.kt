package com.trdtech.batterypro

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.trdtech.batterypro.databinding.ActivityDeviceBinding
import kotlin.math.roundToInt

class DeviceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDeviceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDeviceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculateDevice.setOnClickListener {
            val voltage = binding.etBatteryVoltage.text.toString().toDoubleOrNull() ?: 0.0
            val mah = binding.etBatteryMah.text.toString().toIntOrNull() ?: 0
            val power = binding.etPower.text.toString().toDoubleOrNull() ?: 0.0
            if (voltage <= 0 || mah <= 0 || power <= 0) {
                binding.tvDeviceResult.text = "Lütfen tüm değerleri doğru girin."
                return@setOnClickListener
            }
            val ah = mah / 1000.0
            val runtime = (voltage * ah * 0.9) / power
            binding.tvDeviceResult.text = "Tahmini çalışma süresi: ${"%.2f".format(runtime)} saat"
            binding.progressRuntime.progress = (runtime * 10).roundToInt().coerceIn(0, 100)
            Storage.addHistory(this, HistoryItem("Cihaz Süresi", "${voltage}V / ${mah}mAh / ${power}W = ${"%.2f".format(runtime)} saat"))
        }
    }
}
