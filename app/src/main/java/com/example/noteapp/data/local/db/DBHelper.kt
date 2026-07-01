package com.example.noteapp.data.local.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(
    context: Context
) : SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION){
    companion object {
        private const val DB_NAME = "note.db"
        private const val DB_VERSION = 2

        const val NOTES_TABLE = "Notes"
        const val NOTES_ID = "Id"
        const val NOTES_TITLE = "Title"
        const val NOTES_DETAIL = "Detail"
        const val NOTES_DELETE_STATE = "DeleteState"
        const val NOTES_DATE = "Date"

        const val TRUE_STATE ="1"
        const val FALSE_STATE ="0"


    }

    override fun onCreate(db: SQLiteDatabase?) {

        db?.execSQL("CREATE TABLE IF NOT EXISTS $NOTES_TABLE (" +
                "$NOTES_ID INTEGER PRIMARY KEY AUTOINCREMENT ," +
                "$NOTES_TITLE VARCHAR(255) ," +
                "$NOTES_DETAIL TEXT ," +
                "$NOTES_DELETE_STATE VARCHAR(1) ," +
                "$NOTES_DATE VARCHAR(255))")

    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {}
}