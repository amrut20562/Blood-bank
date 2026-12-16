package com.example.BloodBank;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class RequestManagementActivity extends RecordsActivity {
    private View actions;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setup(R.string.manage);
        describe(R.string.option);
        actions = findViewById(R.id.actions);
        list.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        list.setOnItemClickListener((parent, view, position, id) -> actions.setVisibility(View.VISIBLE));
        findViewById(R.id.approve).setOnClickListener(v -> updateSelected("approved"));
        findViewById(R.id.reject).setOnClickListener(v -> updateSelected("rejected"));
        findViewById(R.id.complete).setOnClickListener(v -> updateSelected("completed"));
        load();
    }

    @Override
    void load() {
        list.setEnabled(true);
        list.clearChoices();
        list.setAdapter(null);
        actions.setVisibility(View.GONE);
        listState.loading();
        BloodBankService.loadRequests(new DatabaseHelper.DbCallback<ArrayList<BloodBankService.RequestItem>>() {
            @Override
            public void onSuccess(ArrayList<BloodBankService.RequestItem> result) {
                listState.empty(R.string.empty_requests);
                list.setAdapter(RecordAdapter.requests(RequestManagementActivity.this, result));
            }

            @Override
            public void onFailure(Exception e) {
                listState.error();
            }
        });
    }

    private void updateSelected(String status) {
        int position = list.getCheckedItemPosition();
        if (position == ListView.INVALID_POSITION) return;
        BloodBankService.RequestItem item = (BloodBankService.RequestItem) list.getItemAtPosition(position);
        String adminUid = getSharedPreferences("BloodBankPrefs", MODE_PRIVATE).getString("uid", "");
        list.setEnabled(false);
        actions.setVisibility(View.GONE);
        BloodBankService.updateRequestStatus(adminUid, item.requestId, status, new DatabaseHelper.DbCallback<Boolean>() {
            @Override
            public void onSuccess(Boolean result) {
                Toast.makeText(RequestManagementActivity.this, R.string.updated, Toast.LENGTH_SHORT).show();
                load();
            }

            @Override
            public void onFailure(Exception e) {
                list.setEnabled(true);
                actions.setVisibility(View.VISIBLE);
                Toast.makeText(RequestManagementActivity.this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
