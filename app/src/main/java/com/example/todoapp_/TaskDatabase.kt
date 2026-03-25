package com.example.todoapp_

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Task::class], version = 1, exportSchema = false)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile private var INSTANCE: TaskDatabase? = null
        fun getDatabase(context: Context): TaskDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TaskDatabase::class.java, "tasks_new_db" // Изменили имя для сброса
                )
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        db.execSQL("INSERT INTO tasks (title, description, isCompleted) VALUES ('Купить продукты', '', 0)")
                        db.execSQL("INSERT INTO tasks (title, description, isCompleted) VALUES ('Сделать домашнее задание', '', 0)")
                        db.execSQL("INSERT INTO tasks (title, description, isCompleted) VALUES ('Позвонить другу', '', 0)")
                        db.execSQL("INSERT INTO tasks (title, description, isCompleted) VALUES ('Сходить в спортзал', '', 0)")
                    }
                })
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}