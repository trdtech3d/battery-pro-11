package com.trdtech.batterypro

data class CellOption(val label: String, val voltage: Double, val capacityMah: Int)
data class Customer(val name: String, val note: String)
data class HistoryItem(val title: String, val details: String)
