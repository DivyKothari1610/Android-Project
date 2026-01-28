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

public class DiscountCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etOriginalPrice, etDiscount;
    private TextView tvFinalPrice, tvYouSave;
    private TextView tvOriginalPriceLabel, tvDiscountLabel, tvFinalPriceLabel, tvYouSaveLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_discount_calculator);

        mainLayout = findViewById(R.id.discount_calculator_main_layout);
        etOriginalPrice = findViewById(R.id.etOriginalPrice);
        etDiscount = findViewById(R.id.etDiscount);
        tvFinalPrice = findViewById(R.id.tvFinalPrice);
        tvYouSave = findViewById(R.id.tvYouSave);

        tvOriginalPriceLabel = findViewById(R.id.tvOriginalPriceLabel);
        tvDiscountLabel = findViewById(R.id.tvDiscountLabel);
        tvFinalPriceLabel = findViewById(R.id.tvFinalPriceLabel);
        tvYouSaveLabel = findViewById(R.id.tvYouSaveLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateDiscount();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etOriginalPrice.addTextChangedListener(textWatcher);
        etDiscount.addTextChangedListener(textWatcher);
    }

    private void calculateDiscount() {
        String originalPriceStr = etOriginalPrice.getText().toString();
        String discountStr = etDiscount.getText().toString();

        if (!originalPriceStr.isEmpty() && !discountStr.isEmpty()) {
            try {
                double originalPrice = Double.parseDouble(originalPriceStr);
                double discountPercent = Double.parseDouble(discountStr);

                double savedAmount = originalPrice * (discountPercent / 100);
                double finalPrice = originalPrice - savedAmount;

                tvFinalPrice.setText(String.format("%.2f", finalPrice));
                tvYouSave.setText(String.format("%.2f", savedAmount));

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvFinalPrice.setText("0.00");
        tvYouSave.setText("0.00");
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvOriginalPriceLabel.setTextColor(Color.WHITE);
            etOriginalPrice.setTextColor(Color.WHITE);
            tvDiscountLabel.setTextColor(Color.WHITE);
            etDiscount.setTextColor(Color.WHITE);
            tvFinalPriceLabel.setTextColor(Color.WHITE);
            tvFinalPrice.setTextColor(Color.WHITE);
            tvYouSaveLabel.setTextColor(Color.WHITE);
            tvYouSave.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvOriginalPriceLabel.setTextColor(Color.BLACK);
            etOriginalPrice.setTextColor(Color.BLACK);
            tvDiscountLabel.setTextColor(Color.BLACK);
            etDiscount.setTextColor(Color.BLACK);
            tvFinalPriceLabel.setTextColor(Color.BLACK);
            tvFinalPrice.setTextColor(Color.BLACK);
            tvYouSaveLabel.setTextColor(Color.BLACK);
            tvYouSave.setTextColor(Color.BLACK);
        }
    }
}
