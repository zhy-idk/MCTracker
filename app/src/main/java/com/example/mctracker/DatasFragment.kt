package com.example.mctracker

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.EditText
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class Datas : Fragment(R.layout.fragment_datas) {
    lateinit var etCurrent: EditText
    lateinit var etWeek: EditText
    lateinit var etMonth: EditText
    lateinit var etYear: EditText
    val history: ArrayList<HistoryModel> = ArrayList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //get();
    }

    fun get(){
        val sharedPreferences = requireContext().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        val size = sharedPreferences.all.size

        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val current = LocalDate.now()
        val sevenDaysAgo = current.minusDays(7)

        if (history.size != size) {
            for (i in 0 until size) {
                val testing =
                    sharedPreferences.getStringSet(i.toString(), setOf("0,none,none,none"))//date, odo, liters, price
                testing?.forEach { item ->
                    val test = item.split(",")
                    val date = test[0]
                    val odo = test[1]
                    val liters = test[2]
                    val price = test[3]

                    history.add(i, HistoryModel(date, odo, liters, price))
                }
            }
        }
    }
}