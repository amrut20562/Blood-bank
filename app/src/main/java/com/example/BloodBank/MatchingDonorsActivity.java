package com.example.BloodBank;

import android.os.Bundle;

import java.util.ArrayList;

public class MatchingDonorsActivity extends RecordsActivity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        boolean emergency = getIntent().getBooleanExtra("is_emergency", false);
        setup(emergency ? R.string.urgent_matches : R.string.matches);
        if (emergency) describe(R.string.emergency_note);
        load();
    }

    @Override
    void load() {
        listState.loading();
        String group = getIntent().getStringExtra("blood_group");
        String city = getIntent().getStringExtra("city");
        BloodBankService.findCompatibleDonors(group, city == null ? "" : city,
                new DatabaseHelper.DbCallback<ArrayList<Model_Donor>>() {
            @Override
            public void onSuccess(ArrayList<Model_Donor> result) {
                listState.empty(R.string.no_matches);
                list.setAdapter(new CustomAdapter(MatchingDonorsActivity.this, result));
            }

            @Override
            public void onFailure(Exception e) {
                listState.error();
            }
        });
    }
}
