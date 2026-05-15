package com.example.manekelsa.adapters

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.manekelsa.R
import com.example.manekelsa.activities.WorkerProfileActivity
import com.example.manekelsa.models.Worker

class WorkerAdapter(

    private val context: Context,

    private val workerList: ArrayList<Worker>

) : RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder>() {

    class WorkerViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val txtName: TextView =
            itemView.findViewById(R.id.txtName)

        val txtSkill: TextView =
            itemView.findViewById(R.id.txtSkill)

        val txtArea: TextView =
            itemView.findViewById(R.id.txtArea)

        val txtRate: TextView =
            itemView.findViewById(R.id.txtRate)

        val txtStatus: TextView =
            itemView.findViewById(R.id.txtStatus)

        val txtThumbs: TextView =
            itemView.findViewById(R.id.txtThumbs)

        val btnView: Button =
            itemView.findViewById(R.id.btnView)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WorkerViewHolder {

        val view = LayoutInflater
            .from(context)
            .inflate(
                R.layout.item_worker,
                parent,
                false
            )

        return WorkerViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: WorkerViewHolder,
        position: Int
    ) {

        val worker = workerList[position]

        holder.txtName.text =
            worker.name

        holder.txtSkill.text =
            "Skill: ${worker.skill}"

        holder.txtArea.text =
            "Area: ${worker.area}"

        holder.txtRate.text =
            "Rate: ₹${worker.rate}"

        holder.txtThumbs.text =
            "👍 ${worker.thumbsUp}"

        // STATUS

        if (worker.available) {

            holder.txtStatus.text =
                "🟢 Available"

            holder.txtStatus.setTextColor(
                Color.GREEN
            )

        } else {

            holder.txtStatus.text =
                "🔴 Worker Busy"

            holder.txtStatus.setTextColor(
                Color.RED
            )
        }

        // VIEW PROFILE

        holder.btnView.setOnClickListener {

            val intent = Intent(
                context,
                WorkerProfileActivity::class.java
            )

            intent.putExtra(
                "workerId",
                worker.id
            )

            intent.putExtra(
                "workerName",
                worker.name
            )

            intent.putExtra(
                "workerPhone",
                worker.phone
            )

            intent.putExtra(
                "workerSkill",
                worker.skill
            )

            intent.putExtra(
                "workerArea",
                worker.area
            )

            intent.putExtra(
                "workerRate",
                worker.rate
            )

            intent.putExtra(
                "workerThumbs",
                worker.thumbsUp
            )

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {

        return workerList.size
    }
}