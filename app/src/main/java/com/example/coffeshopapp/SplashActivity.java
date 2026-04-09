package com.example.coffeshopapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        ImageView imgSplash = findViewById(R.id.imgSplash);
        LinearLayout textContainer = findViewById(R.id.textContainer);
        TextView titleSplash = findViewById(R.id.titleSplash);
        TextView subTitleSplash = findViewById(R.id.subTitleSplash);
        Button btnGetStarted = findViewById(R.id.btnGetStarted);
        View gradientOverlay = findViewById(R.id.gradientOverlay);

        // --- ANIMATIONS ---

        // 1. Background & Overlay Fade In
        imgSplash.setAlpha(0f);
        gradientOverlay.setAlpha(0f);
        imgSplash.animate().alpha(1f).setDuration(1000).start();
        gradientOverlay.animate().alpha(1f).setDuration(1000).start();

        // 2. Image Scale Zoom (0.8 -> 1)
        imgSplash.setScaleX(0.8f);
        imgSplash.setScaleY(0.8f);
        imgSplash.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1500)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        // 3. Text Slide Up
        textContainer.setTranslationY(300f);
        textContainer.setAlpha(0f);
        textContainer.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(500)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        // 4. Button Bounce Effect
        btnGetStarted.setScaleX(0f);
        btnGetStarted.setScaleY(0f);
        btnGetStarted.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1000)
                .setStartDelay(1200)
                .setInterpolator(new AnticipateOvershootInterpolator())
                .start();

        btnGetStarted.setOnClickListener(v -> {
            // Click animation
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                
                // FIXED: Changed HomeActivity to LoginActivity
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
            }).start();
        });
    }
}
