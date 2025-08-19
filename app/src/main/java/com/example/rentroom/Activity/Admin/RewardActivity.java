package com.example.rentroom.Activity.Admin;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentroom.Adapter.RewardAdapter;
import com.example.rentroom.HomePage.AddRewardActivity;
import com.example.rentroom.R;
import com.example.rentroom.model.Rewards;
import com.example.rentroom.model.Room;
import com.example.rentroom.model.User;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RewardActivity extends AppCompatActivity {
    private RecyclerView recyclerViewRewards;
    private RewardAdapter rewardAdapter;
    private List<Rewards> rewardList;
    FirebaseDatabase fDatabase;
    DatabaseReference databaseReference;

    FrameLayout btnBack;

    FloatingActionButton btnAdd;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reward);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v ->
                finish());

        btnAdd = findViewById(R.id.btnAdd);
        rewardList = new ArrayList<>();
        recyclerViewRewards = findViewById(R.id.recyclerViewRewards);
        recyclerViewRewards.setLayoutManager(new LinearLayoutManager(this));
        fDatabase = FirebaseDatabase.getInstance();
        databaseReference = fDatabase.getReference();
        auth = FirebaseAuth.getInstance();

        Query qSpecial = databaseReference.child("Reward");
        qSpecial.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                rewardList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Rewards room = dataSnapshot.getValue(Rewards.class);
                    if (room.getStatus() != null && room.getStatus() == 1) {
                        rewardList.add(room);
                    }
                }

                rewardAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });

        rewardAdapter = new RewardAdapter(rewardList);
        recyclerViewRewards.setAdapter(rewardAdapter);

        fDatabase.getReference().child("user").child(Objects.requireNonNull(auth.getUid())).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    User user = snapshot.getValue(User.class);
                    if (user.getRole().equalsIgnoreCase("user")) {
                        btnAdd.setVisibility(View.GONE);
                    } else {
                        btnAdd.setVisibility(View.VISIBLE);
                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(v.getContext(), AddRewardActivity.class));
            }
        });

    }
}