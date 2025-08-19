package com.example.rentroom.Register;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.AutoCompleteTextView;
import android.widget.FrameLayout;
import android.widget.Toast;

import com.example.rentroom.R;
import com.example.rentroom.model.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RegisterActivity extends AppCompatActivity {
    AutoCompleteTextView codeMCC;

    AppCompatButton registerButton;

    TextInputEditText tvSdt, tvName, tvPassword, tvEmail;
    FrameLayout btnBack;

    FirebaseAuth fAuth;
    FirebaseDatabase fDatabase;
    String userID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        codeMCC = findViewById(R.id.auto);
        setFlag(R.drawable.flag_vn);

        registerButton = findViewById(R.id.registerButton);

        btnBack = findViewById(R.id.btnBack);
        tvSdt = findViewById(R.id.editTextPhone);
        tvName = findViewById(R.id.tvYourName);
        tvPassword = findViewById(R.id.editPassword);
        tvEmail = findViewById(R.id.tvEmail);
        fAuth = FirebaseAuth.getInstance();
        fDatabase = FirebaseDatabase.getInstance();

        registerButton.setOnClickListener(view -> {
            register();
        });
        btnBack.setOnClickListener(view -> {
            finish();
        });

    }

    void options() {

    }

    PhoneAuthProvider.OnVerificationStateChangedCallbacks mCallbacks;

    private void register() {
        FirebaseAuth.getInstance().getFirebaseAuthSettings()
                .setAppVerificationDisabledForTesting(true);
        fAuth.setLanguageCode("vn");

        ProgressDialog dialog = new ProgressDialog(this, R.style.CustomProgressDialog);
        dialog.show();
        String mobile = tvSdt.getText().toString();
        String userName = tvName.getText().toString();
        String password = tvPassword.getText().toString();
        String email = tvEmail.getText().toString();

        if (password.length() >= 6) {
            fAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()) {
                        Toast.makeText(RegisterActivity.this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                        userID = fAuth.getCurrentUser().getUid();
                        DatabaseReference fdb = fDatabase.getReference();
                        Map<String, Object> user = new HashMap<>();
                        Map<String, Object> reward = new HashMap<>();
                        reward.put("coupon", 0);
                        reward.put("point", 0);
                        reward.put("stamp", 0);


                        user.put("name", userName);
                        user.put("passWord", password);
                        user.put("mobile", mobile);
                        user.put("email", email);
                        user.put("role", "user");
                        user.put("reward", reward);


                        fdb.child("user").child(userID).setValue(user).addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> voidTask) {
                                voidTask.addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        dialog.dismiss();
                                        Intent intent = new Intent();
                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                        finish();
//                                        User user = new User(userName, password, mobile,"");
//                                        String id = task.getResult().getUser().getUid();
//                                        fDatabase.getReference().child("user").child(id).setValue(user);
//                                        Log.d("TAG", "onSuccess: "+reward);
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        Log.d("TAG", "onFailure: " + e.getMessage());
                                        Toast.makeText(RegisterActivity.this, "Đăng ký thất bại", Toast.LENGTH_SHORT).show();
                                    }
                                });
//                                if (voidTask.isSuccessful()) {
//                                    dialog.dismiss();
//                                    User user = new User(userName, password, mobile);
//                                    String id = task.getResult().getUser().getUid();
//                                    fDatabase.getReference().child("user").child(id).setValue(user);
//                                    finish();
//                                }
                            }
                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Log.d("TAG", "onFailure: " + e.getMessage());
                                Toast.makeText(RegisterActivity.this, "Đăng ký thất bại", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                }
            }).addOnFailureListener(new OnFailureListener() {
                @Override
                public void onFailure(@NonNull Exception e) {
                    Log.d("TAG", "onFailure: " + e.getMessage());
                    Toast.makeText(RegisterActivity.this, "Đăng ký thất bại", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            Toast.makeText(this, "Mật khẩu phải trên 6 ký tự", Toast.LENGTH_SHORT).show();
        }


    }


    void setFlag(int flagResId) {
        Drawable drawable = ContextCompat.getDrawable(this, flagResId);
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();

        int size = codeMCC.getLineHeight() / 2;
        Drawable d = new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(bitmap, size, size, true));

        Drawable drawableDown = ContextCompat.getDrawable(this, R.drawable.arrow_down_24);

        codeMCC.setCompoundDrawablesRelativeWithIntrinsicBounds(d, null, drawableDown, null);
        codeMCC.setCompoundDrawablePadding(10);
    }
}