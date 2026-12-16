package com.example.BloodBank;

import android.view.View;
import android.widget.TextView;

final class Overview {
    private Overview() {}

    static void refresh(View root) {
        TextView total = root.findViewById(R.id.total_units);
        TextView pending = root.findViewById(R.id.pending_requests);
        TextView donors = root.findViewById(R.id.donor_count);
        View error = root.findViewById(R.id.stats_error);
        BloodBankService.loadDashboardStats(new DatabaseHelper.DbCallback<BloodBankService.DashboardStats>() {
            @Override
            public void onSuccess(BloodBankService.DashboardStats stats) {
                total.setText(String.valueOf(stats.totalUnits));
                pending.setText(String.valueOf(stats.pendingRequests));
                donors.setText(String.valueOf(stats.donorCount));
                error.setVisibility(View.GONE);
            }

            @Override
            public void onFailure(Exception e) {
                total.setText(R.string.unknown);
                pending.setText(R.string.unknown);
                donors.setText(R.string.unknown);
                error.setVisibility(View.VISIBLE);
            }
        });
    }
}
