package com.example.group1app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        ImageView imgLogOut = findViewById(R.id.imgLogOut);
        imgLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finishAffinity();
            }
        });

        ImageView img=(ImageView) findViewById(R.id.sweater1);
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Sweater.class);
                startActivity(intent);
            }
        });
        ImageView img2=(ImageView) findViewById(R.id.tshirt1);
        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Tshirt.class);
                startActivity(intent);
            }
        });
        ImageView img3=(ImageView) findViewById(R.id.polo1);
        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(getApplicationContext(), PoloShirt.class);
                startActivity(intent);
            }
        });
        ImageView img4=(ImageView) findViewById(R.id.croptop1);
        img4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),Croptop.class);
                startActivity(intent);
            }
        });
        ImageView img5=(ImageView) findViewById(R.id.smartwatch1);
        img5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SmartWatch.class);
                startActivity(intent);
            }
        });
        ImageView img6=(ImageView) findViewById(R.id.bracelet1);
        img6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getApplicationContext(), Bracelet.class);
                startActivity(intent);
            }
        });
        ImageView img7=(ImageView) findViewById(R.id.headset1);
        img7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Headset.class);
                startActivity(intent);
            }
        });
        ImageView img8=(ImageView) findViewById(R.id.necklace1);
        img8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Necklace.class);
                startActivity(intent);
            }
        });
        ImageView img9=(ImageView) findViewById(R.id.car1);
        img9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), CarToy.class);
                startActivity(intent);
            }
        });
        ImageView img10= (ImageView) findViewById(R.id.teddybear1);
        img10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), TeddyBear.class);
                startActivity(intent);
            }
        });
        ImageView img11=(ImageView) findViewById(R.id.nerfgun1);
        img11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), NerfGun.class);
                startActivity(intent);
            }
        });
        ImageView img12=(ImageView) findViewById(R.id.barbie1);
        img12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Barbie.class);
                startActivity(intent);
            }
        });
        ImageView cart1 = findViewById(R.id.cart1);
        cart1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Cart.class);
                startActivity(intent);
            }
        });
    }
}