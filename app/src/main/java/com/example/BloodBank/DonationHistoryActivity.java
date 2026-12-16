package com.example.BloodBank;

import android.os.Bundle;

import java.util.ArrayList;

public class DonationHistoryActivity extends RecordsActivity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setup(R.string.history);
        load();
    }

    @Override
    void load() {
        listState.loading();
        BloodBankService.loadDonationHistory(new DatabaseHelper.DbCallback<ArrayList<BloodBankService.DonationItem>>() {
            @Override
            public void onSuccess(ArrayList<BloodBankService.DonationItem> result) {
                listState.empty(R.string.empty_history);
                list.setAdapter(RecordAdapter.donations(DonationHistoryActivity.this, result));
            }

            @Override
            public void onFailure(Exception e) {
                listState.error();
            }
        });
    }
}
