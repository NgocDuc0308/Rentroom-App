package com.example.rentroom.Login;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.rentroom.Login.singleton.AuthManager;
import com.example.rentroom.R;
import com.example.rentroom.Register.RegisterActivity;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    AutoCompleteTextView codeMCC;
    TextView signUpText;
    TextInputEditText phone, password;
    Button loginButton;
    FrameLayout btnBack;
    AuthManager authManager; // Dùng singleton

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        authManager = AuthManager.getInstance(); // Lấy thể hiện của singleton

        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(view -> finish());

        codeMCC = findViewById(R.id.auto);
        setFlag(R.drawable.flag_vn);

        signUpText = findViewById(R.id.signUpText);
        signUpText.setText(Html.fromHtml(getString(R.string.message_not_account)));
        signUpText.setMovementMethod(LinkMovementMethod.getInstance());

        phone = findViewById(R.id.editTextPhone);
        password = findViewById(R.id.editTextPassword);
        loginButton = findViewById(R.id.loginButton);

        signUpText.setOnClickListener(view -> {
            startActivity(new Intent(view.getContext(), RegisterActivity.class));
        });

        loginButton.setOnClickListener(view -> {
            authManager.login(this, phone.getText().toString(), password.getText().toString());
        });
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
