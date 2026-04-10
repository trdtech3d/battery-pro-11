package com.trdtech.batterypro

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.trdtech.batterypro.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHistoryBinding
    private lateinit var adapter: SimpleAdapter
    private val items = mutableListOf<Pair<String, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = SimpleAdapter(items) { position ->
            val history = Storage.getHistory(this)
            if (position in history.indices) {
                history.removeAt(position)
                Storage.saveHistory(this, history)
                loadHistory()
            }
        }
        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = adapter
        loadHistory()
    }

    private fun loadHistory() {
        items.clear()
        items.addAll(Storage.getHistory(this).map { it.title to it.details })
        adapter.notifyDataSetChanged()
    }
}
