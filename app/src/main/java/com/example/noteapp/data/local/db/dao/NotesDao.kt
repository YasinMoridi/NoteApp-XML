package com.example.noteapp.data.local.db.dao

import android.content.ContentValues
import com.example.noteapp.data.local.db.DBHelper
import com.example.noteapp.data.model.DBNotesModel
import com.example.noteapp.data.model.RecyclerNotesModel

class NotesDao(private val dbHelper: DBHelper) {

    fun getNotesForRecycler(state: String): ArrayList<RecyclerNotesModel> {
        val db = dbHelper.readableDatabase
        val list = ArrayList<RecyclerNotesModel>()

        val query = "SELECT ${DBHelper.NOTES_ID}, ${DBHelper.NOTES_TITLE} " +
                "FROM ${DBHelper.NOTES_TABLE} " +
                "WHERE ${DBHelper.NOTES_DELETE_STATE} = ?"

        val cursor = db.rawQuery(query, arrayOf(state))

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.NOTES_ID))
                val title = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.NOTES_TITLE))
                list.add(RecyclerNotesModel(id, title))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    fun getNotesById(id: Int): DBNotesModel {
        val db = dbHelper.readableDatabase
        var notes = DBNotesModel(0, "", "", "", "")

        val query = "SELECT * FROM ${DBHelper.NOTES_TABLE} WHERE ${DBHelper.NOTES_ID} = ?"
        val cursor = db.rawQuery(query, arrayOf(id.toString()))

        if (cursor.moveToFirst()) {
            val noteId = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.NOTES_ID))
            val title = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.NOTES_TITLE))
            val detail = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.NOTES_DETAIL))
            val state = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.NOTES_DELETE_STATE))
            val date = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.NOTES_DATE))
            notes = DBNotesModel(noteId, title, detail, state, date)
        }
        cursor.close()
        db.close()
        return notes
    }

    fun saveNotes(notes: DBNotesModel): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DBHelper.NOTES_TITLE, notes.title)
            put(DBHelper.NOTES_DETAIL, notes.detail)
            put(DBHelper.NOTES_DELETE_STATE, notes.deleteState)
            put(DBHelper.NOTES_DATE, notes.date)
        }
        val result = db.insert(DBHelper.NOTES_TABLE, null, values)
        db.close()
        return result != -1L
    }

    fun editNotes(id: Int, notes: DBNotesModel): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DBHelper.NOTES_TITLE, notes.title)
            put(DBHelper.NOTES_DETAIL, notes.detail)
            put(DBHelper.NOTES_DELETE_STATE, notes.deleteState)
            put(DBHelper.NOTES_DATE, notes.date)
        }
        val result = db.update(DBHelper.NOTES_TABLE, values, "${DBHelper.NOTES_ID} = ?", arrayOf(id.toString()))
        db.close()
        return result > 0
    }

    fun editNotes(id: Int, state: String): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DBHelper.NOTES_DELETE_STATE, state)
        }
        val result = db.update(DBHelper.NOTES_TABLE, values, "${DBHelper.NOTES_ID} = ?", arrayOf(id.toString()))
        db.close()
        return result > 0
    }

    fun deleteNotes(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        val result = db.delete(DBHelper.NOTES_TABLE, "${DBHelper.NOTES_ID} = ?", arrayOf(id.toString()))
        db.close()
        return result > 0
    }
}
