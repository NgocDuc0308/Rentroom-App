package com.example.rentroom.HomePage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;

import com.example.rentroom.R;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class AddRewardActivity extends AppCompatActivity {


    EditText tvTitle, tvDescription, tvDiscount;

    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;
    Button btnAdd;
    String endPoint = "Reward";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_reward);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnAdd = findViewById(R.id.btnAdd);


        tvTitle = findViewById(R.id.tvTitleReward);
        tvDescription = findViewById(R.id.descriptionText);
        tvDiscount = findViewById(R.id.tvDiscount);

        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addReward();
            }
        });

    }

    void addReward() {
        if (areEditTextFilled()) {
            ProgressDialog dialog = ProgressDialog.show(this, "",
                    "Đang tải lên", true);

            dialog.show();
            String key = firebaseDatabase.getReference().child(endPoint).push().getKey();
            Map<String, Object> reward = new HashMap<>();
            reward.put("description", tvDescription.getText().toString());
            reward.put("discount", tvDiscount.getText().toString());
            reward.put("title", tvTitle.getText().toString());
            reward.put("status", 1);
            reward.put("idReward", key);
            databaseReference = firebaseDatabase.getReference().child(endPoint).child(key);

            databaseReference.setValue(reward, new DatabaseReference.CompletionListener() {
                @Override
                public void onComplete(@Nullable DatabaseError error, @NonNull DatabaseReference ref) {
                    dialog.dismiss();
                    finish();
                }
            });

        }

    }

    private boolean areEditTextFilled() {
        if (tvDescription == null || tvDescription.getText().toString().trim().isEmpty()) {
            tvDescription.setError("Vui lòng nhập ");
            return false;
        }
        if (tvDiscount == null || tvDiscount.getText().toString().trim().isEmpty()) {
            tvDiscount.setError("Vui lòng nhập ");
            return false;
        }
        if (tvTitle == null || tvTitle.getText().toString().trim().isEmpty()) {
            tvTitle.setError("Vui lòng nhập ");
            return false;
        }
        return true;

    }
}