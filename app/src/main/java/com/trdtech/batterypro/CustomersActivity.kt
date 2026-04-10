package com.trdtech.batterypro

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.trdtech.batterypro.databinding.ActivityCustomersBinding

class CustomersActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCustomersBinding
    private lateinit var adapter: SimpleAdapter
    private val items = mutableListOf<Pair<String, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = SimpleAdapter(items) { position ->
            val customers = Storage.getCustomers(this)
            if (position in customers.indices) {
                customers.removeAt(position)
                Storage.saveCustomers(this, customers)
                loadCustomers()
            }
        }
        binding.rvCustomers.layoutManager = LinearLayoutManager(this)
        binding.rvCustomers.adapter = adapter

        binding.btnAddCustomer.setOnClickListener {
            val name = binding.etCustomerName.text.toString().trim()
            val note = binding.etCustomerNote.text.toString().trim()
            if (name.isNotEmpty()) {
                val customers = Storage.getCustomers(this)
                customers.add(Customer(name, note))
                Storage.saveCustomers(this, customers)
                binding.etCustomerName.text?.clear()
                binding.etCustomerNote.text?.clear()
                loadCustomers()
            }
        }

        loadCustomers()
    }

    private fun loadCustomers() {
        items.clear()
        items.addAll(Storage.getCustomers(this).map { it.name to it.note.ifEmpty { "Not yok" } })
        adapter.notifyDataSetChanged()
    }
}
