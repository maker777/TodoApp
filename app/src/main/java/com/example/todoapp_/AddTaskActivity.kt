package com.example.todoapp_

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val title = findViewById<EditText>(R.id.etTaskTitle).text.toString()
            val desc = findViewById<EditText>(R.id.etTaskDesc).text.toString()
            if (title.isNotEmpty()) {
                setResult(RESULT_OK, Intent().putExtra("T", title).putExtra("D", desc))
                finish()
            }
        }
        findViewById<Button>(R.id.btnCancel).setOnClickListener { finish() }
    }
}