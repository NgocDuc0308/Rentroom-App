package com.example.rentroom.Activity.Admin;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentroom.Activity.PaymentActivity;
import com.example.rentroom.Adapter.AdapterMangeAccount;
import com.example.rentroom.R;
import com.example.rentroom.model.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ManageAccountActivity extends AppCompatActivity implements AdapterMangeAccount.AccountListener {

    FirebaseDatabase database;
    DatabaseReference dRestaurant;
    String endPoint = "user";
    ArrayList<User> userArrayList;

    FrameLayout btnBack;
    AdapterMangeAccount adapterMangeAccount;

    RecyclerView rcAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_account);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(view -> finish());

        database = FirebaseDatabase.getInstance();
        dRestaurant = database.getReference();

        rcAccount = findViewById(R.id.rcAccount);

        userArrayList = new ArrayList<>();

        adapterMangeAccount = new AdapterMangeAccount(userArrayList, this);
        rcAccount.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        rcAccount.addItemDecoration(new DividerItemDecoration(this, LinearLayout.VERTICAL));
        rcAccount.setAdapter(adapterMangeAccount);
        Query qProduct = dRestaurant.child(endPoint);
        qProduct.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                userArrayList.clear();

                if (snapshot.exists()) {
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        User user = dataSnapshot.getValue(User.class);
                        if (user.getRole().equals("user")) {
                            userArrayList.add(user);
                        }
                    }
                }
                adapterMangeAccount.notifyDataSetChanged();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });

    }

    @Override
    public void onClick(User user) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.edit_info_user);
        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        TextInputEditText tvUserName = dialog.findViewById(R.id.tvUserName);
        TextInputEditText tvSdt = dialog.findViewById(R.id.tvSDT);
        AppCompatButton btnSave = dialog.findViewById(R.id.btnSave);


        tvUserName.setText(user.getName());
        tvSdt.setText(user.getMobile());
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!tvUserName.getText().toString().isEmpty() || !tvSdt.getText().toString().isEmpty()) {
                    Map<String, Object> userInfo = new HashMap<>();
                    userInfo.put("name", tvUserName.getText().toString());
                    userInfo.put("mobile", tvSdt.getText().toString());
                    database.getReference().child(endPoint).child(user.getId()).updateChildren(userInfo).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            dialog.dismiss();
                            Toast.makeText(ManageAccountActivity.this, "Chỉnh sửa thành công", Toast.LENGTH_LONG).show();
                            recreate();
                        }
                    });
                }
            }
        });


    }
}