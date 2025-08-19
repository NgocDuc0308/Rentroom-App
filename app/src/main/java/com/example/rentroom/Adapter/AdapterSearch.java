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
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;


public class AdapterSearch extends FirebaseRecyclerAdapter<Room, AdapterSearch.ViewHolder> {
    public AdapterSearch(@NonNull FirebaseRecyclerOptions<Room> options) {
        super(options);
    }

    @Override
    protected void onBindViewHolder(@NonNull ViewHolder holder, int position, @NonNull Room model) {
        holder.name.setText(model.getNameHotel());
        holder.money.setText(model.getMoney());
        holder.moneyMonth.setText(model.getMoneyMonth());

        Glide.with(holder.img.getContext()).load(model.getImg()).into(holder.img);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(v.getContext(), DetailActivity.class);
                intent.putExtra("detail", model.getIdRoom());
                holder.itemView.getContext().startActivity(intent);
            }
        });
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_item_suggest, parent, false);
        return new ViewHolder(view);
    }


    class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name, money, moneyMonth;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgRoom);
            name = itemView.findViewById(R.id.tvNameHotel);
            money = itemView.findViewById(R.id.tvMoney);
            moneyMonth = itemView.findViewById(R.id.tvMoneyMonth);

        }
    }
}
