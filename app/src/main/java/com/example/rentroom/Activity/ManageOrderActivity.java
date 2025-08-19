package com.example.rentroom.Activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.rentroom.HomePage.InfoRoomActivity;
import com.example.rentroom.R;
import com.example.rentroom.model.Order;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ManageOrderActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    ArrayList<Order> orderArrayList;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;
    FirebaseAuth firebaseAuth;
    FrameLayout btnBack;

    @Override
    protected void onRestart() {
        super.onRestart();
        recreate();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_order);
        recyclerView = findViewById(R.id.rcOrder);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(view -> finish());
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference();
        firebaseAuth = FirebaseAuth.getInstance();
        orderArrayList = new ArrayList<>();
        String uid = firebaseAuth.getCurrentUser().getUid();

        Query qProduct = databaseReference.child("order");
        qProduct.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                orderArrayList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    if (dataSnapshot.exists()) {
                        Order order = dataSnapshot.getValue(Order.class);
                        Log.d("TAG", "onDataChange: " + order.getStatus());
                        Log.d("TAG", "onDataChange: " + uid + "iduser:" + order.getIdUser());
                        if (order.getIdUser().equalsIgnoreCase(uid)) {
                            orderArrayList.add(order);
                        }
                    }
                }


                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                    @Override
                    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                        return new ViewHolder(getLayoutInflater().inflate(R.layout.layout_item_order, parent, false));
                    }

                    @Override
                    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                        ViewHolder viewHolder = (ViewHolder) holder;
                        Order order = orderArrayList.get(position);
                        if (order != null) {
                            Glide.with(holder.itemView.getContext()).load(order.getImg()).into(viewHolder.img);

                            viewHolder.tvNameHotel.setText(order.getNameHotel());
                            viewHolder.tvMoney.setText(order.getTotal());
                            viewHolder.tvDescribe.setText(order.getDescription());

                            if (order.getStatus() != 1) {
                                viewHolder.status.setText("Đã huỷ");
                                viewHolder.itemView.setEnabled(false);
                            }

                            viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(v.getContext(), InfoRoomActivity.class);
                                    intent.putExtra("detail", order);
                                    viewHolder.itemView.getContext().startActivity(intent);
                                }
                            });
                        }


                    }

                    @Override
                    public int getItemCount() {
                        return orderArrayList.size();
                    }

                    class ViewHolder extends RecyclerView.ViewHolder {
                        final ImageView img;
                        final TextView tvNameHotel;
                        final TextView tvMoney;
                        final TextView tvDescribe;
                        final TextView status;


                        ViewHolder(android.view.View itemView) {
                            super(itemView);
                            img = itemView.findViewById(R.id.imgRoom);
                            tvNameHotel = itemView.findViewById(R.id.tvNameHotel);
                            tvDescribe = itemView.findViewById(R.id.descriptionText);
                            tvMoney = itemView.findViewById(R.id.tvMoney);
                            status = itemView.findViewById(R.id.status);
                        }
                    }
                };
                LinearLayoutManager layoutManager = new LinearLayoutManager(ManageOrderActivity.this, LinearLayoutManager.VERTICAL, false);
                recyclerView.setLayoutManager(layoutManager);
                recyclerView.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
}