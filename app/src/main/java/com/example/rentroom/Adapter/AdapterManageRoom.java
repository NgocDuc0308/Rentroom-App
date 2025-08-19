package com.example.rentroom.Adapter;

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

import java.util.ArrayList;

public class AdapterManageRoom extends RecyclerView.Adapter<AdapterManageRoom.viewHolder> {

    ArrayList<Room> rooms;

    public AdapterManageRoom(ArrayList<Room> rooms) {
        this.rooms = rooms;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_item_room, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Room room = rooms.get(position);
        holder.tvNameHotel.setText(room.getNameHotel());
        holder.tvLocation.setText(room.getLocation());
        holder.tvMoneyDay.setText(room.getMoney());
        holder.tvMoneyMonth.setText(room.getMoneyMonth());

        Glide.with(holder.itemView.getContext()).load(room.getImg()).into(holder.imageView);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(v.getContext(), DetailActivity.class);
                intent.putExtra("detail", room.getIdRoom());
                holder.itemView.getContext().startActivity(intent);

            }
        });


    }

    @Override
    public int getItemCount() {
        return rooms.size();
    }

    static class viewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView tvNameHotel, tvMoneyMonth, tvMoneyDay, tvLocation;


        public viewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imgRoom);
            tvNameHotel = itemView.findViewById(R.id.tvNameHotel);
            tvMoneyDay = itemView.findViewById(R.id.tvMoney);
            tvMoneyMonth = itemView.findViewById(R.id.tvMoneyMonth);
            tvLocation = itemView.findViewById(R.id.tvLocation);

        }
    }
}
