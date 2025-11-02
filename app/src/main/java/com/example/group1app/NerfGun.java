package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.group1app.Sero.MyDB;
import com.example.group1app.Sero.Texts;

public class NerfGun extends AppCompatActivity {
    Texts txt;
    MyDB db;
    Button btn_10, btnAdd9, btnBuy9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nerf_gun);
        txt = new Texts();
        db = new MyDB(this);
        btnAdd9 = findViewById(R.id.btnAdd9);
        btnBuy9 = findViewById(R.id.btnBuy9);
        btn_10 = (Button) findViewById(R.id.btn_10);
        btn_10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Home.class);
                startActivity(intent);
            }
        });
        btnAdd9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String itemName = "Nerf Gun";
                String itemPrice = "₱579";
                Boolean checkItem = db.checkItem(itemName);
                if (checkItem ==  false) {
                    Toast.makeText(NerfGun.this, txt.getSuccess(), Toast.LENGTH_SHORT).show();
                    db.insertData(itemName, itemPrice);
                } else {
                    Toast.makeText(NerfGun.this, txt.getAddedInCart(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnBuy9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "Enter Your Contacts", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), ContactActivity.class);
                startActivity(intent);
            }
        });
    }
}