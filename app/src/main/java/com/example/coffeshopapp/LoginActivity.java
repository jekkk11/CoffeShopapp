package com.example.coffeshopapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private ImageView logo;
    private TextView title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        logo = findViewById(R.id.loginLogo);
        title = findViewById(R.id.loginTitle);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Animation: Slide Up + Fade In
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        logo.startAnimation(slideUp);
        title.startAnimation(slideUp);
        findViewById(R.id.tilEmail).startAnimation(slideUp);
        findViewById(R.id.tilPassword).startAnimation(slideUp);
        btnLogin.startAnimation(slideUp);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Scale animation on click
                v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                        performLogin();
                    }
                }).start();
            }
        });
    }

    private void performLogin() {
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        // Validation: zaki / 123
        if (email.equals("zaki") && pass.equals("123")) {
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        } else {
            Toast.makeText(LoginActivity.this, "Login gagal", Toast.LENGTH_SHORT).show();
        }
    }
}
