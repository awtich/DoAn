package com.example.doan

import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class TableAdapter(private val tableList: List<Table>): RecyclerView.Adapter<TableAdapter.TableViewHolder>()
{
    class TableViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTableName: TextView = itemView.findViewById(R.id.tvTableName)
        val layoutTable: LinearLayout = itemView.findViewById(R.id.layoutTable)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TableViewHolder {
        val  view = LayoutInflater.from(parent.context).inflate(R.layout.item_table,parent,false)
        return TableViewHolder(view)
    }

    override fun onBindViewHolder(holder: TableViewHolder, position: Int) {
        val currentTable = tableList[position]
        holder.tvTableName.text = currentTable.name
        // doi mau khi ban co nguoi
        if (currentTable.isOccupied)
        {
            holder.layoutTable.setBackgroundColor(Color.parseColor("#F44336"))
        }
        else{
            holder.layoutTable.setBackgroundColor(Color.parseColor("#4CAF50"))
        }
        holder.itemView.setOnClickListener {
            // coi coi co nguoi chon chua
            val context = holder.itemView.context

            //  chuyen qua trang orderactivity
            val intent = Intent(context, OrderActivity::class.java)

            // lay du lieu vao
            intent.putExtra("TABLE_NAME", currentTable.name)
            intent.putExtra("TABLE_ID", currentTable.id)
            intent.putExtra("IS_OCCUPIED", currentTable.isOccupied)

            // 4. Bắt đầu chuyển trang!
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return tableList.size
    }
}