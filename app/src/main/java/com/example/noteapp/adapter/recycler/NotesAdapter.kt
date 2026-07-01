package com.example.noteapp.adapter.recycler

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.ContextThemeWrapper
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.R
import com.example.noteapp.data.local.db.DBHelper
import com.example.noteapp.data.local.db.dao.NotesDao
import com.example.noteapp.data.model.RecyclerNotesModel
import com.example.noteapp.databinding.ListItemNotesBinding
import com.example.noteapp.ui.AddNotesActivity

class NotesAdapter(
    private val context: Context,
    private var dao: NotesDao
) : RecyclerView.Adapter<NotesAdapter.NotesViewHolder>() {

    private var allData: ArrayList<RecyclerNotesModel>

    init {
        allData = dao.getNotesForRecycler(DBHelper.FALSE_STATE)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        NotesViewHolder(
            ListItemNotesBinding.inflate(LayoutInflater.from(context), parent, false)
        )

    override fun getItemCount() = allData.size

    override fun onBindViewHolder(holder: NotesViewHolder, position: Int) {
        holder.setData(allData[position], position)
    }

    inner class NotesViewHolder(
        private val binding: ListItemNotesBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val noteColors = listOf(
            R.color.note_color_1,
            R.color.note_color_2,
            R.color.note_color_3,
            R.color.note_color_4,
            R.color.note_color_5
        )

        fun setData(data: RecyclerNotesModel, position: Int) {

            binding.txtTitleNotes.text = data.title
            
            // Set random-ish color based on position
            val colorRes = noteColors[position % noteColors.size]
            binding.root.setCardBackgroundColor(context.getColor(colorRes))

            binding.imgDeleteNotes.setOnClickListener {
                AlertDialog.Builder(ContextThemeWrapper(context,R.style.CustomAlertDialog))
                    .setTitle("حذف یادداشت")
                    .setMessage("آیا میخواهید این یادداشت به سطح زباله منتقل شود ؟")
                    .setIcon(R.drawable.ic_delete)
                    .setNegativeButton("بله"){_,_->
                        val result = dao.editNotes(data.id,DBHelper.TRUE_STATE)
                        if (result){
                            showText("یادداشت به سطل زباله منتقل شد")
                            allData.removeAt(adapterPosition)
                            notifyItemRemoved(adapterPosition)
                        }else{
                            showText("عملیات با مشکل مواجه شد")
                        }
                    }
                    .setPositiveButton("خیر"){_,_->  }
                    .create()
                    .show()
            }

            binding.root.setOnClickListener {
                val intent = Intent(context,AddNotesActivity::class.java)
                intent.putExtra("notesId", data.id)
                context.startActivity(intent)
            }
        }

    }

    fun changeData(data: ArrayList<RecyclerNotesModel>) {

            allData = data
            notifyDataSetChanged()

    }

    private fun showText(text:String){
        Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
    }

}