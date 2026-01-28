package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private LinearLayout container;
    private TextView tvAppName, tvEssentialsHeader, tvFinanceHeader, tvInvestmentHeader, tvHealthHeader;
    private TextView tvSimpleName, tvScientificName, tvPercentageName, tvFuelCostName;
    private TextView tvLoanEMIName, tvInterestRateName, tvCompoundInterestName, tvSalaryName, tvGSTName, tvFinancialGoalName, tvInflationName, tvDiscountName;
    private TextView tvSIPName, tvFDName, tvMutualFundsName;
    private TextView tvBMIName, tvIdealWeightName, tvBodyFatName;
    private ImageView btnTheme;
    private boolean isDarkMode = true; // Default to dark mode

    private LinearLayout btnSimple, btnScientific, btnPercentage, btnFuelCost;
    private LinearLayout btnLoanEMI, btnInterestRate, btnCompoundInterest, btnSalary, btnGST, btnFinancialGoal, btnInflation, btnDiscount;
    private LinearLayout btnSIP, btnFD, btnMutualFunds;
    private LinearLayout btnBMI, btnIdealWeight, btnBodyFat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Main Layouts
        mainLayout = findViewById(R.id.mainLayout);
        container = findViewById(R.id.container);

        // Headers
        tvAppName = findViewById(R.id.tvAppName);
        tvEssentialsHeader = findViewById(R.id.tvEssentialsHeader);
        tvFinanceHeader = findViewById(R.id.tvFinanceHeader);
        tvInvestmentHeader = findViewById(R.id.tvInvestmentHeader);
        tvHealthHeader = findViewById(R.id.tvHealthHeader);

        // Calculator Text Views
        // Essentials
        tvSimpleName = findViewById(R.id.tvSimpleName);
        tvScientificName = findViewById(R.id.tvScientificName);
        tvPercentageName = findViewById(R.id.tvPercentageName);
        tvFuelCostName = findViewById(R.id.tvFuelCostName);

        // Finance
        tvLoanEMIName = findViewById(R.id.tvLoanEMIName);
        tvInterestRateName = findViewById(R.id.tvInterestRateName);
        tvCompoundInterestName = findViewById(R.id.tvCompoundInterestName);
        tvSalaryName = findViewById(R.id.tvSalaryName);
        tvGSTName = findViewById(R.id.tvGSTName);
        tvFinancialGoalName = findViewById(R.id.tvFinancialGoalName);
        tvInflationName = findViewById(R.id.tvInflationName);
        tvDiscountName = findViewById(R.id.tvDiscountName);

        // Investment
        tvSIPName = findViewById(R.id.tvSIPName);
        tvFDName = findViewById(R.id.tvFDName);
        tvMutualFundsName = findViewById(R.id.tvMutualFundsName);

        // Health
        tvBMIName = findViewById(R.id.tvBMIName);
        tvIdealWeightName = findViewById(R.id.tvIdealWeightName);
        tvBodyFatName = findViewById(R.id.tvBodyFatName);

        // Buttons/Cards
        // Essentials
        btnSimple = findViewById(R.id.btnSimple);
        btnScientific = findViewById(R.id.btnScientific);
        btnPercentage = findViewById(R.id.btnPercentage);
        btnFuelCost = findViewById(R.id.btnFuelCost);

        // Finance
        btnLoanEMI = findViewById(R.id.btnLoanEMI);
        btnInterestRate = findViewById(R.id.btnInterestRate);
        btnCompoundInterest = findViewById(R.id.btnCompoundInterest);
        btnSalary = findViewById(R.id.btnSalary);
        btnGST = findViewById(R.id.btnGST);
        btnFinancialGoal = findViewById(R.id.btnFinancialGoal);
        btnInflation = findViewById(R.id.btnInflation);
        btnDiscount = findViewById(R.id.btnDiscount);

        // Investment
        btnSIP = findViewById(R.id.btnSIP);
        btnFD = findViewById(R.id.btnFD);
        btnMutualFunds = findViewById(R.id.btnMutualFunds);

        // Health
        btnBMI = findViewById(R.id.btnBMI);
        btnIdealWeight = findViewById(R.id.btnIdealWeight);
        btnBodyFat = findViewById(R.id.btnBodyFat);

        // Theme button
        btnTheme = findViewById(R.id.btnTheme);
        btnTheme.setOnClickListener(v -> toggleTheme());

        // Simple Calculator Click Listener
        btnSimple.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SimpleCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Scientific Calculator Click Listener
        btnScientific.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ScientificCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Percentage Calculator Click Listener
        btnPercentage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PercentageCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Fuel Cost Calculator Click Listener
        btnFuelCost.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FuelCostCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Loan EMI Calculator Click Listener
        btnLoanEMI.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoanEmiCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Simple Interest Calculator Click Listener
        btnInterestRate.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InterestCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Compound Interest Calculator Click Listener
        btnCompoundInterest.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CompoundInterestCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Salary Calculator Click Listener
        btnSalary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SalaryCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // GST Calculator Click Listener
        btnGST.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GstCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Financial Goal Calculator Click Listener
        btnFinancialGoal.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FinancialGoalCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Inflation Calculator Click Listener
        btnInflation.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InflationCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Discount Calculator Click Listener
        btnDiscount.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DiscountCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // SIP Calculator Click Listener
        btnSIP.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SipCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // FD Calculator Click Listener
        btnFD.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FdCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Mutual Funds Calculator Click Listener
        btnMutualFunds.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MutualFundsCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // BMI Calculator Click Listener
        btnBMI.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BmiCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Ideal Weight Click Listener
        btnIdealWeight.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, IdealWeightCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Body Fat Calculator Click Listener
        btnBodyFat.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BodyFatCalculatorActivity.class);
            intent.putExtra("isDarkMode", isDarkMode);
            startActivity(intent);
        });

        // Set initial theme
        applyTheme();
    }

    private void toggleTheme() {
        isDarkMode = !isDarkMode;
        applyTheme();
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Switch to Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            container.setBackgroundColor(Color.parseColor("#000000"));
            btnTheme.setColorFilter(Color.WHITE);

            tvAppName.setTextColor(Color.WHITE);
            tvEssentialsHeader.setTextColor(Color.WHITE);
            tvFinanceHeader.setTextColor(Color.WHITE);
            tvInvestmentHeader.setTextColor(Color.WHITE);
            tvHealthHeader.setTextColor(Color.WHITE);

            // Essentials
            tvSimpleName.setTextColor(Color.WHITE);
            tvScientificName.setTextColor(Color.WHITE);
            tvPercentageName.setTextColor(Color.WHITE);
            tvFuelCostName.setTextColor(Color.WHITE);

            // Finance
            tvLoanEMIName.setTextColor(Color.WHITE);
            tvInterestRateName.setTextColor(Color.WHITE);
            tvCompoundInterestName.setTextColor(Color.WHITE);
            tvSalaryName.setTextColor(Color.WHITE);
            tvGSTName.setTextColor(Color.WHITE);
            tvFinancialGoalName.setTextColor(Color.WHITE);
            tvInflationName.setTextColor(Color.WHITE);
            tvDiscountName.setTextColor(Color.WHITE);

            // Investment
            tvSIPName.setTextColor(Color.WHITE);
            tvFDName.setTextColor(Color.WHITE);
            tvMutualFundsName.setTextColor(Color.WHITE);

            // Health
            tvBMIName.setTextColor(Color.WHITE);
            tvIdealWeightName.setTextColor(Color.WHITE);
            tvBodyFatName.setTextColor(Color.WHITE);

            // Card Backgrounds
            updateCardBackground(btnSimple, "#1A1A1A");
            updateCardBackground(btnScientific, "#1A1A1A");
            updateCardBackground(btnPercentage, "#1A1A1A");
            updateCardBackground(btnFuelCost, "#1A1A1A");

            updateCardBackground(btnLoanEMI, "#1A1A1A");
            updateCardBackground(btnInterestRate, "#1A1A1A");
            updateCardBackground(btnCompoundInterest, "#1A1A1A");
            updateCardBackground(btnSalary, "#1A1A1A");
            updateCardBackground(btnGST, "#1A1A1A");
            updateCardBackground(btnFinancialGoal, "#1A1A1A");
            updateCardBackground(btnInflation, "#1A1A1A");
            updateCardBackground(btnDiscount, "#1A1A1A");

            updateCardBackground(btnSIP, "#1A1A1A");
            updateCardBackground(btnFD, "#1A1A1A");
            updateCardBackground(btnMutualFunds, "#1A1A1A");

            updateCardBackground(btnBMI, "#1A1A1A");
            updateCardBackground(btnIdealWeight, "#1A1A1A");
            updateCardBackground(btnBodyFat, "#1A1A1A");

        } else {
            // Switch to Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            container.setBackgroundColor(Color.parseColor("#FFFFFF"));
            btnTheme.setColorFilter(Color.BLACK);

            tvAppName.setTextColor(Color.BLACK);
            tvEssentialsHeader.setTextColor(Color.BLACK);
            tvFinanceHeader.setTextColor(Color.BLACK);
            tvInvestmentHeader.setTextColor(Color.BLACK);
            tvHealthHeader.setTextColor(Color.BLACK);

            // Essentials
            tvSimpleName.setTextColor(Color.BLACK);
            tvScientificName.setTextColor(Color.BLACK);
            tvPercentageName.setTextColor(Color.BLACK);
            tvFuelCostName.setTextColor(Color.BLACK);

            // Finance
            tvLoanEMIName.setTextColor(Color.BLACK);
            tvInterestRateName.setTextColor(Color.BLACK);
            tvCompoundInterestName.setTextColor(Color.BLACK);
            tvSalaryName.setTextColor(Color.BLACK);
            tvGSTName.setTextColor(Color.BLACK);
            tvFinancialGoalName.setTextColor(Color.BLACK);
            tvInflationName.setTextColor(Color.BLACK);
            tvDiscountName.setTextColor(Color.BLACK);

            // Investment
            tvSIPName.setTextColor(Color.BLACK);
            tvFDName.setTextColor(Color.BLACK);
            tvMutualFundsName.setTextColor(Color.BLACK);

            // Health
            tvBMIName.setTextColor(Color.BLACK);
            tvIdealWeightName.setTextColor(Color.BLACK);
            tvBodyFatName.setTextColor(Color.BLACK);

            // Card Backgrounds
            updateCardBackground(btnSimple, "#F2F2F2");
            updateCardBackground(btnScientific, "#F2F2F2");
            updateCardBackground(btnPercentage, "#F2F2F2");
            updateCardBackground(btnFuelCost, "#F2F2F2");

            updateCardBackground(btnLoanEMI, "#F2F2F2");
            updateCardBackground(btnInterestRate, "#F2F2F2");
            updateCardBackground(btnCompoundInterest, "#F2F2F2");
            updateCardBackground(btnSalary, "#F2F2F2");
            updateCardBackground(btnGST, "#F2F2F2");
            updateCardBackground(btnFinancialGoal, "#F2F2F2");
            updateCardBackground(btnInflation, "#F2F2F2");
            updateCardBackground(btnDiscount, "#F2F2F2");

            updateCardBackground(btnSIP, "#F2F2F2");
            updateCardBackground(btnFD, "#F2F2F2");
            updateCardBackground(btnMutualFunds, "#F2F2F2");

            updateCardBackground(btnBMI, "#F2F2F2");
            updateCardBackground(btnIdealWeight, "#F2F2F2");
            updateCardBackground(btnBodyFat, "#F2F2F2");
        }
    }

    private void updateCardBackground(LinearLayout card, String color) {
        GradientDrawable drawable = (GradientDrawable) card.getBackground();
        drawable.setColor(Color.parseColor(color));
    }
}
