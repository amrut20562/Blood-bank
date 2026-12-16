package com.example.BloodBank;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class InventoryManagementActivity extends AppCompatActivity {
    Spinner bloodSpinner;
    EditText quantityInput, expiryInput;
    String adminUid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory);
        findViewById(R.id.back).setOnClickListener(v -> finish());
        adminUid = getSharedPreferences("BloodBankPrefs", MODE_PRIVATE).getString("uid", "");
        bloodSpinner = findViewById(R.id.Spinner_blood_group);
        quantityInput = findViewById(R.id.quantity);
        expiryInput = findViewById(R.id.expiry);
        findViewById(R.id.add).setOnClickListener(v -> addInventory());
        findViewById(R.id.remove).setOnClickListener(v -> removeInventory());
    }

    private void addInventory() {
        String bloodGroup = bloodSpinner.getSelectedItem().toString();
        int quantity = ValidationUtils.parsePositiveQuantity(quantityInput.getText().toString());
        String expiryDate = expiryInput.getText().toString().trim();
        if (quantity <= 0 || !expiryDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
            Toast.makeText(this, "Enter valid quantity and expiry date", Toast.LENGTH_SHORT).show();
            return;
        }
        BloodBankService.addManualInventory(adminUid, bloodGroup, quantity, expiryDate, callback("Inventory added"));
    }

    private void removeInventory() {
        String bloodGroup = bloodSpinner.getSelectedItem().toString();
        int quantity = ValidationUtils.parsePositiveQuantity(quantityInput.getText().toString());
        if (quantity <= 0) {
            Toast.makeText(this, "Enter valid quantity", Toast.LENGTH_SHORT).show();
            return;
        }
        BloodBankService.removeManualInventory(adminUid, bloodGroup, quantity, callback("Inventory removed"));
    }

    private DatabaseHelper.DbCallback<Boolean> callback(String message) {
        return new DatabaseHelper.DbCallback<Boolean>() {
            @Override
            public void onSuccess(Boolean result) {
                Toast.makeText(InventoryManagementActivity.this, message, Toast.LENGTH_SHORT).show();
                quantityInput.setText("");
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(InventoryManagementActivity.this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        };
    }
}
