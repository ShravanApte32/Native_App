package com.example.elements_layouts

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity2 : AppCompatActivity() {

    lateinit var displayDetails : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        val name = sharedPref.getString("Name", "")
        val gender = sharedPref.getString("Gender", "")
        val caste = sharedPref.getString("Caste", "")
        val rating = sharedPref.getString("Rating", "")


        val userDetails: MutableList<User> = ArrayList()
        userDetails.add(User(name.toString(), gender.toString(), caste.toString(), rating.toString()))


        displayDetails = findViewById(R.id.rvDisplay)

        displayDetails.layoutManager = LinearLayoutManager(this)

        displayDetails.adapter = DisplayDetailsAdapter(userDetails)



    }
}