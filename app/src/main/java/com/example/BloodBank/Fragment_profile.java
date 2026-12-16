package com.example.BloodBank;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class Fragment_profile extends Fragment {
    public Fragment_profile() {
        super(R.layout.fragment_profile);
    }

    @Override
    public void onViewCreated(View root, Bundle state) {
        root.findViewById(R.id.edit_btn).setEnabled(false);
        root.findViewById(R.id.logout).setOnClickListener(v -> {
            new FireManager().user_logout(requireContext());
            requireActivity().finish();
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        View root = requireView();
        String uid = requireContext().getSharedPreferences("BloodBankPrefs", Context.MODE_PRIVATE)
                .getString("uid", null);
        if (uid == null) return;
        String query = "SELECT name, gender, blood_group, email, mobile, city, address FROM users WHERE uid = ?";
        DatabaseHelper.executeQuery(query, pstmt -> pstmt.setString(1, uid), rs -> {
            if (!rs.next()) return null;
            Model_profile p = new Model_profile();
            p.name = rs.getString("name");
            p.gender = rs.getString("gender");
            p.blood_group = rs.getString("blood_group");
            p.email = rs.getString("email");
            p.mobile = rs.getString("mobile");
            p.city = rs.getString("city");
            p.address = rs.getString("address");
            return p;
        }, new DatabaseHelper.DbCallback<Model_profile>() {
            @Override
            public void onSuccess(Model_profile p) {
                if (getView() != root) return;
                if (p == null) {
                    showError();
                    return;
                }
                bind(root, R.id.name, p.name);
                bind(root, R.id.gender, p.gender);
                bind(root, R.id.blood_group, p.blood_group);
                bind(root, R.id.email, p.email);
                bind(root, R.id.mobile_num, p.mobile);
                bind(root, R.id.city, p.city);
                View edit = root.findViewById(R.id.edit_btn);
                edit.setEnabled(true);
                edit.setOnClickListener(v -> {
                    Intent intent = new Intent(requireContext(), EditProfileActivity.class);
                    intent.putExtra("name", p.name);
                    intent.putExtra("email", p.email);
                    intent.putExtra("mobile", p.mobile);
                    intent.putExtra("address", p.address);
                    intent.putExtra("city", p.city);
                    intent.putExtra("gender", p.gender);
                    intent.putExtra("group", p.blood_group);
                    startActivity(intent);
                });
            }

            @Override
            public void onFailure(Exception e) {
                if (getView() == root) showError();
            }
        });
    }

    private void showError() {
        Toast.makeText(requireContext(), R.string.profile_error, Toast.LENGTH_LONG).show();
        View edit = requireView().findViewById(R.id.edit_btn);
        edit.setEnabled(true);
        edit.setOnClickListener(v -> startActivity(new Intent(requireContext(), EditProfileActivity.class)));
    }

    private void bind(View root, int id, String value) {
        TextView field = root.findViewById(id);
        if (value == null || value.trim().isEmpty()) {
            field.setText(id == R.id.blood_group ? R.string.unknown : R.string.not_set);
        } else {
            field.setText(value);
        }
    }
}
