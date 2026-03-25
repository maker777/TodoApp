package com.example.todoapp_

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val onCheck: (Task, Boolean) -> Unit,
    private val onDelete: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.VH>() {

    private var tasks = listOf<Task>()

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val title: TextView = v.findViewById(R.id.textTitle)
        val desc: TextView = v.findViewById(R.id.textDescription)
        val cb: CheckBox = v.findViewById(R.id.checkBoxStatus)
        val del: ImageButton = v.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.task_item, parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val task = tasks[position]
        holder.title.text = task.title
        holder.desc.text = task.description
        holder.cb.setOnCheckedChangeListener(null)
        holder.cb.isChecked = task.isCompleted

        holder.cb.setOnCheckedChangeListener { _, isChecked -> onCheck(task, isChecked) }
        holder.del.setOnClickListener { onDelete(task) }
    }

    override fun getItemCount() = tasks.size
    fun submitList(list: List<Task>) { tasks = list; notifyDataSetChanged() }
}