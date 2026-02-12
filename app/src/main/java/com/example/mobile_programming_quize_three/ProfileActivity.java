package com.example.mobile_programming_quize_three;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class ProfileActivity extends AppCompatActivity {

    private TextInputEditText etNames;
    private TextInputEditText etEmail;
    private TextInputEditText etPhoneNo;
    private Button btnSave;
    private Button btnViewDetails;
    
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "ProfilePrefs";
    private static final String KEY_NAMES = "names";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PHONE_NO = "phoneNo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Initialize views
        etNames = findViewById(R.id.etNames);
        etEmail = findViewById(R.id.etEmail);
        etPhoneNo = findViewById(R.id.etPhoneNo);
        btnSave = findViewById(R.id.btnSave);
        btnViewDetails = findViewById(R.id.btnViewDetails);

        // Load saved data if exists
        loadSavedData();

        // Save button click listener
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfileData();
            }
        });

        // View Details button click listener
        btnViewDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, DetailActivity.class);
                startActivity(intent);
            }
        });
    }

    private void saveProfileData() {
        String names = etNames.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phoneNo = etPhoneNo.getText().toString().trim();

        // Validate input
        if (names.isEmpty() || email.isEmpty() || phoneNo.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save to SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_NAMES, names);
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PHONE_NO, phoneNo);
        editor.apply();

        Toast.makeText(this, "Profile saved successfully!", Toast.LENGTH_SHORT).show();
    }

    private void loadSavedData() {
        String names = sharedPreferences.getString(KEY_NAMES, "");
        String email = sharedPreferences.getString(KEY_EMAIL, "");
        String phoneNo = sharedPreferences.getString(KEY_PHONE_NO, "");

        if (!names.isEmpty()) {
            etNames.setText(names);
        }
        if (!email.isEmpty()) {
            etEmail.setText(email);
        }
        if (!phoneNo.isEmpty()) {
            etPhoneNo.setText(phoneNo);
        }
    }
}
