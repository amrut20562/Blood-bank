package com.example.BloodBank;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FragmentBoodInfo extends Fragment {
    public FragmentBoodInfo() {
        super(R.layout.fragment_bood_info);
    }

    @Override
    public void onViewCreated(View view, Bundle state) {
        view.findViewById(R.id.blood_request_btn).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ActivityRequestBlood.class)));
        view.findViewById(R.id.Donate_btn).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), RegisterDonorActivity.class)));
        view.findViewById(R.id.my_requests_btn).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), UserRequestsActivity.class)));
    }

    @Override
    public void onResume() {
        super.onResume();
        View root = requireView();
        Overview.refresh(root);
        int[] fields = {R.id.A_plus, R.id.A_minus, R.id.B_plus, R.id.B_minus,
                R.id.O_plus, R.id.O_minus, R.id.AB_plus, R.id.AB_minus};
        String[] groups = getResources().getStringArray(R.array.groups);
        TextView hint = root.findViewById(R.id.stock_hint);
        BloodBankService.loadInventorySummary(new DatabaseHelper.DbCallback<ArrayList<BloodBankService.InventorySummary>>() {
            @Override
            public void onSuccess(ArrayList<BloodBankService.InventorySummary> result) {
                if (getView() != root) return;
                Map<String, Integer> stock = new HashMap<>();
                for (BloodBankService.InventorySummary entry : result) {
                    stock.put(entry.bloodGroup, entry.quantity);
                }
                hint.setText(R.string.stock_hint);
                for (int i = 0; i < groups.length; i++) {
                    int units = stock.getOrDefault(groups[i], 0);
                    TextView value = root.findViewById(fields[i]);
                    value.setText(String.valueOf(units));
                    value.setTextColor(requireContext().getColor(units < 10 ? R.color.ruby : R.color.pine));
                }
            }

            @Override
            public void onFailure(Exception e) {
                if (getView() != root) return;
                hint.setText(R.string.stock_error);
                for (int field : fields) ((TextView) root.findViewById(field)).setText(R.string.unknown);
            }
        });
    }
}
