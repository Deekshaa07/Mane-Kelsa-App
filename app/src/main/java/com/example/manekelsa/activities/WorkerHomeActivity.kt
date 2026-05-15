package com.example.manekelsa.activities

import android.os.Bundle
import android.view.MenuItem
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.manekelsa.R
import com.google.firebase.database.FirebaseDatabase

class WorkerHomeActivity : AppCompatActivity() {

    private lateinit var switchAvailable: Switch

    private var workerId = ""

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_worker_home)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Worker Dashboard"

        switchAvailable =
            findViewById(R.id.switchAvailable)

        workerId =
            intent.getStringExtra("workerId")
                .toString()

        switchAvailable.setOnCheckedChangeListener {

                _, isChecked ->

            FirebaseDatabase
                .getInstance()
                .getReference("workers")
                .child(workerId)
                .child("available")
                .setValue(isChecked)

            if (isChecked) {

                Toast.makeText(
                    this,
                    "You are Available",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    this,
                    "You are Offline",
                    Toast.LENGTH_SHORT
                ).show()
            }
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
}