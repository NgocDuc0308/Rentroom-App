package com.example.rentroom.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentroom.R;
import com.example.rentroom.model.User;

import java.util.ArrayList;

public class AdapterMangeAccount extends RecyclerView.Adapter<AdapterMangeAccount.viewHolder> {

    ArrayList<User> userArrayList;
    AccountListener accountListener;

    public AdapterMangeAccount(ArrayList<User> userArrayList, AccountListener accountListener) {
        this.userArrayList = userArrayList;
        this.accountListener = accountListener;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_item_account, parent, false);
        return new AdapterMangeAccount.viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {

        User user = userArrayList.get(position);
        holder.tvNameUser.setText(user.getName());
        holder.tvMobile.setText(user.getMobile());
        holder.edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                accountListener.onClick(user);
            }
        });


    }

    @Override
    public int getItemCount() {
        return userArrayList.size();
    }

    public static class viewHolder extends RecyclerView.ViewHolder {

        TextView tvNameUser, tvMobile;
        LinearLayout edit;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            tvNameUser = itemView.findViewById(R.id.nameUser);
            tvMobile = itemView.findViewById(R.id.mobile);
            edit = itemView.findViewById(R.id.editUser);


        }
    }

    public interface AccountListener {
        void onClick(User user);
    }
}
