package com.example.noteapp.ui

import android.os.Bundle
import android.text.Editable
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.noteapp.databinding.ActivityAddNotesBinding
import com.example.noteapp.data.local.db.DBHelper
import com.example.noteapp.data.local.db.dao.NotesDao
import com.example.noteapp.data.model.DBNotesModel
import com.example.noteapp.utils.PersianDate

class AddNotesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNotesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNotesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarAdd)
        binding.toolbarAdd.setNavigationOnClickListener {
            finish()
        }

        val type =intent.getBooleanExtra("newNotes",false)
        val id =intent.getIntExtra("notesId",0)


        val dao = NotesDao(DBHelper(this))

        if (type){
            binding.txtDate.text = getDate()
        }else{
            val notes = dao.getNotesById(id)
            val edit = Editable.Factory()
            binding.edtTitleNotes.text = edit.newEditable(notes.title)
            binding.edtDetailNotes.text = edit.newEditable(notes.detail)
            binding.txtDate.text = notes.date
        }

        binding.btnSave.setOnClickListener {
            val title = binding.edtTitleNotes.text.toString()
            val detail = binding.edtDetailNotes.text.toString()

            if (title.isNotEmpty()) {
                val notes = DBNotesModel(0, title, detail, DBHelper.FALSE_STATE, getDate())
                val result = if (type) {
                    dao.saveNotes(notes)
                }else{
                    dao.editNotes(id,notes)
                }
                  if (result){
                    showText("یادداشت با موفقیت ذخیره شد")
                    finish()
                } else {
                    showText("خطا در ذخیره سازی")
                }
            } else {
                showText("عنوان باید وجود داشته باشد")
            }
        }
        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun getDate(): String {
        val persianDate = PersianDate()

        // این کد تاریخ شمسی فعلی را به رشته تبدیل میکند
        val currentDate = "${persianDate.year}/${persianDate.month}/${persianDate.day}"
        // این کد ساعت و دقیقه و ثانیه فعلی را به رشته تبدیل میکند
        val currentTime = "${persianDate.hour}:${persianDate.min}:${persianDate.second}"

        // در اینجا ساعت و تاریخ را به هم چسبانده و return میکنیم
        return "$currentDate | $currentTime"
    }

    private fun showText(text: String) {
        Toast.makeText(
            this,
            text,
            Toast.LENGTH_SHORT
        ).show()
    }
}