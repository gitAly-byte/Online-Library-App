package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.group1app.Sero.MyDB;
import com.example.group1app.Sero.Texts;

public class SmartWatch extends AppCompatActivity {
    Texts txt;
    MyDB db;
    Button btn_01, btnAdd3, btnBuy3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_watch);
        txt = new Texts();
        db = new MyDB(this);
        btnAdd3 = findViewById(R.id.btnAdd3);
        btnBuy3 = findViewById(R.id.btnBuy3);
        btn_01 = (Button) findViewById(R.id.btn_01);
        btn_01.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Home.class);
                startActivity(intent);
            }
        });
        btnAdd3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String itemName = "Smart Watch";
                String itemPrice = "₱380.00";
                Boolean checkItem = db.checkItem(itemName);
                if (checkItem == false) {
                    Toast.makeText(SmartWatch.this, txt.getSuccess(), Toast.LENGTH_SHORT).show();
                    db.insertData(itemName, itemPrice);
                } else {
                    Toast.makeText(SmartWatch.this, txt.getAddedInCart(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnBuy3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "Enter Your Contacts", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), ContactActivity.class);
                startActivity(intent);
            }
        });
    }
}