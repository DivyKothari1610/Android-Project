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

public class IdealWeightCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private EditText etAge, etHeight;
    private TextView tvIdealWeight;
    private TextView tvGenderLabel, tvAgeLabel, tvHeightLabel, tvIdealWeightLabel;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ideal_weight_calculator);

        mainLayout = findViewById(R.id.ideal_weight_calculator_main_layout);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        etAge = findViewById(R.id.etAge);
        etHeight = findViewById(R.id.etHeight);
        tvIdealWeight = findViewById(R.id.tvIdealWeight);
        btnCalculate = findViewById(R.id.btnCalculate);

        tvGenderLabel = findViewById(R.id.tvGenderLabel);
        tvAgeLabel = findViewById(R.id.tvAgeLabel);
        tvHeightLabel = findViewById(R.id.tvHeightLabel);
        tvIdealWeightLabel = findViewById(R.id.tvIdealWeightLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        btnCalculate.setOnClickListener(v -> calculateIdealWeight());
    }

    private void calculateIdealWeight() {
        String ageStr = etAge.getText().toString();
        String heightStr = etHeight.getText().toString();

        if (!ageStr.isEmpty() && !heightStr.isEmpty()) {
            try {
                int age = Integer.parseInt(ageStr);
                float height = Float.parseFloat(heightStr);
                boolean isMale = rgGender.getCheckedRadioButtonId() == R.id.rbMale;

                // Using the J. D. Robinson formula (1983)
                double idealWeight;
                if (isMale) {
                    idealWeight = 52 + 1.9 * ((height / 2.54) - 60);
                } else {
                    idealWeight = 49 + 1.7 * ((height / 2.54) - 60);
                }

                tvIdealWeight.setText(String.format("%.1f kg", idealWeight));

            } catch (NumberFormatException e) {
                tvIdealWeight.setText("0.0 kg");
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
            tvIdealWeightLabel.setTextColor(Color.WHITE);
            tvIdealWeight.setTextColor(Color.WHITE);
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
            tvIdealWeightLabel.setTextColor(Color.BLACK);
            tvIdealWeight.setTextColor(Color.BLACK);
        }
    }
}
