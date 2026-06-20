package com.app.fyp.entertainment_recommendation_system_using_emotions.Home;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.app.fyp.entertainment_recommendation_system_using_emotions.Authentication.SigninActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Detection.Detector_Activity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Detection.newDetectorActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.History.DetectionHistoryActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.R;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout MainDrawerLayout;
    private NavigationView MAINNavigationView;
    private Button historyBtn;

    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        MainDrawerLayout = findViewById(R.id.mandraw);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        NavigationView MAINNavigationView = findViewById(R.id.mainnav);
        View header = MAINNavigationView.getHeaderView(0);
        TextView username = header.findViewById(R.id.nav_username);
        TextView phone = header.findViewById(R.id.nav_user_phone);

        SharedPreferences preferences = getSharedPreferences("user_session", MODE_PRIVATE);
        String userName = preferences.getString("username", "Guest");
        String userPhone = preferences.getString("phone", "N/A");
        username.setText(userName);
        phone.setText(userPhone);






        MAINNavigationView.setNavigationItemSelectedListener(item -> {
            item.setChecked(true);
            MainDrawerLayout.closeDrawers();
            int id = item.getItemId();
             if (id == R.id.login) {
                startActivity(new Intent(MainActivity.this, SigninActivity.class));
                finish();
            }

            return true;
        });

        ActionBarDrawerToggle mDrawerToggle = new ActionBarDrawerToggle(
                this, MainDrawerLayout, toolbar, R.string.drawer_open, R.string.drawer_close
        );
        mDrawerToggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.white));
        MainDrawerLayout.addDrawerListener(mDrawerToggle);
        mDrawerToggle.syncState();
    }


    public void next(View view) {
        Intent intent = new Intent(MainActivity.this, newDetectorActivity.class);
        startActivity(intent);
    }


}
