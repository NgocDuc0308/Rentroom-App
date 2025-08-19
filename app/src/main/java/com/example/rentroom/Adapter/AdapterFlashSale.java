package com.example.rentroom.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.rentroom.HomePage.DetailActivity;
import com.example.rentroom.R;
import com.example.rentroom.model.Room;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class AdapterFlashSale extends RecyclerView.Adapter<AdapterFlashSale.viewHolder> {


    ArrayList<Room> flashSaleArrayList;
    FirebaseDatabase fDatabase;
    Context context;

    public AdapterFlashSale(ArrayList<Room> flashSaleArrayList, Context context) {
        this.flashSaleArrayList = flashSaleArrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_item_room_flash_sale, parent, false);
        return new AdapterFlashSale.viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Room room = flashSaleArrayList.get(position);
        fDatabase = FirebaseDatabase.getInstance();
        holder.tvNameHotel.setText(room.getNameHotel());
        holder.tvDiscount.setText(room.getMoneyMonth());
        holder.tvMoney.setText(room.getMoney());
        holder.tvLocation.setText(room.getLocation());

        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("detail", room.getIdRoom());
            context.startActivity(intent);
        });

        Glide.with(holder.itemView.getContext()).load(room.getImg()).into(holder.img);


    }

    @Override
    public int getItemCount() {
        return flashSaleArrayList.size();
    }

    public static class viewHolder extends RecyclerView.ViewHolder {

        ImageView img;
        TextView tvNameHotel, tvDiscount, tvMoney, tvLocation;


        public viewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgRoom);
            tvNameHotel = itemView.findViewById(R.id.tvNameHotel);
            tvDiscount = itemView.findViewById(R.id.tvMoneyMonth);
            tvMoney = itemView.findViewById(R.id.tvMoney);
            tvLocation = itemView.findViewById(R.id.tvLocation);


        }
    }
}
