package com.app.fyp.entertainment_recommendation_system_using_emotions.SplashScreen;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.app.fyp.entertainment_recommendation_system_using_emotions.Authentication.SigninActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Dashboard;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Home.MainActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashScreen extends AppCompatActivity {

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        mAuth = FirebaseAuth.getInstance(); // Initialize FirebaseAuth
        FirebaseUser currentUser = mAuth.getCurrentUser();

        int delayMillis = 3000;

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (currentUser != null) {
                    // User is already logged in
                    Intent intent = new Intent(SplashScreen.this, Dashboard.class);
                    startActivity(intent);
                } else {
                    // User is not logged in
                    Intent intent = new Intent(SplashScreen.this, SigninActivity.class);
                    startActivity(intent);
                }
                finish(); // Close splash screen
            }
        }, delayMillis);
    }
}
