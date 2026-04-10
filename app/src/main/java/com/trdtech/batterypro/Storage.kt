package com.trdtech.batterypro

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object Storage {
    private const val PREFS = "battery_pro_prefs"
    private const val KEY_CUSTOMERS = "customers"
    private const val KEY_HISTORY = "history"
    private val gson = Gson()

    fun getCustomers(context: Context): MutableList<Customer> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_CUSTOMERS, "[]") ?: "[]"
        val type = object : TypeToken<MutableList<Customer>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }

    fun saveCustomers(context: Context, items: List<Customer>) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_CUSTOMERS, gson.toJson(items)).apply()
    }

    fun getHistory(context: Context): MutableList<HistoryItem> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_HISTORY, "[]") ?: "[]"
        val type = object : TypeToken<MutableList<HistoryItem>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }

    fun addHistory(context: Context, item: HistoryItem) {
        val list = getHistory(context)
        list.add(0, item)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_HISTORY, gson.toJson(list.take(100))).apply()
    }

    fun saveHistory(context: Context, items: List<HistoryItem>) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_HISTORY, gson.toJson(items)).apply()
    }
}
