package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.group1app.Sero.MyDB;
import com.example.group1app.Sero.Texts;

public class PoloShirt extends AppCompatActivity {
    Texts txt;
    MyDB db;
Button btn_4, btnAdd1, btnBuy1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_polo_shirt);
        db = new MyDB(this);
        txt = new Texts();
        btnAdd1 = findViewById(R.id.btnAdd1);
        btnBuy1 = findViewById(R.id.btnBuy1);
        btn_4 = (Button) findViewById(R.id.btn_4);
        btn_4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getApplicationContext(), Home.class);
                startActivity(intent);
            }
        });
        btnAdd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String itemName = "Polo Shirt";
                String itemPrice = "₱1,499";
                Boolean checkItem = db.checkItem(itemName);
                if (checkItem == false) {
                    Toast.makeText(PoloShirt.this, txt.getSuccess(), Toast.LENGTH_SHORT).show();
                     db.insertData(itemName, itemPrice);
                } else {
                    Toast.makeText(PoloShirt.this, txt.getAddedInCart(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnBuy1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "Enter Your Contacts", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), ContactActivity.class);
                startActivity(intent);
            }
        });
    }
}