package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ContactActivity extends AppCompatActivity {
    Button btnDone;
    EditText txtName, txtNumber, txtAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);
        btnDone = findViewById(R.id.btnDone);
        txtName = findViewById(R.id.txtName);
        txtNumber = findViewById(R.id.txtNumber);
        txtAddress = findViewById(R.id.txtAddress);
        btnDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = txtName.getText().toString();
                String number = txtNumber.getText().toString();
                String address = txtAddress.getText().toString();
                if (name.isEmpty() || number.isEmpty() || address.isEmpty()) {
                    Toast.makeText(ContactActivity.this, "Please fill up all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ContactActivity.this, "Purchase done, just wait for 3 days to deliver your item", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(getApplicationContext(), Home.class);
                    startActivity(intent);
                }

            }
        });
        txtNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(ContactActivity.this, "Only PH Number. Don't use +639", Toast.LENGTH_SHORT).show();
            }
        });
    }
}