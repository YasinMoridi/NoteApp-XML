package com.example.noteapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.adapter.recycler.NotesAdapter
import com.example.noteapp.adapter.recycler.RecycleBinAdapter
import com.example.noteapp.data.local.db.DBHelper
import com.example.noteapp.data.local.db.dao.NotesDao
import com.example.noteapp.databinding.ActivityRecycleBinBinding

class RecyclerBinActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecycleBinBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecycleBinBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarBin)
        binding.toolbarBin.setNavigationOnClickListener {
            finish()
        }

        initRecycler()
    }

    private fun initRecycler() {
        val dao = NotesDao(DBHelper(this))
        val adapter = RecycleBinAdapter(this, dao)

        binding.recyclerNotes.layoutManager =
            LinearLayoutManager(this, RecyclerView.VERTICAL, false)
        binding.recyclerNotes.adapter = adapter
    }
}