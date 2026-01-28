package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BodyFatCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private EditText etAge, etHeight, etWeight;
    private TextView tvBodyFatPercentage;
    private TextView tvGenderLabel, tvAgeLabel, tvHeightLabel, tvWeightLabel, tvBodyFatPercentageLabel;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_fat_calculator);

        mainLayout = findViewById(R.id.body_fat_calculator_main_layout);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        etAge = findViewById(R.id.etAge);
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        tvBodyFatPercentage = findViewById(R.id.tvBodyFatPercentage);
        btnCalculate = findViewById(R.id.btnCalculate);

        tvGenderLabel = findViewById(R.id.tvGenderLabel);
        tvAgeLabel = findViewById(R.id.tvAgeLabel);
        tvHeightLabel = findViewById(R.id.tvHeightLabel);
        tvWeightLabel = findViewById(R.id.tvWeightLabel);
        tvBodyFatPercentageLabel = findViewById(R.id.tvBodyFatPercentageLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        btnCalculate.setOnClickListener(v -> calculateBodyFat());
    }

    private void calculateBodyFat() {
        String ageStr = etAge.getText().toString();
        String heightStr = etHeight.getText().toString();
        String weightStr = etWeight.getText().toString();

        if (!ageStr.isEmpty() && !heightStr.isEmpty() && !weightStr.isEmpty()) {
            try {
                int age = Integer.parseInt(ageStr);
                float height = Float.parseFloat(heightStr);
                float weight = Float.parseFloat(weightStr);
                boolean isMale = rgGender.getCheckedRadioButtonId() == R.id.rbMale;

                if (height > 0 && weight > 0) {
                    float bmi = weight / ((height / 100) * (height / 100));
                    double bodyFatPercentage;
                    if (isMale) {
                        bodyFatPercentage = (1.20 * bmi) + (0.23 * age) - 16.2;
                    } else {
                        bodyFatPercentage = (1.20 * bmi) + (0.23 * age) - 5.4;
                    }
                    tvBodyFatPercentage.setText(String.format("%.1f %%", bodyFatPercentage));
                }

            } catch (NumberFormatException e) {
                tvBodyFatPercentage.setText("0.0 %");
            }
        }
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvGenderLabel.setTextColor(Color.WHITE);
            rbMale.setTextColor(Color.WHITE);
            rbFemale.setTextColor(Color.WHITE);
            tvAgeLabel.setTextColor(Color.WHITE);
            etAge.setTextColor(Color.WHITE);
            tvHeightLabel.setTextColor(Color.WHITE);
            etHeight.setTextColor(Color.WHITE);
            tvWeightLabel.setTextColor(Color.WHITE);
            etWeight.setTextColor(Color.WHITE);
            tvBodyFatPercentageLabel.setTextColor(Color.WHITE);
            tvBodyFatPercentage.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvGenderLabel.setTextColor(Color.BLACK);
            rbMale.setTextColor(Color.BLACK);
            rbFemale.setTextColor(Color.BLACK);
            tvAgeLabel.setTextColor(Color.BLACK);
            etAge.setTextColor(Color.BLACK);
            tvHeightLabel.setTextColor(Color.BLACK);
            etHeight.setTextColor(Color.BLACK);
            tvWeightLabel.setTextColor(Color.BLACK);
            etWeight.setTextColor(Color.BLACK);
            tvBodyFatPercentageLabel.setTextColor(Color.BLACK);
            tvBodyFatPercentage.setTextColor(Color.BLACK);
        }
    }
}
