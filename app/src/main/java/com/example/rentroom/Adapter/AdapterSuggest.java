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

public class AdapterSuggest extends RecyclerView.Adapter<AdapterSuggest.viewHolder> {


    ArrayList<Room> suggestArrayList;
    FirebaseDatabase fDatabase;
    Context context;
    int type;
    // 1 home
    // 2 suggest

    public AdapterSuggest(ArrayList<Room> suggestArrayList, Context context, int type) {
        this.suggestArrayList = suggestArrayList;
        this.context = context;
        this.type = type;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (type == 1) {
            view = LayoutInflater.from(context).inflate(R.layout.layout_item_room_suggest, parent, false);
        } else {
            view = LayoutInflater.from(context).inflate(R.layout.layout_item_suggest, parent, false);
        }
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Room flashSale = suggestArrayList.get(position);
        fDatabase = FirebaseDatabase.getInstance();
//        StorageReference storageReference =
//                FirebaseStorage.getInstance().getReference();
//        StorageReference flashSaleImg = storageReference.child("flashSale/" +
//                flashSale.getImg());
//
//        flashSaleImg.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
//            @Override
//            public void onSuccess(Uri uri) {
//                Picasso.get().load(uri).into(holder.img);
//            }
//        });


        if (type == 1) {
            if (!flashSale.getNameHotel().equals("")) {
                holder.tvNameHotel.setText(flashSale.getNameHotel());
            }
            holder.tvDiscount.setText(flashSale.getMoneyMonth());
            holder.tvMoney.setText(flashSale.getMoney());
            holder.tvLocation.setText(flashSale.getLocation());
            Glide.with(holder.itemView.getContext()).load(flashSale.getImg()).into(holder.img);
        }
        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("detail", flashSale.getIdRoom());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return suggestArrayList.size();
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
