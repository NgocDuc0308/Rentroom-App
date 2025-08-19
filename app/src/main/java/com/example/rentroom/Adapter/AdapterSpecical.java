package com.example.rentroom.Adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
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

public class AdapterSpecical extends RecyclerView.Adapter<AdapterSpecical.viewHolder> {


    ArrayList<Room> specialArrayList;
    FirebaseDatabase fDatabase;
    Context context;

    public AdapterSpecical(ArrayList<Room> specialArrayList, Context context) {
        this.specialArrayList = specialArrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_item_room_speical, parent, false);
        return new AdapterSpecical.viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Room special = specialArrayList.get(position);
        fDatabase = FirebaseDatabase.getInstance();
//        StorageReference storageReference =
//                FirebaseStorage.getInstance().getReference();
//        StorageReference flashSaleImg = storageReference.child("special/" +
//                special.getImg());
//
//        flashSaleImg.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
//            @Override
//            public void onSuccess(Uri uri) {
//                Picasso.get().load(uri).into(holder.img);
//            }
//        });


        if (!special.getNameHotel().equals("")) {
            holder.tvNameHotel.setText(special.getNameHotel());
        }

        if (!special.getTimeDiscount().equals("")) {
            holder.tvTimeDisscount.setText(special.getTimeDiscount());
        }
        holder.tvMoney.setText(special.getMoney());
        holder.tvLocation.setText(special.getLocation());
        Glide.with(holder.itemView.getContext()).load(special.getImg()).into(holder.img);
        Log.d("TAG", "onBindViewHolder: "+special.getImg());

        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("detail", special.getIdRoom());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return specialArrayList.size();
    }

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
