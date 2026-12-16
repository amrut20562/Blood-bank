package com.example.BloodBank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!"admin".equals(getSharedPreferences("BloodBankPrefs", MODE_PRIVATE).getString("role", "user"))) {
            Toast.makeText(this, "Admin access required", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_admin);
        findViewById(R.id.requests).setOnClickListener(v ->
                startActivity(new Intent(this, RequestManagementActivity.class)));
        findViewById(R.id.donations).setOnClickListener(v ->
                startActivity(new Intent(this, DonationHistoryActivity.class)));
        findViewById(R.id.inventory).setOnClickListener(v ->
                startActivity(new Intent(this, InventoryManagementActivity.class)));
        findViewById(R.id.logout).setOnClickListener(v -> {
            new FireManager().user_logout(this);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!isFinishing()) Overview.refresh(findViewById(android.R.id.content));
    }
}
