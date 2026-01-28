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

public class FdCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etTotalInvestment, etInterestRate, etTimePeriod;
    private TextView tvMaturityAmount, tvTotalInterest, tvEstMonthlyProfit, tvTotalInvestmentResult;
    private TextView tvTotalInvestmentLabel, tvInterestRateLabel, tvTimePeriodLabel, tvMaturityAmountLabel, tvTotalInterestLabel, tvEstMonthlyProfitLabel, tvTotalInvestmentResultLabel, tvCompoundingNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fd_calculator);

        mainLayout = findViewById(R.id.fd_calculator_main_layout);
        etTotalInvestment = findViewById(R.id.etTotalInvestment);
        etInterestRate = findViewById(R.id.etInterestRate);
        etTimePeriod = findViewById(R.id.etTimePeriod);
        tvMaturityAmount = findViewById(R.id.tvMaturityAmount);
        tvTotalInterest = findViewById(R.id.tvTotalInterest);
        tvEstMonthlyProfit = findViewById(R.id.tvEstMonthlyProfit);
        tvTotalInvestmentResult = findViewById(R.id.tvTotalInvestmentResult);

        tvTotalInvestmentLabel = findViewById(R.id.tvTotalInvestmentLabel);
        tvInterestRateLabel = findViewById(R.id.tvInterestRateLabel);
        tvTimePeriodLabel = findViewById(R.id.tvTimePeriodLabel);
        tvMaturityAmountLabel = findViewById(R.id.tvMaturityAmountLabel);
        tvTotalInterestLabel = findViewById(R.id.tvTotalInterestLabel);
        tvEstMonthlyProfitLabel = findViewById(R.id.tvEstMonthlyProfitLabel);
        tvTotalInvestmentResultLabel = findViewById(R.id.tvTotalInvestmentResultLabel);
        tvCompoundingNote = findViewById(R.id.tvCompoundingNote);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateFd();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etTotalInvestment.addTextChangedListener(textWatcher);
        etInterestRate.addTextChangedListener(textWatcher);
        etTimePeriod.addTextChangedListener(textWatcher);
    }

    private void calculateFd() {
        String totalInvestmentStr = etTotalInvestment.getText().toString();
        String interestRateStr = etInterestRate.getText().toString();
        String timePeriodStr = etTimePeriod.getText().toString();

        if (!totalInvestmentStr.isEmpty() && !interestRateStr.isEmpty() && !timePeriodStr.isEmpty()) {
            try {
                double p = Double.parseDouble(totalInvestmentStr);
                double r = Double.parseDouble(interestRateStr) / 100;
                int t = Integer.parseInt(timePeriodStr);
                int n = 4; // Compounded quarterly

                double maturityAmount = p * Math.pow(1 + (r / n), n * t);
                double totalInterest = maturityAmount - p;
                double monthlyProfit = totalInterest / (t * 12);

                tvMaturityAmount.setText(String.format("%.2f", maturityAmount));
                tvTotalInterest.setText(String.format("%.2f", totalInterest));
                tvEstMonthlyProfit.setText(String.format("%.2f", monthlyProfit));
                tvTotalInvestmentResult.setText(String.format("%.2f", p));

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvMaturityAmount.setText("0.00");
        tvTotalInterest.setText("0.00");
        tvEstMonthlyProfit.setText("0.00");
        tvTotalInvestmentResult.setText("0.00");
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvTotalInvestmentLabel.setTextColor(Color.WHITE);
            etTotalInvestment.setTextColor(Color.WHITE);
            tvInterestRateLabel.setTextColor(Color.WHITE);
            etInterestRate.setTextColor(Color.WHITE);
            tvTimePeriodLabel.setTextColor(Color.WHITE);
            etTimePeriod.setTextColor(Color.WHITE);
            tvMaturityAmountLabel.setTextColor(Color.WHITE);
            tvMaturityAmount.setTextColor(Color.WHITE);
            tvTotalInterestLabel.setTextColor(Color.WHITE);
            tvTotalInterest.setTextColor(Color.WHITE);
            tvEstMonthlyProfitLabel.setTextColor(Color.WHITE);
            tvEstMonthlyProfit.setTextColor(Color.WHITE);
            tvTotalInvestmentResultLabel.setTextColor(Color.WHITE);
            tvTotalInvestmentResult.setTextColor(Color.WHITE);
            tvCompoundingNote.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvTotalInvestmentLabel.setTextColor(Color.BLACK);
            etTotalInvestment.setTextColor(Color.BLACK);
            tvInterestRateLabel.setTextColor(Color.BLACK);
            etInterestRate.setTextColor(Color.BLACK);
            tvTimePeriodLabel.setTextColor(Color.BLACK);
            etTimePeriod.setTextColor(Color.BLACK);
            tvMaturityAmountLabel.setTextColor(Color.BLACK);
            tvMaturityAmount.setTextColor(Color.BLACK);
            tvTotalInterestLabel.setTextColor(Color.BLACK);
            tvTotalInterest.setTextColor(Color.BLACK);
            tvEstMonthlyProfitLabel.setTextColor(Color.BLACK);
            tvEstMonthlyProfit.setTextColor(Color.BLACK);
            tvTotalInvestmentResultLabel.setTextColor(Color.BLACK);
            tvTotalInvestmentResult.setTextColor(Color.BLACK);
            tvCompoundingNote.setTextColor(Color.BLACK);
        }
    }
}
