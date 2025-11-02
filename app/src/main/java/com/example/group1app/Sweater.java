package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.group1app.Sero.MyDB;

public class Sweater extends AppCompatActivity {
    MyDB db;
    Button btn_2, button2, button3;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        db = new MyDB(this);
        setContentView(R.layout.activity_sweater);
        btn_2 = (Button) findViewById(R.id.btn_2);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        btn_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Home.class);
                startActivity(intent);

            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String itemName = "Sweater";
                String itemPrice = "₱499.00";
                Boolean checkItem = db.checkItem(itemName);
                if (checkItem == false) {
                    Toast.makeText(Sweater.this, "Successfully Added in Cart", Toast.LENGTH_SHORT).show();
                    db.insertData(itemName, itemPrice);
                } else {
                    Toast.makeText(Sweater.this, "This item is already in cart", Toast.LENGTH_SHORT).show();
                }
            }
        });
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(Sweater.this, "Enter Your Contacts", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), ContactActivity.class);
                startActivity(intent);
            }
        });
    }
}