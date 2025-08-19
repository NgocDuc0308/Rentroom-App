package com.example.rentroom.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.rentroom.R;
import com.example.rentroom.model.Order;

import java.util.ArrayList;

public class AdapterManageOrderAdmin extends RecyclerView.Adapter<AdapterManageOrderAdmin.viewHolder> {

    ArrayList<Order> orderArrayList;

    public AdapterManageOrderAdmin(ArrayList<Order> orderArrayList) {
        this.orderArrayList = orderArrayList;
    }

    @NonNull
    @Override
    public AdapterManageOrderAdmin.viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_item_order_admin, parent, false);
        return new AdapterManageOrderAdmin.viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterManageOrderAdmin.viewHolder holder, int position) {
        Order order = orderArrayList.get(position);
        holder.tvNameHotel.setText(order.getNameHotel());
        holder.tvMobile.setText(order.getMobile());
        holder.tvMoney.setText(order.getTotal());
        holder.tvDescribe.setText(order.getDescription());
        holder.tvNameUser.setText(order.getNameUser());
        holder.tvPTTT.setText(order.getPttt());
        if (order.getStatus() != 1) {
            holder.tvStatus.setText("Khách đã huỷ đặt");
        }
        holder.tvDayStart.setText(order.getDayStart());
        holder.tvDayEnd.setText(order.getDayEnd());

        Glide.with(holder.itemView.getContext()).load(order.getImg()).into(holder.img);

    }

    @Override
    public int getItemCount() {
        return orderArrayList.size();
    }

    public static class viewHolder extends RecyclerView.ViewHolder {

        ImageView img;
        TextView tvNameHotel, tvMobile, tvMoney, tvDescribe, tvNameUser, tvPTTT, tvStatus, tvDayStart, tvDayEnd;


        public viewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgRoom);
            tvNameHotel = itemView.findViewById(R.id.tvNameHotel);
            tvMobile = itemView.findViewById(R.id.tvMobile);
            tvMoney = itemView.findViewById(R.id.tvMoney);
            tvDescribe = itemView.findViewById(R.id.descriptionText);
            tvNameUser = itemView.findViewById(R.id.nameUser);
            tvPTTT = itemView.findViewById(R.id.tvPTTT);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvDayEnd = itemView.findViewById(R.id.tvEndTime);
            tvDayStart = itemView.findViewById(R.id.tvTimeStart);


        }
    }
}
