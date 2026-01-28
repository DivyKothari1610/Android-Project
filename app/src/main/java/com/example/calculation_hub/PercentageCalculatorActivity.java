package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PercentageCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etPercentage, etOf, etValueX, etValueY;
    private TextView tvResult1, tvResult2;
    private TextView tvCard1Header, tvWhatIsLabel, tvPercentOfLabel, tvResult1Label;
    private TextView tvCard2Header, tvIsWhatPercentOfLabel, tvResult2Label;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_percentage_calculator);

        mainLayout = findViewById(R.id.percentage_main_layout);
        etPercentage = findViewById(R.id.etPercentage);
        etOf = findViewById(R.id.etOf);
        tvResult1 = findViewById(R.id.tvResult1);
        etValueX = findViewById(R.id.etValueX);
        etValueY = findViewById(R.id.etValueY);
        tvResult2 = findViewById(R.id.tvResult2);

        tvCard1Header = findViewById(R.id.tvCard1Header);
        tvWhatIsLabel = findViewById(R.id.tvWhatIsLabel);
        tvPercentOfLabel = findViewById(R.id.tvPercentOfLabel);
        tvResult1Label = findViewById(R.id.tvResult1Label);
        tvCard2Header = findViewById(R.id.tvCard2Header);
        tvIsWhatPercentOfLabel = findViewById(R.id.tvIsWhatPercentOfLabel);
        tvResult2Label = findViewById(R.id.tvResult2Label);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        etPercentage.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatePercentage1();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        etOf.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatePercentage1();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        etValueX.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatePercentage2();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        etValueY.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatePercentage2();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void calculatePercentage1() {
        String percentageStr = etPercentage.getText().toString();
        String ofStr = etOf.getText().toString();

        if (!percentageStr.isEmpty() && !ofStr.isEmpty()) {
            try {
                double percentage = Double.parseDouble(percentageStr);
                double of = Double.parseDouble(ofStr);
                double result = (percentage / 100) * of;
                tvResult1.setText(String.format("%.2f", result));
            } catch (NumberFormatException e) {
                tvResult1.setText("0.00");
            }
        }
    }

    private void calculatePercentage2() {
        String valueXStr = etValueX.getText().toString();
        String valueYStr = etValueY.getText().toString();

        if (!valueXStr.isEmpty() && !valueYStr.isEmpty()) {
            try {
                double valueX = Double.parseDouble(valueXStr);
                double valueY = Double.parseDouble(valueYStr);
                if (valueY != 0) {
                    double result = (valueX / valueY) * 100;
                    tvResult2.setText(String.format("%.2f%%", result));
                } else {
                    tvResult2.setText("Error");
                }
            } catch (NumberFormatException e) {
                tvResult2.setText("0.00%");
            }
        }
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvCard1Header.setTextColor(Color.WHITE);
            tvWhatIsLabel.setTextColor(Color.WHITE);
            tvPercentOfLabel.setTextColor(Color.WHITE);
            tvResult1Label.setTextColor(Color.WHITE);
            tvResult1.setTextColor(Color.WHITE);
            etPercentage.setTextColor(Color.WHITE);
            etOf.setTextColor(Color.WHITE);

            tvCard2Header.setTextColor(Color.WHITE);
            tvIsWhatPercentOfLabel.setTextColor(Color.WHITE);
            tvResult2Label.setTextColor(Color.WHITE);
            tvResult2.setTextColor(Color.WHITE);
            etValueX.setTextColor(Color.WHITE);
            etValueY.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvCard1Header.setTextColor(Color.BLACK);
            tvWhatIsLabel.setTextColor(Color.BLACK);
            tvPercentOfLabel.setTextColor(Color.BLACK);
            tvResult1Label.setTextColor(Color.BLACK);
            tvResult1.setTextColor(Color.BLACK);
            etPercentage.setTextColor(Color.BLACK);
            etOf.setTextColor(Color.BLACK);

            tvCard2Header.setTextColor(Color.BLACK);
            tvIsWhatPercentOfLabel.setTextColor(Color.BLACK);
            tvResult2Label.setTextColor(Color.BLACK);
            tvResult2.setTextColor(Color.BLACK);
            etValueX.setTextColor(Color.BLACK);
            etValueY.setTextColor(Color.BLACK);
        }
    }
}
