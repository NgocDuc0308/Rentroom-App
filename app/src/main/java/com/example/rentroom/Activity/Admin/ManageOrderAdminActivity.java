package com.example.rentroom.Activity.Admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.example.rentroom.Adapter.AdapterManageOrderAdmin;
import com.example.rentroom.Adapter.AdapterMangeAccount;
import com.example.rentroom.R;
import com.example.rentroom.model.Order;
import com.example.rentroom.model.User;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ManageOrderAdminActivity extends AppCompatActivity {

    RecyclerView rcOrder;
    ArrayList<Order> orderArrayList;
    AdapterManageOrderAdmin adapterManageOrderAdmin;
    String endPoint = "order";
    FirebaseDatabase database;
    DatabaseReference dRestaurant;
    FrameLayout btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_order_admin);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(view -> finish());
        rcOrder = findViewById(R.id.rcOrder);
        database = FirebaseDatabase.getInstance();
        dRestaurant = database.getReference();

        orderArrayList = new ArrayList<>();

        adapterManageOrderAdmin = new AdapterManageOrderAdmin(orderArrayList);
        rcOrder.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        rcOrder.addItemDecoration(new DividerItemDecoration(this, LinearLayout.VERTICAL));
        rcOrder.setAdapter(adapterManageOrderAdmin);
        Query qProduct = dRestaurant.child(endPoint);
        qProduct.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                orderArrayList.clear();

                if (snapshot.exists()) {
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        Order user = dataSnapshot.getValue(Order.class);
                        orderArrayList.add(user);
                    }
                }
                adapterManageOrderAdmin.notifyDataSetChanged();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });

    }
}