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
import com.example.noteapp.databinding.ListItemRecycleBinBinding
import com.example.noteapp.ui.AddNotesActivity


class RecycleBinAdapter(
    private val context: Context,
    private var dao: NotesDao
) : RecyclerView.Adapter<RecycleBinAdapter.RecycleViewHolder>() {

    private val allData= dao.getNotesForRecycler(DBHelper.TRUE_STATE)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        RecycleViewHolder(
            ListItemRecycleBinBinding.inflate(LayoutInflater.from(context),
                parent,
                false
            )
        )

    override fun getItemCount() = allData.size

    override fun onBindViewHolder(holder: RecycleViewHolder , position: Int) {
        holder.setData(allData[position])
    }

    inner class RecycleViewHolder (
        private val binding: ListItemRecycleBinBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun setData(data: RecyclerNotesModel) {

            binding.txtTitleNotes.text = data.title

            binding.imgDeleteNotes.setOnClickListener {
                AlertDialog.Builder(ContextThemeWrapper(context, R.style.CustomAlertDialog))
                    .setTitle("حذف یادداشت")
                    .setMessage("آیا میخواهید این یادداشت برای همیشه حذف شود ؟")
                    .setIcon(R.drawable.ic_delete)
                    .setNegativeButton("بله"){_,_->
                        val result = dao.deleteNotes(data.id)
                        if (result){
                            showText("یادداشت حذف شد")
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

            binding.imgRestoreNotes.setOnClickListener {
                AlertDialog.Builder(ContextThemeWrapper(context, R.style.CustomAlertDialog))
                    .setTitle("بازگردانی یادداشت")
                    .setMessage("آیا میخواهید این یادداشت بازگردانی شود ؟")
                    .setIcon(R.drawable.ic_delete)
                    .setNegativeButton("بله"){_,_->
                        val result = dao.editNotes(data.id, DBHelper.FALSE_STATE)
                        if (result){
                            showText("یادداشت بازگردانی شد")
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

        }

    }

    private fun showText(text:String){
        Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
    }

}