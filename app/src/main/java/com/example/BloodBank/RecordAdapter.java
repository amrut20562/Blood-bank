package com.example.BloodBank;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

final class RecordAdapter<T> extends ArrayAdapter<T> {
    private interface Binder<T> {
        void bind(View row, T item);
    }

    private final Binder<T> binder;

    private RecordAdapter(Context context, List<T> items, Binder<T> binder) {
        super(context, R.layout.record, items);
        this.binder = binder;
    }

    @Override
    public View getView(int position, View row, ViewGroup parent) {
        if (row == null) row = LayoutInflater.from(getContext()).inflate(R.layout.record, parent, false);
        binder.bind(row, getItem(position));
        return row;
    }

    static RecordAdapter<BloodBankService.RequestItem> requests(Context context, List<BloodBankService.RequestItem> items) {
        return new RecordAdapter<>(context, items, (row, item) -> {
            TextView headline = row.findViewById(R.id.headline);
            headline.setText(context.getString(item.emergency ? R.string.urgent_title : R.string.request_title,
                    item.requestId, units(context, item.quantity)));
            headline.setTextColor(context.getColor(item.emergency ? R.color.ruby : R.color.ink));
            List<String> contact = new ArrayList<>();
            for (String value : new String[]{item.name, item.mobile, item.city}) {
                if (!TextUtils.isEmpty(value)) contact.add(value);
            }
            ((TextView) row.findViewById(R.id.details)).setText(TextUtils.join(" · ", contact));
            ((TextView) row.findViewById(R.id.blood_group)).setText(item.bloodGroup);
            TextView status = row.findViewById(R.id.status);
            String label = item.status;
            status.setText(TextUtils.isEmpty(label) ? "—" : Character.toUpperCase(label.charAt(0)) + label.substring(1));
            boolean positive = "approved".equals(label) || "completed".equals(label);
            boolean rejected = "rejected".equals(label);
            status.setBackgroundResource(positive ? R.drawable.status : rejected ? R.drawable.badge : R.drawable.panel);
            status.setTextColor(context.getColor(positive ? R.color.pine : rejected ? R.color.ruby : R.color.muted));
        });
    }

    static RecordAdapter<BloodBankService.DonationItem> donations(Context context, List<BloodBankService.DonationItem> items) {
        return new RecordAdapter<>(context, items, (row, item) -> {
            ((TextView) row.findViewById(R.id.headline)).setText(context.getString(
                    R.string.donation_title, item.donorName, units(context, item.quantity)));
            ((TextView) row.findViewById(R.id.details)).setText(context.getString(
                    R.string.donation_dates, item.donationDate, item.expiryDate));
            ((TextView) row.findViewById(R.id.blood_group)).setText(item.bloodGroup);
            row.findViewById(R.id.status).setVisibility(View.GONE);
        });
    }

    private static String units(Context context, int quantity) {
        return context.getResources().getQuantityString(R.plurals.unit_count, quantity, quantity);
    }
}
