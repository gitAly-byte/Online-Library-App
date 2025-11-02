package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.group1app.Sero.MyDB;
import com.example.group1app.Sero.Texts;

public class Bracelet extends AppCompatActivity {
    Texts txt;
    MyDB db;
    Button btn_02, btnAdd4, btnBuy4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bracelet);
        txt = new Texts();
        db = new MyDB(this);
        btnAdd4 = findViewById(R.id.btnAdd4);
        btnBuy4 = findViewById(R.id.btnBuy4);
        btn_02 = (Button) findViewById(R.id.btn_02);
        btn_02.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Home.class);
                startActivity(intent);
            }
        });
        btnAdd4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String itemName = "Bracelet";
                String itemPrice = "₱9.00";
                Boolean checkItem = db.checkItem(itemName);
                if (checkItem == false) {
                    Toast.makeText(Bracelet.this, txt.getSuccess(), Toast.LENGTH_SHORT).show();
                    db.insertData(itemName, itemPrice);
                } else {
                    Toast.makeText(Bracelet.this, txt.getAddedInCart(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnBuy4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "Enter Your Contacts", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), ContactActivity.class);
                startActivity(intent);
            }
        });
    }
}