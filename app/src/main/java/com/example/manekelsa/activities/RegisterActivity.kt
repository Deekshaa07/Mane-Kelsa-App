package com.example.manekelsa.activities

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.manekelsa.R
import com.example.manekelsa.models.Worker
import com.google.firebase.database.FirebaseDatabase

class RegisterActivity : AppCompatActivity() {

    private lateinit var edtName: EditText
    private lateinit var edtPhone: EditText
    private lateinit var edtArea: EditText
    private lateinit var edtRate: EditText

    private lateinit var spinnerSkill: Spinner

    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title = "Worker Registration"

        edtName = findViewById(R.id.edtName)

        edtPhone = findViewById(R.id.edtPhone)

        edtArea = findViewById(R.id.edtArea)

        edtRate = findViewById(R.id.edtRate)

        spinnerSkill =
            findViewById(R.id.spinnerSkill)

        btnRegister =
            findViewById(R.id.btnRegister)

        val skills = arrayOf(

            "Cleaning",

            "Gardening",

            "Cooking",

            "Security",

            "Electrician",

            "Plumber"
        )

        val adapter = ArrayAdapter(

            this,

            android.R.layout.simple_spinner_dropdown_item,

            skills
        )

        spinnerSkill.adapter = adapter

        btnRegister.setOnClickListener {

            registerWorker()
        }
    }

    override fun onOptionsItemSelected(
        item: MenuItem
    ): Boolean {

        if (
            item.itemId ==
            android.R.id.home
        ) {

            finish()
        }

        return super.onOptionsItemSelected(item)
    }

    private fun registerWorker() {

        val name =
            edtName.text.toString().trim()

        val phone =
            edtPhone.text.toString().trim()

        val area =
            edtArea.text.toString().trim()

        val rate =
            edtRate.text.toString().trim()

        val skill =
            spinnerSkill.selectedItem.toString()

        if (
            name.isEmpty() ||
            phone.isEmpty() ||
            area.isEmpty() ||
            rate.isEmpty()
        ) {

            Toast.makeText(

                this,

                "Please fill all fields",

                Toast.LENGTH_SHORT

            ).show()

            return
        }

        val database =
            FirebaseDatabase.getInstance()

        val workerId =
            database.reference.push().key!!

        val worker = Worker(

            workerId,

            name,

            phone,

            area,

            skill,

            rate,

            false,

            0,

            true
        )

        database.reference

            .child("workers")

            .child(workerId)

            .setValue(worker)

            .addOnSuccessListener {

                Toast.makeText(

                    this,

                    "Registration Successful",

                    Toast.LENGTH_SHORT

                ).show()

                val intent = Intent(

                    this,

                    WorkerHomeActivity::class.java
                )

                intent.putExtra(

                    "workerId",

                    workerId
                )

                startActivity(intent)

                finish()
            }

            .addOnFailureListener {

                Toast.makeText(

                    this,

                    "Registration Failed",

                    Toast.LENGTH_SHORT

                ).show()
            }
    }
}