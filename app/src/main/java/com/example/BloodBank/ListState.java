package com.example.BloodBank;

import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

final class ListState {
    private final View spinner;
    private final TextView message;
    private final View retry;

    ListState(View root, ListView list, Runnable reload) {
        list.setEmptyView(root.findViewById(R.id.list_state));
        spinner = root.findViewById(R.id.loading);
        message = root.findViewById(R.id.message);
        retry = root.findViewById(R.id.retry);
        retry.setOnClickListener(v -> reload.run());
    }

    void loading() {
        spinner.setVisibility(View.VISIBLE);
        message.setText(null);
        retry.setVisibility(View.GONE);
    }

    void empty(int label) {
        spinner.setVisibility(View.GONE);
        message.setText(label);
        retry.setVisibility(View.GONE);
    }

    void error() {
        empty(R.string.unavailable);
        retry.setVisibility(View.VISIBLE);
    }
}
