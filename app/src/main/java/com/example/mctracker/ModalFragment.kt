package com.example.mctracker

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CalendarView
import androidx.fragment.app.DialogFragment
import java.text.SimpleDateFormat
import java.util.*

class ModalFragment(
    private val onDateSelected: (String) -> Unit // Callback to return selected date
) : DialogFragment(R.layout.fragment_modal) {

    private var selectedDate: Long = 0L // Store timestamp of selected date

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val calendarView: CalendarView = view.findViewById(R.id.calendarView)
        val buttonSelect: Button = view.findViewById(R.id.buttonSelect)

        // Initialize with current date
        selectedDate = calendarView.date

        // Listen for date changes
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            // CalendarView months are 0-indexed
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            selectedDate = calendar.timeInMillis
        }

        // Button click returns the date and dismisses dialog
        buttonSelect.setOnClickListener {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val formattedDate = sdf.format(Date(selectedDate))
            onDateSelected(formattedDate) // Send back to RecordingFragment
            dismiss() // Close the dialog
        }
    }
}