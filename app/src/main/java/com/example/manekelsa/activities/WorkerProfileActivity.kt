package com.example.manekelsa.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.manekelsa.R
import com.google.firebase.database.FirebaseDatabase

class WorkerProfileActivity : AppCompatActivity() {

    private lateinit var txtName: TextView
    private lateinit var txtSkill: TextView
    private lateinit var txtArea: TextView
    private lateinit var txtRate: TextView

    private lateinit var btnCall: Button
    private lateinit var btnThumbs: Button
    private lateinit var btnBusy: Button
    private lateinit var btnDelete: Button

    private var workerId = ""

    private var phone = ""

    private var currentThumbs = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_worker_profile
        )

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Worker Profile"

        txtName =
            findViewById(R.id.txtProfileName)

        txtSkill =
            findViewById(R.id.txtProfileSkill)

        txtArea =
            findViewById(R.id.txtProfileArea)

        txtRate =
            findViewById(R.id.txtProfileRate)

        btnCall =
            findViewById(R.id.btnCall)

        btnThumbs =
            findViewById(R.id.btnThumbs)

        btnBusy =
            findViewById(R.id.btnBusy)

        btnDelete =
            findViewById(R.id.btnDelete)

        workerId =
            intent.getStringExtra("workerId")
                .toString()

        val name =
            intent.getStringExtra("workerName")

        val skill =
            intent.getStringExtra("workerSkill")

        val area =
            intent.getStringExtra("workerArea")

        val rate =
            intent.getStringExtra("workerRate")

        phone =
            intent.getStringExtra("workerPhone")
                .toString()

        currentThumbs =
            intent.getIntExtra(
                "workerThumbs",
                0
            )

        txtName.text = name

        txtSkill.text =
            "Skill: $skill"

        txtArea.text =
            "Area: $area"

        txtRate.text =
            "Daily Rate: ₹$rate"

        // CALL BUTTON

        btnCall.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_DIAL
            )

            intent.data =
                Uri.parse("tel:$phone")

            startActivity(intent)
        }

        // THUMBS UP BUTTON

        btnThumbs.setOnClickListener {

            currentThumbs++

            FirebaseDatabase
                .getInstance()
                .getReference("workers")
                .child(workerId)
                .child("thumbsUp")
                .setValue(currentThumbs)

            Toast.makeText(
                this,
                "Thumbs Up Added",
                Toast.LENGTH_SHORT
            ).show()
        }

        // MARK BUSY BUTTON

        btnBusy.setOnClickListener {

            FirebaseDatabase
                .getInstance()
                .getReference("workers")
                .child(workerId)
                .child("available")
                .setValue(false)

            Toast.makeText(
                this,
                "Worker marked unavailable",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }

        // DELETE BUTTON

        btnDelete.setOnClickListener {

            FirebaseDatabase
                .getInstance()
                .getReference("workers")
                .child(workerId)
                .removeValue()

            Toast.makeText(
                this,
                "Worker deleted successfully",
                Toast.LENGTH_SHORT
            ).show()

            finish()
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