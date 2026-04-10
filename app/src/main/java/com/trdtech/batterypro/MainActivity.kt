package com.trdtech.batterypro

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.trdtech.batterypro.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    fun openBattery(view: View) = startActivity(Intent(this, BatteryActivity::class.java))
    fun openDevice(view: View) = startActivity(Intent(this, DeviceActivity::class.java))
    fun openCRate(view: View) = startActivity(Intent(this, CRateActivity::class.java))
    fun openCustomers(view: View) = startActivity(Intent(this, CustomersActivity::class.java))
    fun openHistory(view: View) = startActivity(Intent(this, HistoryActivity::class.java))
}
