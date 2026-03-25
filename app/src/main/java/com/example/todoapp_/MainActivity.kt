package com.example.todoapp_

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var vm: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        vm = ViewModelProvider(this)[TaskViewModel::class.java]
        val adapter = TaskAdapter(
            onCheck = { task, isChecked -> vm.toggleTask(task, isChecked) },
            onDelete = { task -> confirmDelete(task) }
        )

        findViewById<RecyclerView>(R.id.recyclerView).apply {
            this.adapter = adapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }

        findViewById<TextView>(R.id.tvDate).text = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault()).format(Date())

        vm.allTasks.observe(this) { list ->
            adapter.submitList(list)
            val done = list.count { it.isCompleted }
            findViewById<TextView>(R.id.tvStats).text = "Выполнено: $done из ${list.size}"
        }

        findViewById<FloatingActionButton>(R.id.fab).setOnClickListener {
            startActivityForResult(Intent(this, AddTaskActivity::class.java), 1)
        }
    }

    private fun confirmDelete(task: Task) {
        AlertDialog.Builder(this)
            .setTitle("Удалить?")
            .setMessage("Вы уверены, что хотите удалить задачу?")
            .setPositiveButton("Да") { _, _ -> vm.deleteTask(task) }
            .setNegativeButton("Нет", null).show()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK) {
            val title = data?.getStringExtra("T") ?: ""
            val desc = data?.getStringExtra("D") ?: ""
            vm.addTask(title, desc)
        }
    }
}