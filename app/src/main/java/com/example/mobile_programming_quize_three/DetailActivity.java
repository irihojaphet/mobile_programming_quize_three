package com.example.mobile_programming_quize_three;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private TextView tvNames;
    private TextView tvEmail;
    private TextView tvPhoneNo;
    private TextView tvNoData;
    private android.view.View cardView;
    private Button btnBack;

    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "ProfilePrefs";
    private static final String KEY_NAMES = "names";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PHONE_NO = "phoneNo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Initialize views
        tvNames = findViewById(R.id.tvNames);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhoneNo = findViewById(R.id.tvPhoneNo);
        tvNoData = findViewById(R.id.tvNoData);
        cardView = findViewById(R.id.cardView);
        btnBack = findViewById(R.id.btnBack);

        // Load and display saved data
        loadAndDisplayData();

        // Back button click listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void loadAndDisplayData() {
        String names = sharedPreferences.getString(KEY_NAMES, "");
        String email = sharedPreferences.getString(KEY_EMAIL, "");
        String phoneNo = sharedPreferences.getString(KEY_PHONE_NO, "");

        if (names.isEmpty() && email.isEmpty() && phoneNo.isEmpty()) {
            // No data saved
            tvNoData.setVisibility(View.VISIBLE);
            cardView.setVisibility(View.GONE);
        } else {
            // Display saved data
            tvNoData.setVisibility(View.GONE);
            cardView.setVisibility(View.VISIBLE);
            
            tvNames.setText(names.isEmpty() ? "N/A" : names);
            tvEmail.setText(email.isEmpty() ? "N/A" : email);
            tvPhoneNo.setText(phoneNo.isEmpty() ? "N/A" : phoneNo);
        }
    }
}
