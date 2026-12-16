package com.example.BloodBank;

import android.os.Bundle;

import java.util.ArrayList;

public class UserRequestsActivity extends RecordsActivity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setup(R.string.my_requests);
        load();
    }

    @Override
    void load() {
        listState.loading();
        String uid = getSharedPreferences("BloodBankPrefs", MODE_PRIVATE).getString("uid", null);
        if (uid == null) {
            finish();
            return;
        }
        BloodBankService.loadRequestsForUser(uid, new DatabaseHelper.DbCallback<ArrayList<BloodBankService.RequestItem>>() {
            @Override
            public void onSuccess(ArrayList<BloodBankService.RequestItem> result) {
                listState.empty(R.string.empty_requests);
                list.setAdapter(RecordAdapter.requests(UserRequestsActivity.this, result));
            }

            @Override
            public void onFailure(Exception e) {
                listState.error();
            }
        });
    }
}
