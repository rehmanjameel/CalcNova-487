package com.cn.calcnova487.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.cn.calcnova487.database.HistoryEntity
import com.cn.calcnova487.databinding.ItemHistoryBinding

class HistoryAdapter(
    private val list: MutableList<HistoryEntity>
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemHistoryBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]

        holder.binding.txtExpression.text = item.expression

        holder.binding.txtResult.text = "= ${item.result}"

        holder.binding.txtDate.text = formatDate(item.date)

    }

    private fun formatDate(time: Long): String {

        val current = System.currentTimeMillis()

        val diff = current - time

        return when {

            diff < 60000 -> "Now"

            diff < 3600000 -> "${diff / 60000} min"

            diff < 86400000 -> "${diff / 3600000} hr"

            else -> {

                val format = java.text.SimpleDateFormat(
                    "dd MMM",
                    java.util.Locale.getDefault()
                )

                format.format(java.util.Date(time))
            }
        }
    }

    fun submitList(newList: List<HistoryEntity>) {

        list.clear()

        list.addAll(newList)

        notifyDataSetChanged()
    }

}