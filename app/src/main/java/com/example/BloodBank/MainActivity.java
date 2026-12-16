package com.example.BloodBank;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (getSharedPreferences("BloodBankPrefs", MODE_PRIVATE).getString("uid", null) == null) {
            startActivity(new Intent(this, Login.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);
        BottomNavigationView navigation = findViewById(R.id.navigation);
        navigation.setOnItemReselectedListener(item -> {});
        navigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.donors) show(new Fragment_searchDoner());
            else if (id == R.id.profile) show(new Fragment_profile());
            else show(new FragmentBoodInfo());
            return true;
        });
        if (state == null) show(new FragmentBoodInfo());
    }

    private void show(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.data_display_layout, fragment)
                .commit();
    }
}
