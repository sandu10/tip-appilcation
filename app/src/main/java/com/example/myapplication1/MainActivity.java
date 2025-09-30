package com.example.myapplication1;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText etBillAmount;
    SeekBar seekBarTip, seekBarSplit;
    TextView tvTipPercent, tvSplit, tvTipAmount, tvTotalAmount, tvSplitTotal;
    Button btnSummary;

    double billAmount = 0;
    int tipPercent = 15;
    int splitCount = 1;

    DecimalFormat df = new DecimalFormat("#.##");

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etBillAmount = findViewById(R.id.etBillAmount);
        seekBarTip = findViewById(R.id.seekBarTip);
        seekBarSplit = findViewById(R.id.seekBarSplit);

        tvTipPercent = findViewById(R.id.tvTipPercent);
        tvSplit = findViewById(R.id.tvSplit);
        tvTipAmount = findViewById(R.id.tvTipAmount);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        tvSplitTotal = findViewById(R.id.tvSplitTotal);

        btnSummary = findViewById(R.id.btnSummary);

        etBillAmount.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    billAmount = Double.parseDouble(s.toString());
                } catch (NumberFormatException e) {
                    billAmount = 0;
                }
                calculateTip();
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        seekBarTip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tipPercent = progress;
                tvTipPercent.setText("Tip %: " + tipPercent);
                calculateTip();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        seekBarSplit.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                splitCount = (progress == 0) ? 1 : progress;
                tvSplit.setText("Split: " + splitCount);
                calculateTip();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnSummary.setOnClickListener(v -> {
            double tipAmount = (billAmount * tipPercent) / 100.0;
            double totalAmount = billAmount + tipAmount;
            double splitAmount = totalAmount / splitCount;

            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            intent.putExtra("bill", df.format(billAmount));
            intent.putExtra("tip", df.format(tipAmount));
            intent.putExtra("total", df.format(totalAmount));
            intent.putExtra("split", String.valueOf(splitCount));
            intent.putExtra("splitTotal", df.format(splitAmount));
            startActivity(intent);
        });
    }

    private void calculateTip() {
        double tipAmount = (billAmount * tipPercent) / 100.0;
        double totalAmount = billAmount + tipAmount;
        double splitAmount = totalAmount / splitCount;

        tvTipAmount.setText("Tip: $" + df.format(tipAmount));
        tvTotalAmount.setText("Total: $" + df.format(totalAmount));
        tvSplitTotal.setText("Split Total: $" + df.format(splitAmount));
    }
}
