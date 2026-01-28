package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BmiCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etWeight, etAge;
    private SeekBar seekBarHeight;
    private TextView tvHeightValue, tvBmiCategory, tvBmiValue;
    private TextView tvWeightLabel, tvAgeLabel, tvHeightLabel, tvResultLabel, tvBmiRangeLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi_calculator);

        mainLayout = findViewById(R.id.bmi_calculator_main_layout);
        etWeight = findViewById(R.id.etWeight);
        etAge = findViewById(R.id.etAge);
        seekBarHeight = findViewById(R.id.seekBarHeight);
        tvHeightValue = findViewById(R.id.tvHeightValue);
        tvBmiCategory = findViewById(R.id.tvBmiCategory);
        tvBmiValue = findViewById(R.id.tvBmiValue);

        tvWeightLabel = findViewById(R.id.tvWeightLabel);
        tvAgeLabel = findViewById(R.id.tvAgeLabel);
        tvHeightLabel = findViewById(R.id.tvHeightLabel);
        tvResultLabel = findViewById(R.id.tvResultLabel);
        tvBmiRangeLabel = findViewById(R.id.tvBmiRangeLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        etWeight.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateBmi();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        seekBarHeight.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvHeightValue.setText(String.format("%d cm", progress));
                calculateBmi();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void calculateBmi() {
        String weightStr = etWeight.getText().toString();

        if (!weightStr.isEmpty()) {
            try {
                float weight = Float.parseFloat(weightStr);
                float height = seekBarHeight.getProgress() / 100f; // in meters

                if (height > 0) {
                    float bmi = weight / (height * height);
                    tvBmiValue.setText(String.format("%.1f", bmi));
                    updateBmiCategory(bmi);
                }

            } catch (NumberFormatException e) {
                // ignore
            }
        }
    }

    private void updateBmiCategory(float bmi) {
        String category;
        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25) {
            category = "Normal";
        } else if (bmi < 30) {
            category = "Overweight";
        } else {
            category = "Obese";
        }
        tvBmiCategory.setText(category);
    }


    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvWeightLabel.setTextColor(Color.WHITE);
            etWeight.setTextColor(Color.WHITE);
            tvAgeLabel.setTextColor(Color.WHITE);
            etAge.setTextColor(Color.WHITE);
            tvHeightLabel.setTextColor(Color.WHITE);
            tvHeightValue.setTextColor(Color.WHITE);
            tvResultLabel.setTextColor(Color.WHITE);
            tvBmiCategory.setTextColor(Color.WHITE);
            tvBmiValue.setTextColor(Color.WHITE);
            tvBmiRangeLabel.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvWeightLabel.setTextColor(Color.BLACK);
            etWeight.setTextColor(Color.BLACK);
            tvAgeLabel.setTextColor(Color.BLACK);
            etAge.setTextColor(Color.BLACK);
            tvHeightLabel.setTextColor(Color.BLACK);
            tvHeightValue.setTextColor(Color.BLACK);
            tvResultLabel.setTextColor(Color.BLACK);
            tvBmiCategory.setTextColor(Color.BLACK);
            tvBmiValue.setTextColor(Color.BLACK);
            tvBmiRangeLabel.setTextColor(Color.BLACK);
        }
    }
}
