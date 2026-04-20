package com.example.topsoccerteams

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

//function was added


fun logArrayValues(arr: Array<String>) {
    for (element in arr) {
        Log.d("MainActivity", "Team: $element")
    }
}

class MainActivity : AppCompatActivity() {

    // top football clubs ranked

    val teams = arrayOf("Barcelona", "Real Madrid", "Man City", "Liverpool", "Man United", "PSG", "Bayern Munchen")


    fun getShorttestString(arr: Array<String>): String {
        if (arr.isEmpty()) return ""
        var shortestElement = arr [0]
        for (element in arr) {
            if (element.length < shortestElement.length) {
                shortestElement = element
            }
        }
        return shortestElement
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

              val shortestName = getShorttestString(teams)
        // log the array values
        logArrayValues(teams)
        Log.v("ShortestName", shortestName)

        val textView = findViewById<TextView>(R.id.textview)
        textView.text = getString(R.string.shortest_name_label, shortestName)

        val teamstxtView = findViewById<TextView>(R.id.teamstxtView)
        teamstxtView.text = teams.joinToString("\n")




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}