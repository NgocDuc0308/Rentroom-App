package com.example.rentroom.Adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentroom.R;

public class AdapterManageOrder {


    public static class viewHolder extends RecyclerView.ViewHolder {

        ImageView img;
        TextView tvNameHotel, tvTimeDisscount, tvMoney, tvLocation;


        public viewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgRoom);
            tvNameHotel = itemView.findViewById(R.id.tvNameHotel);
            tvTimeDisscount = itemView.findViewById(R.id.tvTime);
            tvMoney = itemView.findViewById(R.id.tvMoney);
            tvLocation = itemView.findViewById(R.id.tvLocation);


        }
    }
}
