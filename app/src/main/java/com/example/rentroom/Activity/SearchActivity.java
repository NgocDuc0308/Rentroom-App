package com.example.rentroom.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;

import com.example.rentroom.Adapter.AdapterSearch;
import com.example.rentroom.R;
import com.example.rentroom.model.Room;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class SearchActivity extends AppCompatActivity {
    FrameLayout btnBack;
    String endPoint = "DataRentRoom/Room";
    RecyclerView Search;
    AdapterSearch adapterSearch;

    EditText tvSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        btnBack = findViewById(R.id.btnBack);
        tvSearch = findViewById(R.id.tvSearch);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        Search = findViewById(R.id.rcSeach);
        Search.setLayoutManager(new LinearLayoutManager(this));


        tvSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Search(s.toString().toUpperCase());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

    }


    private void Search(String s) {
        FirebaseRecyclerOptions<Room> options =
                new FirebaseRecyclerOptions.Builder<Room>()
                        .setQuery(FirebaseDatabase.getInstance()
                                .getReference().child(endPoint).orderByChild("nameHotel").startAt(s).endAt(s + "\uf8ff"), Room.class)
                        .build();
        adapterSearch = new AdapterSearch(options);
        adapterSearch.startListening();
        Search.setAdapter(adapterSearch);

    }
}