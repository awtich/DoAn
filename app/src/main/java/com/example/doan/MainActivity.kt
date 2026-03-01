package com.example.doan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewTables)

//        thiet lap o dang luoi 3
        recyclerView.layoutManager = GridLayoutManager(this, 3)

        // Tạo dữ liệu giả lập (Mock data)
        val myTables = listOf(
            Table(1, "Bàn 1", isOccupied = false),
            Table(2, "Bàn 2", isOccupied = true),
            Table(3, "Bàn 3", isOccupied = false),
            Table(4, "Bàn 4", isOccupied = false),
            Table(5, "Bàn 5", isOccupied = true),
            Table(6, "Bàn 6", isOccupied = false),
            Table(7, "Bàn 7", isOccupied = false),
            Table(8, "Bàn 8", isOccupied = false),
            Table(9, "Bàn 9", isOccupied = false),
            Table(10, "Bàn 10", isOccupied = false),
            Table(11, "Bàn 11", isOccupied = false),
            Table(12, "Bàn 12", isOccupied = true),
            Table(13, "Bàn 13", isOccupied = false),
            Table(14, "Bàn 14", isOccupied = false),
            Table(15, "Bàn 15", isOccupied = true),
            Table(16, "Bàn 16", isOccupied = false),
            Table(17, "Bàn 17", isOccupied = false),
            Table(18, "Bàn 18", isOccupied = false),
            Table(19, "Bàn 19", isOccupied = false),
            Table(20, "Bàn 20", isOccupied = false),
            Table(21, "Bàn 20", isOccupied = false),



            )

        // Gắn Adapter
       val adapter = TableAdapter(myTables)
        recyclerView.adapter = adapter
    }
}