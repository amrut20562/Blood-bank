package com.example.BloodBank;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Locale;

public class Fragment_searchDoner extends Fragment {
    public Fragment_searchDoner() {
        super(R.layout.fragment_search_doner);
    }

    @Override
    public void onViewCreated(View root, Bundle savedState) {
        ListView list = root.findViewById(R.id.search_list);
        filter = root.findViewById(R.id.filter);
        adapter = new CustomAdapter(requireContext(), visible);
        list.setAdapter(adapter);
        state = new ListState(root, list, () -> load(root));
        filter.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterDonors();
            }
        });
        load(root);
    }

    private final ArrayList<Model_Donor> visible = new ArrayList<>();
    private ArrayList<Model_Donor> donors;
    private CustomAdapter adapter;
    private ListState state;
    private EditText filter;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        adapter = null;
        state = null;
        filter = null;
        donors = null;
        visible.clear();
    }

    private void filterDonors() {
        if (donors == null) return;
        String query = filter.getText().toString().trim().toLowerCase(Locale.ROOT);
        boolean exactGroup = query.endsWith("+") || query.endsWith("-");
        visible.clear();
        for (Model_Donor donor : donors) {
            boolean matches = exactGroup ? query.equalsIgnoreCase(donor.bloodGroup)
                    : query.isEmpty() || contains(donor.name, query) || contains(donor.city, query)
                    || contains(donor.bloodGroup, query);
            if (matches) visible.add(donor);
        }
        state.empty(donors.isEmpty() ? R.string.empty_donors : R.string.no_results);
        adapter.notifyDataSetChanged();
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }

    private void load(View root) {
        state.loading();
        String uid = requireContext().getSharedPreferences("BloodBankPrefs", Context.MODE_PRIVATE)
                .getString("uid", null);
        String query = "SELECT d.uid, d.name, d.blood_group, d.city, d.mobile, " +
                "(SELECT blood_group FROM users WHERE uid=?) AS user_blood_group " +
                "FROM donors d WHERE d.is_available=TRUE";
        DatabaseHelper.executeQuery(query, pstmt -> pstmt.setString(1, uid), rs -> {
            ArrayList<Model_Donor> list = new ArrayList<>();
            while (rs.next()) {
                String userGroup = rs.getString("user_blood_group");
                String donorGroup = rs.getString("blood_group");
                if (userGroup == null || userGroup.trim().isEmpty()
                        || BloodCompatibility.canDonateTo(donorGroup, userGroup)) {
                    list.add(new Model_Donor(rs.getString("uid"), rs.getString("name"),
                            donorGroup, rs.getString("city"), rs.getString("mobile")));
                }
            }
            return list;
        }, new DatabaseHelper.DbCallback<ArrayList<Model_Donor>>() {
            @Override
            public void onSuccess(ArrayList<Model_Donor> result) {
                if (getView() != root) return;
                donors = result;
                filterDonors();
            }

            @Override
            public void onFailure(Exception e) {
                if (getView() == root) state.error();
            }
        });
    }
}
