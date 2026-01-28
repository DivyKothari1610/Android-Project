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

public class SalaryCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etSalary;
    private TextView tvSalaryLabel, tvBreakdownLabel, tvYearlyCtcLabel, tvYearlyCtc, tvMonthlyLabel, tvMonthly, tvWeeklyLabel, tvWeekly, tvDailyLabel, tvDaily;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salary_calculator);

        mainLayout = findViewById(R.id.salary_calculator_main_layout);
        etSalary = findViewById(R.id.etSalary);
        tvSalaryLabel = findViewById(R.id.tvSalaryLabel);

        tvBreakdownLabel = findViewById(R.id.tvBreakdownLabel);
        tvYearlyCtcLabel = findViewById(R.id.tvYearlyCtcLabel);
        tvYearlyCtc = findViewById(R.id.tvYearlyCtc);
        tvMonthlyLabel = findViewById(R.id.tvMonthlyLabel);
        tvMonthly = findViewById(R.id.tvMonthly);
        tvWeeklyLabel = findViewById(R.id.tvWeeklyLabel);
        tvWeekly = findViewById(R.id.tvWeekly);
        tvDailyLabel = findViewById(R.id.tvDailyLabel);
        tvDaily = findViewById(R.id.tvDaily);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        etSalary.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateSalary();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void calculateSalary() {
        String salaryStr = etSalary.getText().toString();
        if (!salaryStr.isEmpty()) {
            try {
                double monthlySalary = Double.parseDouble(salaryStr);
                double yearlySalary = monthlySalary * 12;
                double weeklySalary = yearlySalary / 52;
                double dailySalary = yearlySalary / 365; // A simple approximation

                tvYearlyCtc.setText(String.format("₹ %.2f", yearlySalary));
                tvMonthly.setText(String.format("₹ %.2f", monthlySalary));
                tvWeekly.setText(String.format("₹ %.2f", weeklySalary));
                tvDaily.setText(String.format("₹ %.2f", dailySalary));

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvYearlyCtc.setText("₹ 0.00");
        tvMonthly.setText("₹ 0.00");
        tvWeekly.setText("₹ 0.00");
        tvDaily.setText("₹ 0.00");
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvSalaryLabel.setTextColor(Color.WHITE);
            etSalary.setTextColor(Color.WHITE);
            tvBreakdownLabel.setTextColor(Color.WHITE);
            tvYearlyCtcLabel.setTextColor(Color.WHITE);
            tvYearlyCtc.setTextColor(Color.WHITE);
            tvMonthlyLabel.setTextColor(Color.WHITE);
            tvMonthly.setTextColor(Color.WHITE);
            tvWeeklyLabel.setTextColor(Color.WHITE);
            tvWeekly.setTextColor(Color.WHITE);
            tvDailyLabel.setTextColor(Color.WHITE);
            tvDaily.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvSalaryLabel.setTextColor(Color.BLACK);
            etSalary.setTextColor(Color.BLACK);
            tvBreakdownLabel.setTextColor(Color.BLACK);
            tvYearlyCtcLabel.setTextColor(Color.BLACK);
            tvYearlyCtc.setTextColor(Color.BLACK);
            tvMonthlyLabel.setTextColor(Color.BLACK);
            tvMonthly.setTextColor(Color.BLACK);
            tvWeeklyLabel.setTextColor(Color.BLACK);
            tvWeekly.setTextColor(Color.BLACK);
            tvDailyLabel.setTextColor(Color.BLACK);
            tvDaily.setTextColor(Color.BLACK);
        }
    }
}
