package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class SipCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etMonthlyInvestment, etExpectedReturnRate, etTimePeriod;
    private TextView tvTotalAmountInvested, tvEstReturns, tvTotalValue;
    private TextView tvMonthlyInvestmentLabel, tvExpectedReturnRateLabel, tvTimePeriodLabel, tvTotalAmountInvestedLabel, tvEstReturnsLabel, tvTotalValueLabel;
    private Button btnCalculate;
    private PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sip_calculator);

        mainLayout = findViewById(R.id.sip_calculator_main_layout);
        etMonthlyInvestment = findViewById(R.id.etMonthlyInvestment);
        etExpectedReturnRate = findViewById(R.id.etExpectedReturnRate);
        etTimePeriod = findViewById(R.id.etTimePeriod);
        tvTotalAmountInvested = findViewById(R.id.tvTotalAmountInvested);
        tvEstReturns = findViewById(R.id.tvEstReturns);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        btnCalculate = findViewById(R.id.btnCalculate);
        pieChart = findViewById(R.id.pieChart);

        tvMonthlyInvestmentLabel = findViewById(R.id.tvMonthlyInvestmentLabel);
        tvExpectedReturnRateLabel = findViewById(R.id.tvExpectedReturnRateLabel);
        tvTimePeriodLabel = findViewById(R.id.tvTimePeriodLabel);
        tvTotalAmountInvestedLabel = findViewById(R.id.tvTotalAmountInvestedLabel);
        tvEstReturnsLabel = findViewById(R.id.tvEstReturnsLabel);
        tvTotalValueLabel = findViewById(R.id.tvTotalValueLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        btnCalculate.setOnClickListener(v -> calculateSip());
    }

    private void calculateSip() {
        String monthlyInvestmentStr = etMonthlyInvestment.getText().toString();
        String expectedReturnRateStr = etExpectedReturnRate.getText().toString();
        String timePeriodStr = etTimePeriod.getText().toString();

        if (!monthlyInvestmentStr.isEmpty() && !expectedReturnRateStr.isEmpty() && !timePeriodStr.isEmpty()) {
            try {
                double p = Double.parseDouble(monthlyInvestmentStr);
                double r = Double.parseDouble(expectedReturnRateStr) / 12 / 100;
                int n = Integer.parseInt(timePeriodStr) * 12;

                if (n > 0 && r > 0) {
                    double futureValue = p * ((Math.pow(1 + r, n) - 1) / r) * (1 + r);
                    double totalInvested = p * n;
                    double estReturns = futureValue - totalInvested;

                    tvTotalAmountInvested.setText(String.format("₹ %.2f", totalInvested));
                    tvEstReturns.setText(String.format("₹ %.2f", estReturns));
                    tvTotalValue.setText(String.format("₹ %.2f", futureValue));

                    setupPieChart(totalInvested, estReturns);
                } else {
                    clearResults();
                }

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvTotalAmountInvested.setText("₹ 0.00");
        tvEstReturns.setText("₹ 0.00");
        tvTotalValue.setText("₹ 0.00");
        pieChart.clear();
    }

    private void setupPieChart(double totalInvested, double estReturns) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry((float) totalInvested, "Invested Amount"));
        entries.add(new PieEntry((float) estReturns, "Est. Returns"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        dataSet.setValueTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        dataSet.setValueTextSize(12f);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(Color.TRANSPARENT);
        pieChart.setTransparentCircleRadius(61f);
        pieChart.getLegend().setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        pieChart.invalidate(); // refresh
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvMonthlyInvestmentLabel.setTextColor(Color.WHITE);
            etMonthlyInvestment.setTextColor(Color.WHITE);
            tvExpectedReturnRateLabel.setTextColor(Color.WHITE);
            etExpectedReturnRate.setTextColor(Color.WHITE);
            tvTimePeriodLabel.setTextColor(Color.WHITE);
            etTimePeriod.setTextColor(Color.WHITE);
            tvTotalAmountInvestedLabel.setTextColor(Color.WHITE);
            tvTotalAmountInvested.setTextColor(Color.WHITE);
            tvEstReturnsLabel.setTextColor(Color.WHITE);
            tvEstReturns.setTextColor(Color.WHITE);
            tvTotalValueLabel.setTextColor(Color.WHITE);
            tvTotalValue.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvMonthlyInvestmentLabel.setTextColor(Color.BLACK);
            etMonthlyInvestment.setTextColor(Color.BLACK);
            tvExpectedReturnRateLabel.setTextColor(Color.BLACK);
            etExpectedReturnRate.setTextColor(Color.BLACK);
            tvTimePeriodLabel.setTextColor(Color.BLACK);
            etTimePeriod.setTextColor(Color.BLACK);
            tvTotalAmountInvestedLabel.setTextColor(Color.BLACK);
            tvTotalAmountInvested.setTextColor(Color.BLACK);
            tvEstReturnsLabel.setTextColor(Color.BLACK);
            tvEstReturns.setTextColor(Color.BLACK);
            tvTotalValueLabel.setTextColor(Color.BLACK);
            tvTotalValue.setTextColor(Color.BLACK);
        }
    }
}
