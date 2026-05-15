package com.example.manekelsa.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.manekelsa.R

class UserSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_user_selection
        )

        val btnWorker =
            findViewById<Button>(R.id.btnWorker)

        val btnEmployer =
            findViewById<Button>(R.id.btnEmployer)

        btnWorker.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }

        btnEmployer.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EmployerHomeActivity::class.java
                )
            )
        }
    }
}