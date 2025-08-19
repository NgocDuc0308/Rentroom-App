package com.example.rentroom.HomePage;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.MenuItem;

import com.example.rentroom.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setBackground(null);


        display(R.id.mnuHome);
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                display(item.getItemId());
                return true;
            }
        });
    }

    void display(int id) {
        Fragment fragment = null;
        switch (id) {
            case R.id.mnuHome:
                fragment = new HomeFragment();
                break;
//            case R.id.mnuSuggest:
//                fragment = new SuggestFragment();
//                break;
            case R.id.mnuReward:
                fragment = new RewardFragment();
                break;
            case R.id.mnuProfile:
                fragment = new AccountFragment();
                break;
        }
//        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
//        ft.replace(R.id.content, fragment);
//        ft.commit();
//
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction().replace(R.id.content, fragment);
        ft.commit();

    }
}