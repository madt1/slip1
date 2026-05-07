package com.example.splashapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // 3000 milliseconds = 3 seconds
        int SPLASH_TIME_OUT = 3000;

        new Handler().postDelayed(() -> {
            // This method will be executed once the timer is over
            Intent i = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(i);

            // Close this activity
            finish();
        }, SPLASH_TIME_OUT);
    }
}