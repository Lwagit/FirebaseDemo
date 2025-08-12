package com.example.firebasedemo

import android.content.ContentValues.TAG
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    //intialise views

    private lateinit var editCategoryName: EditText
    private lateinit var editCategoryDescription: EditText
    private lateinit var btnSaveCategory: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Initialize Firestore
        db = FirebaseFirestore.getInstance()

        // Initialize UI components
        editCategoryName = findViewById(R.id.editCategoryName)
        editCategoryDescription = findViewById(R.id.editCategoryDescription)
        btnSaveCategory = findViewById(R.id.btnSaveCategory)

        btnSaveCategory.setOnClickListener {
            val categoryName = editCategoryName.text.toString()
            val categoryDescription = editCategoryDescription.text.toString()

            //Validate input

            if (categoryName.isNotEmpty() && categoryDescription.isNotEmpty()) {
                val newCategory = Category(name = categoryName, description = categoryDescription)
                saveCategory(newCategory)
            } else {
                Toast.makeText(this, "Please enter both category name and description", Toast.LENGTH_SHORT).show()
            }
        }
    }

    //function to save a new category to Firestore
    private fun saveCategory(category: Category) {
        val categoryCollection = db.collection("categories")

        // Add category to Firestore
        categoryCollection.add(category)
            .addOnSuccessListener { documentReference ->
                Log.d(TAG, "Category added with ID: ${documentReference.id}")
                Toast.makeText(this, "Category saved successfully", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Error adding category", e)
                Toast.makeText(this, "Failed to save category", Toast.LENGTH_SHORT).show()

            }
    }
}


