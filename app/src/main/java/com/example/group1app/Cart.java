package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Toast;

import com.example.group1app.Sero.CustomerAdapter;
import com.example.group1app.Sero.MyDB;

import java.util.ArrayList;

public class Cart extends AppCompatActivity {
    MyDB db;
    ArrayList<String> itemName, itemPrice;
    RecyclerView allData;
    CustomerAdapter customerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        itemName = new ArrayList<>();
        itemPrice = new ArrayList<>();
        allData = findViewById(R.id.allData);
        db = new MyDB(this);
        allDataInArrays();
        customerAdapter = new CustomerAdapter(getApplicationContext(), itemName, itemPrice);
        allData.setAdapter(customerAdapter);
        allData.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
    }

    void allDataInArrays() {
        Cursor cursor = db.readAllData();
        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Data.", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                itemName.add(cursor.getString(1));
                itemPrice.add(cursor.getString(2));
            }
        }
    }
}