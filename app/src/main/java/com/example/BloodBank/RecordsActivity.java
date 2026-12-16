package com.example.BloodBank;

import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

abstract class RecordsActivity extends AppCompatActivity {
    ListView list;
    ListState listState;

    void setup(int title) {
        setContentView(R.layout.activity_records);
        findViewById(R.id.back).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.title)).setText(title);
        list = findViewById(R.id.records);
        listState = new ListState(findViewById(android.R.id.content), list, this::load);
    }

    void describe(int label) {
        TextView text = findViewById(R.id.description);
        text.setText(label);
        text.setVisibility(View.VISIBLE);
    }

    abstract void load();
}
