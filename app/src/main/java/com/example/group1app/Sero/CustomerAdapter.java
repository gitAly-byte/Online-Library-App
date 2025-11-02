package com.example.group1app.Sero;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.group1app.ContactActivity;
import com.example.group1app.R;

import java.util.ArrayList;

public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.MyViewHolder> {
    MyDB db;
    private Context context;
    private ArrayList<String> itemName, itemPrice;

    public CustomerAdapter(Context context, ArrayList<String> itemName, ArrayList<String> itemPrice) {
        this.context = context;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    @NonNull
    @Override
    public CustomerAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.data_row, parent, false);
        return new MyViewHolder(view, context);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomerAdapter.MyViewHolder myViewHolder, int position) {
        if (position != RecyclerView.NO_POSITION) {
            myViewHolder.txtItemName.setText(String.valueOf(itemName.get(position)));
            myViewHolder.txtItemPrice.setText(String.valueOf(itemPrice.get(position)));
        }
    }

    @Override
    public int getItemCount() {
        return itemName.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        Context context;
        Button btnToBuy, btnToBuy2;
        TextView txtItemName, txtItemPrice;

        public MyViewHolder(@NonNull View itemView, Context context) {
            super(itemView);
            db = new MyDB(context.getApplicationContext());
            txtItemName = itemView.findViewById(R.id.txtItemName);
            txtItemPrice = itemView.findViewById(R.id.txtItemPrice);
            btnToBuy2 = itemView.findViewById(R.id.btnToBuy2);
            btnToBuy = itemView.findViewById(R.id.btnToBuy);
            btnToBuy.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        itemName.remove(position);
                        itemPrice.remove(position);
                        db.removeFromCartDatabase(String.valueOf(txtItemName.getText()));
                        notifyItemRemoved(position);
                        Toast.makeText(context, "Item removed from the Cart", Toast.LENGTH_SHORT).show();
                    }
                }
            });
            btnToBuy2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                        Intent intent = new Intent(context.getApplicationContext(), ContactActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(intent);
                    }

            });

        }
    }
}
