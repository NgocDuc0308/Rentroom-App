package com.example.rentroom.Activity.Admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.example.rentroom.Adapter.AdapterManageRoom;
import com.example.rentroom.HomePage.Update;
import com.example.rentroom.R;
import com.example.rentroom.model.Room;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ManageRoomActivity extends AppCompatActivity {

    FirebaseDatabase firebaseDatabase;
    String endPoint = "DataRentRoom/Room";
    ArrayList<Room> roomArrayList;

    AdapterManageRoom adapterManageRoom;
    RecyclerView recyclerView;
    DatabaseReference databaseReference;

    FrameLayout btnBack;

    FloatingActionButton floatingActionButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_room);
        floatingActionButton = findViewById(R.id.btnAdd);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference();
        recyclerView = findViewById(R.id.idRoom);
        roomArrayList = new ArrayList<>();
        adapterManageRoom = new AdapterManageRoom(roomArrayList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        recyclerView.setAdapter(adapterManageRoom);

        Query query = databaseReference.child(endPoint);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    roomArrayList.clear();
                    Log.d("TAG", "onDataChange: " + snapshot.getChildren());
                    for (DataSnapshot roomSnapshot : snapshot.getChildren()) {
                        Room room = roomSnapshot.getValue(Room.class);
                        if (room.getStatus() == 1) {
                            roomArrayList.add(room);
                        }
                    }
                    adapterManageRoom.notifyDataSetChanged();
                } else {
                    Log.d("null", "onDataChange: " + snapshot.getChildren());

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(v.getContext(), Update.class));
            }
        });

    }
}