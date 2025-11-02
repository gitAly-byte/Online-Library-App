package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.group1app.Sero.MyDB;
import com.example.group1app.Sero.Texts;

public class TeddyBear extends AppCompatActivity {
    Texts txt;
    MyDB db;
    Button btn_09, btnAdd8, btnBuy8;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teddy_bear);

        txt = new Texts();
        db = new MyDB(this);

        btnAdd8 = findViewById(R.id.btnAdd8);
        btnBuy8 = findViewById(R.id.btnBuy8);

        btn_09 = (Button) findViewById(R.id.btn_09);
        btn_09.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Home.class);
                startActivity(intent);
            }
        });
        btnAdd8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String itemName = "Teddy Bear";
                String itemPrice = "₱125";
                Boolean checkItem = db.checkItem(itemName);
                if (checkItem == false) {
                    Toast.makeText(TeddyBear.this, txt.getSuccess(), Toast.LENGTH_SHORT).show();
                    db.insertData(itemName, itemPrice);
                } else {
                    Toast.makeText(TeddyBear.this, txt.getAddedInCart(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnBuy8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "Enter Your Contacts", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), ContactActivity.class);
                startActivity(intent);
            }
        });
    }
}