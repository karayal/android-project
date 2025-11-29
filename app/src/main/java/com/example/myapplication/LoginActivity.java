package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SharedPreferences sharedPreferences = getSharedPreferences("LoginPref", MODE_PRIVATE);

        // If user already logged in, go straight to MainActivity
        if (sharedPreferences.contains("user") && sharedPreferences.contains("pass")) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
            return; // Important: return to prevent rest of the code from running
        }

        binding.loginBtn.setOnClickListener(v -> {
            String user = binding.username.getText().toString();
            String pass = binding.password.getText().toString();

            if (user.equals("Yehya") && pass.equals("Pass")) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("user", user);
                editor.putString("pass", pass);
                editor.apply();

                Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
