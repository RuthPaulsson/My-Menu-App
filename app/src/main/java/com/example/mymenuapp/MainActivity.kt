package com.example.mymenuapp

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
import android.widget.TextView


class MainActivity : AppCompatActivity() {

    private lateinit var detailImage: ImageView
    private lateinit var detailName: TextView
    private lateinit var detailDescription: TextView
    private lateinit var spinner: Spinner
    private lateinit var listView: ListView
    private lateinit var listViewAdapter: ArrayAdapter<String>


    private val courseList = mutableListOf<MenuItem>()
    private val startersList = mutableListOf(
        MenuItem("Oysters", "Fresh oysters served on a bed of ice", R.drawable.oyster),
        MenuItem("Shrimp Cocktail", "Classic Shrimp cocktail with homemade sauce", R.drawable.shrimp_cocktail),
        MenuItem("Scallops", "Garlic lemon butter seared scallops", R.drawable.scallops)
    )
    private val entreesList = mutableListOf(
        MenuItem("Moules Frites", "Creamy soup with crispy, homemade fries", R.drawable.moules),
        MenuItem("Seafood Paella", "Rich flavoured rice dish with varies of shellfish", R.drawable.paella),
        MenuItem("Salmon Linguine", "Fresh salmon with creamy pesto pasta", R.drawable.salmon)
    )
    private val dessertsList = mutableListOf(
        MenuItem("Tiramisu", "A delicious coffee cake", R.drawable.tiramisu),
        MenuItem("Lemon Tart", "Fresh, creamy shell with a lemon flavoured filling", R.drawable.lemontart),
        MenuItem("Chocolate Fondant", "Runny chocolate cake served with a scoop of vanilla ice cream", R.drawable.fondant)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinner_category)
        listView = findViewById(R.id.menuListView)

        detailImage = findViewById(R.id.detail_image)
        detailName = findViewById(R.id.detail_name)
        detailDescription = findViewById(R.id.detail_description)

        val categories = arrayOf("Starters" , "Entrees" , "Desserts")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinner.adapter = spinnerAdapter

        listViewAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, courseList.map { it.name })

        listView.adapter = listViewAdapter

        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->

            val selectedItem = courseList[position]

            detailName.text = selectedItem.name
            detailDescription.text = selectedItem.description
            detailImage.setImageResource(selectedItem.imageResourceId)

            detailImage.visibility = View.VISIBLE
        }

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
               updateListView(position)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }
    }
    private fun updateListView(position: Int){

        val emoji = " 🌊 "

        courseList.clear()
        when(position){
            0 -> courseList.addAll(startersList)
            1 -> courseList.addAll(entreesList)
            2 -> courseList.addAll(dessertsList)
        }

        listViewAdapter.clear()

        val namesWithEmoji = courseList.map { emoji + it.name }

        listViewAdapter.addAll(namesWithEmoji)

        listViewAdapter.notifyDataSetChanged()
    }

}
