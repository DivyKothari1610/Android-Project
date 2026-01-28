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

public class FuelCostCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etDistance, etMileage, etFuelPrice;
    private TextView tvResult;
    private TextView tvDistanceLabel, tvMileageLabel, tvFuelPriceLabel, tvResultLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fuel_cost_calculator);

        mainLayout = findViewById(R.id.fuel_cost_main_layout);
        etDistance = findViewById(R.id.etDistance);
        etMileage = findViewById(R.id.etMileage);
        etFuelPrice = findViewById(R.id.etFuelPrice);
        tvResult = findViewById(R.id.tvResult);

        tvDistanceLabel = findViewById(R.id.tvDistanceLabel);
        tvMileageLabel = findViewById(R.id.tvMileageLabel);
        tvFuelPriceLabel = findViewById(R.id.tvFuelPriceLabel);
        tvResultLabel = findViewById(R.id.tvResultLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateFuelCost();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etDistance.addTextChangedListener(textWatcher);
        etMileage.addTextChangedListener(textWatcher);
        etFuelPrice.addTextChangedListener(textWatcher);
    }

    private void calculateFuelCost() {
        String distanceStr = etDistance.getText().toString();
        String mileageStr = etMileage.getText().toString();
        String fuelPriceStr = etFuelPrice.getText().toString();

        if (!distanceStr.isEmpty() && !mileageStr.isEmpty() && !fuelPriceStr.isEmpty()) {
            try {
                double distance = Double.parseDouble(distanceStr);
                double mileage = Double.parseDouble(mileageStr);
                double fuelPrice = Double.parseDouble(fuelPriceStr);

                if (mileage > 0) {
                    double fuelNeeded = distance / mileage;
                    double totalCost = fuelNeeded * fuelPrice;
                    tvResult.setText(String.format("%.2f", totalCost));
                } else {
                    tvResult.setText("0.00");
                }
            } catch (NumberFormatException e) {
                tvResult.setText("0.00");
            }
        }
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvDistanceLabel.setTextColor(Color.WHITE);
            etDistance.setTextColor(Color.WHITE);
            tvMileageLabel.setTextColor(Color.WHITE);
            etMileage.setTextColor(Color.WHITE);
            tvFuelPriceLabel.setTextColor(Color.WHITE);
            etFuelPrice.setTextColor(Color.WHITE);
            tvResultLabel.setTextColor(Color.WHITE);
            tvResult.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvDistanceLabel.setTextColor(Color.BLACK);
            etDistance.setTextColor(Color.BLACK);
            tvMileageLabel.setTextColor(Color.BLACK);
            etMileage.setTextColor(Color.BLACK);
            tvFuelPriceLabel.setTextColor(Color.BLACK);
            etFuelPrice.setTextColor(Color.BLACK);
            tvResultLabel.setTextColor(Color.BLACK);
            tvResult.setTextColor(Color.BLACK);
        }
    }
}
