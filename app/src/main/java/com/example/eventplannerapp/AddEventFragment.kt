package com.example.eventplannerapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class AddEventFragment : Fragment(R.layout.fragment_add_event) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val titleInput = view.findViewById<EditText>(R.id.titleInput)
        val saveBtn = view.findViewById<Button>(R.id.saveBtn)

        val index = arguments?.getInt("index", -1)
        val oldTitle = arguments?.getString("title")

        // Prefill if editing
        if (index != null && index != -1 && oldTitle != null) {
            titleInput.setText(oldTitle)
            saveBtn.text = "Update Event"
        }

        saveBtn.setOnClickListener {

            val title = titleInput.text.toString().trim()

            // Validation
            if (title.isEmpty()) {
                titleInput.error = "Title cannot be empty"
                return@setOnClickListener
            }

            if (title.length < 3) {
                titleInput.error = "Minimum 3 characters required"
                return@setOnClickListener
            }

            // Get saved list
            val list = PrefManager.getEvents(requireContext())

            if (index != null && index != -1) {
                // UPDATE
                list[index] = title
                Toast.makeText(context, "Event Updated!", Toast.LENGTH_SHORT).show()
            } else {
                // Duplicate check
                if (list.any { it.equals(title, true) }) {
                    titleInput.error = "Event already exists"
                    return@setOnClickListener
                }

                // CREATE
                list.add(title)
                Toast.makeText(context, "Event Saved!", Toast.LENGTH_SHORT).show()
            }

            // Save updated list
            PrefManager.saveEvents(requireContext(), list)

            findNavController().navigateUp()
        }
    }
}