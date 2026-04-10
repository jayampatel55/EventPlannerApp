package com.example.eventplannerapp

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class EventListFragment : Fragment(R.layout.fragment_event_list) {

    private lateinit var listView: ListView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        listView = view.findViewById(R.id.eventListView)
        val btn = view.findViewById<Button>(R.id.addEventBtn)

        btn.setOnClickListener {
            findNavController().navigate(R.id.action_eventListFragment_to_addEventFragment)
        }

        updateList()
    }

    override fun onResume() {
        super.onResume()
        updateList()
    }

    private fun updateList() {
        val list = PrefManager.getEvents(requireContext())

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, list)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val bundle = Bundle()
            bundle.putInt("index", position)
            bundle.putString("title", list[position])

            findNavController().navigate(
                R.id.action_eventListFragment_to_addEventFragment,
                bundle
            )
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            list.removeAt(position)
            PrefManager.saveEvents(requireContext(), list)
            updateList()
            true
        }
        listView.setOnItemLongClickListener { _, _, position, _ ->

            val list = PrefManager.getEvents(requireContext())
            list.removeAt(position)
            PrefManager.saveEvents(requireContext(), list)
            Toast.makeText(requireContext(), "Event Deleted", Toast.LENGTH_SHORT).show()
            updateList() // refresh list

            true
        }
    }
}