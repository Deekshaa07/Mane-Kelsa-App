package com.example.manekelsa.activities

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.manekelsa.R
import com.example.manekelsa.adapters.WorkerAdapter
import com.example.manekelsa.models.Worker
import com.google.firebase.database.*

class EmployerHomeActivity : AppCompatActivity() {

    private lateinit var recyclerWorkers: RecyclerView

    private lateinit var adapter:
            WorkerAdapter

    private val workerList =
        ArrayList<Worker>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_employer_home
        )

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        supportActionBar?.title =
            "Available Workers"

        recyclerWorkers =
            findViewById(R.id.recyclerWorkers)

        recyclerWorkers.layoutManager =
            LinearLayoutManager(this)

        adapter =
            WorkerAdapter(
                this,
                workerList
            )

        recyclerWorkers.adapter = adapter

        loadWorkers()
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

    private fun loadWorkers() {

        val ref =
            FirebaseDatabase
                .getInstance()
                .getReference("workers")

        ref.addValueEventListener(

            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    workerList.clear()

                    for (snap in snapshot.children) {

                        val worker =
                            snap.getValue(
                                Worker::class.java
                            )

                        // SHOW ALL WORKERS
                        // ONLY DELETED WORKERS DISAPPEAR

                        if (worker != null) {

                            workerList.add(worker)
                        }
                    }

                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                }
            }
        )
    }
}