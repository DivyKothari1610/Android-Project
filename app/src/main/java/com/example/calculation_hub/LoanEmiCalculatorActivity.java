package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoanEmiCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etLoanAmount, etInterestRate, etTenure;
    private TextView tvMonthlyEmi, tvTotalInterest, tvTotalPayable;
    private TextView tvLoanAmountLabel, tvInterestRateLabel, tvTenureLabel, tvMonthlyEmiLabel, tvTotalInterestLabel, tvTotalPayableLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_emi_calculator);

        mainLayout = findViewById(R.id.loan_emi_main_layout);
        etLoanAmount = findViewById(R.id.etLoanAmount);
        etInterestRate = findViewById(R.id.etInterestRate);
        etTenure = findViewById(R.id.etTenure);
        tvMonthlyEmi = findViewById(R.id.tvMonthlyEmi);
        tvTotalInterest = findViewById(R.id.tvTotalInterest);
        tvTotalPayable = findViewById(R.id.tvTotalPayable);

        tvLoanAmountLabel = findViewById(R.id.tvLoanAmountLabel);
        tvInterestRateLabel = findViewById(R.id.tvInterestRateLabel);
        tvTenureLabel = findViewById(R.id.tvTenureLabel);
        tvMonthlyEmiLabel = findViewById(R.id.tvMonthlyEmiLabel);
        tvTotalInterestLabel = findViewById(R.id.tvTotalInterestLabel);
        tvTotalPayableLabel = findViewById(R.id.tvTotalPayableLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateEmi();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etLoanAmount.addTextChangedListener(textWatcher);
        etInterestRate.addTextChangedListener(textWatcher);
        etTenure.addTextChangedListener(textWatcher);
    }

    private void calculateEmi() {
        String loanAmountStr = etLoanAmount.getText().toString();
        String interestRateStr = etInterestRate.getText().toString();
        String tenureStr = etTenure.getText().toString();

        if (!loanAmountStr.isEmpty() && !interestRateStr.isEmpty() && !tenureStr.isEmpty()) {
            try {
                double principal = Double.parseDouble(loanAmountStr);
                double rate = Double.parseDouble(interestRateStr) / 12 / 100;
                int tenureInYears = Integer.parseInt(tenureStr);
                int tenureInMonths = tenureInYears * 12;

                if (tenureInMonths > 0) {
                    double emi = (principal * rate * Math.pow(1 + rate, tenureInMonths)) / (Math.pow(1 + rate, tenureInMonths) - 1);
                    double totalPayable = emi * tenureInMonths;
                    double totalInterest = totalPayable - principal;

                    tvMonthlyEmi.setText(String.format("₹ %.2f", emi));
                    tvTotalInterest.setText(String.format("₹ %.2f", totalInterest));
                    tvTotalPayable.setText(String.format("₹ %.2f", totalPayable));
                } else {
                    tvMonthlyEmi.setText("₹ 0.00");
                    tvTotalInterest.setText("₹ 0.00");
                    tvTotalPayable.setText("₹ 0.00");
                }
            } catch (NumberFormatException e) {
                tvMonthlyEmi.setText("₹ 0.00");
                tvTotalInterest.setText("₹ 0.00");
                tvTotalPayable.setText("₹ 0.00");
            }
        }
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvLoanAmountLabel.setTextColor(Color.WHITE);
            etLoanAmount.setTextColor(Color.WHITE);
            tvInterestRateLabel.setTextColor(Color.WHITE);
            etInterestRate.setTextColor(Color.WHITE);
            tvTenureLabel.setTextColor(Color.WHITE);
            etTenure.setTextColor(Color.WHITE);
            tvMonthlyEmiLabel.setTextColor(Color.WHITE);
            tvMonthlyEmi.setTextColor(Color.WHITE);
            tvTotalInterestLabel.setTextColor(Color.WHITE);
            tvTotalInterest.setTextColor(Color.WHITE);
            tvTotalPayableLabel.setTextColor(Color.WHITE);
            tvTotalPayable.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvLoanAmountLabel.setTextColor(Color.BLACK);
            etLoanAmount.setTextColor(Color.BLACK);
            tvInterestRateLabel.setTextColor(Color.BLACK);
            etInterestRate.setTextColor(Color.BLACK);
            tvTenureLabel.setTextColor(Color.BLACK);
            etTenure.setTextColor(Color.BLACK);
            tvMonthlyEmiLabel.setTextColor(Color.BLACK);
            tvMonthlyEmi.setTextColor(Color.BLACK);
            tvTotalInterestLabel.setTextColor(Color.BLACK);
            tvTotalInterest.setTextColor(Color.BLACK);
            tvTotalPayableLabel.setTextColor(Color.BLACK);
            tvTotalPayable.setTextColor(Color.BLACK);
        }
    }
}
