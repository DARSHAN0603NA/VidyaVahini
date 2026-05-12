package com.mindmatrix.vidyavahini.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mindmatrix.vidyavahini.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private static final String PREFS = "vidya_prefs";
    private static final String KEY_NAME = "student_name";
    private static final String KEY_PHONE = "student_phone";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // If already logged in, skip
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        if (!TextUtils.isEmpty(prefs.getString(KEY_NAME, ""))) {
            goToMain();
            return;
        }

        binding.btnVerify.setOnClickListener(v -> {
            String name = binding.etName.getText().toString().trim();
            String phone = binding.etPhone.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone) || phone.length() < 10) {
                Toast.makeText(this, "Please enter valid name and 10-digit phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simulated phone verification – in production integrate OTP
            prefs.edit().putString(KEY_NAME, name).putString(KEY_PHONE, phone).apply();
            Toast.makeText(this, "Welcome, " + name + "!", Toast.LENGTH_SHORT).show();
            goToMain();
        });
    }

    private void goToMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
