package com.example.myapplication1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SummaryActivity extends AppCompatActivity {

    TextView tvBill, tvTip, tvTotal, tvSplit, tvSplitTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        tvBill = findViewById(R.id.tvBill);
        tvTip = findViewById(R.id.tvTip);
        tvTotal = findViewById(R.id.tvTotal);
        tvSplit = findViewById(R.id.tvSplit);
        tvSplitTotal = findViewById(R.id.tvSplitTotal);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            tvBill.setText("Bill Total: $" + extras.getString("bill"));
            tvTip.setText("Tip: $" + extras.getString("tip"));
            tvTotal.setText("Total: $" + extras.getString("total"));
            tvSplit.setText("Split: " + extras.getString("split"));
            tvSplitTotal.setText("Split Total: $" + extras.getString("splitTotal"));
        }
    }
}