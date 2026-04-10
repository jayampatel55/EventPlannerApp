package com.example.eventplannerapp

import android.content.Context

object PrefManager {

    private const val PREF_NAME = "events_pref"
    private const val KEY_EVENTS = "events_list"

    fun saveEvents(context: Context, list: List<String>) {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pref.edit().putStringSet(KEY_EVENTS, list.toSet()).apply()
    }

    fun getEvents(context: Context): MutableList<String> {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.getStringSet(KEY_EVENTS, emptySet())!!.toMutableList()
    }
}