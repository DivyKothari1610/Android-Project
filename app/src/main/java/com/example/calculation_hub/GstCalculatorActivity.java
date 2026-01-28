package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GstCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etInitialAmount;
    private RadioGroup rgGstRates;
    private RadioButton rb5Percent, rb18Percent, rb40Percent;
    private TextView tvNetAmount, tvGstAmount, tvTotalAmount;
    private TextView tvInitialAmountLabel, tvGstRateLabel, tvNetAmountLabel, tvGstAmountLabel, tvTotalAmountLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gst_calculator);

        mainLayout = findViewById(R.id.gst_calculator_main_layout);
        etInitialAmount = findViewById(R.id.etInitialAmount);
        rgGstRates = findViewById(R.id.rgGstRates);
        rb5Percent = findViewById(R.id.rb5Percent);
        rb18Percent = findViewById(R.id.rb18Percent);
        rb40Percent = findViewById(R.id.rb40Percent);
        tvNetAmount = findViewById(R.id.tvNetAmount);
        tvGstAmount = findViewById(R.id.tvGstAmount);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);

        tvInitialAmountLabel = findViewById(R.id.tvInitialAmountLabel);
        tvGstRateLabel = findViewById(R.id.tvGstRateLabel);
        tvNetAmountLabel = findViewById(R.id.tvNetAmountLabel);
        tvGstAmountLabel = findViewById(R.id.tvGstAmountLabel);
        tvTotalAmountLabel = findViewById(R.id.tvTotalAmountLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        etInitialAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateGst();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        rgGstRates.setOnCheckedChangeListener((group, checkedId) -> calculateGst());
    }

    private void calculateGst() {
        String initialAmountStr = etInitialAmount.getText().toString();
        if (!initialAmountStr.isEmpty()) {
            try {
                double initialAmount = Double.parseDouble(initialAmountStr);
                double gstRate = getGstRate();
                double gstAmount, netAmount, totalAmount;

                netAmount = initialAmount;
                gstAmount = netAmount * (gstRate / 100);
                totalAmount = netAmount + gstAmount;

                tvNetAmount.setText(String.format("%.2f", netAmount));
                tvGstAmount.setText(String.format("%.2f", gstAmount));
                tvTotalAmount.setText(String.format("%.2f", totalAmount));

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvNetAmount.setText("0.00");
        tvGstAmount.setText("0.00");
        tvTotalAmount.setText("0.00");
    }

    private double getGstRate() {
        int selectedId = rgGstRates.getCheckedRadioButtonId();
        if (selectedId == rb5Percent.getId()) {
            return 5.0;
        } else if (selectedId == rb18Percent.getId()) {
            return 18.0;
        } else if (selectedId == rb40Percent.getId()) {
            return 40.0;
        }
        return 0;
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvInitialAmountLabel.setTextColor(Color.WHITE);
            etInitialAmount.setTextColor(Color.WHITE);
            tvGstRateLabel.setTextColor(Color.WHITE);
            rb5Percent.setTextColor(Color.WHITE);
            rb18Percent.setTextColor(Color.WHITE);
            rb40Percent.setTextColor(Color.WHITE);
            tvNetAmountLabel.setTextColor(Color.WHITE);
            tvNetAmount.setTextColor(Color.WHITE);
            tvGstAmountLabel.setTextColor(Color.WHITE);
            tvGstAmount.setTextColor(Color.WHITE);
            tvTotalAmountLabel.setTextColor(Color.WHITE);
            tvTotalAmount.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvInitialAmountLabel.setTextColor(Color.BLACK);
            etInitialAmount.setTextColor(Color.BLACK);
            tvGstRateLabel.setTextColor(Color.BLACK);
            rb5Percent.setTextColor(Color.BLACK);
            rb18Percent.setTextColor(Color.BLACK);
            rb40Percent.setTextColor(Color.BLACK);
            tvNetAmountLabel.setTextColor(Color.BLACK);
            tvNetAmount.setTextColor(Color.BLACK);
            tvGstAmountLabel.setTextColor(Color.BLACK);
            tvGstAmount.setTextColor(Color.BLACK);
            tvTotalAmountLabel.setTextColor(Color.BLACK);
            tvTotalAmount.setTextColor(Color.BLACK);
        }
    }
}
