package com.app.fyp.entertainment_recommendation_system_using_emotions;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.app.fyp.entertainment_recommendation_system_using_emotions.Authentication.SigninActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Detection.newDetectorActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.History.DetectionHistoryActivity;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

public class Dashboard extends AppCompatActivity {

    private DrawerLayout MainDrawerLayout;
    private NavigationView MAINNavigationView;
    private Button historyBtn;

    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;
    private DatabaseReference profileRef;

    private TextView username, phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        MainDrawerLayout = findViewById(R.id.mandraw);
        historyBtn = findViewById(R.id.historyBtn);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        MAINNavigationView = findViewById(R.id.mainnav);
        View header = MAINNavigationView.getHeaderView(0);
        username = header.findViewById(R.id.nav_username);
        phone = header.findViewById(R.id.nav_user_phone);

        // Fetch profile data from Realtime Database
        if (currentUser != null) {
            String uid = currentUser.getUid();
            profileRef = FirebaseDatabase.getInstance().getReference("profiles").child(uid);
            profileRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        String name = snapshot.child("name").getValue(String.class);
                        String phoneNumber = snapshot.child("phone").getValue(String.class);

                        username.setText(name != null ? name : "No Name");
                        phone.setText(phoneNumber != null ? phoneNumber : "No Phone");
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    Toast.makeText(Dashboard.this, "Failed to load profile", Toast.LENGTH_SHORT).show();
                }
            });
        }

        historyBtn.setOnClickListener(v -> {
            startActivity(new Intent(Dashboard.this, DetectionHistoryActivity.class));
        });

        MAINNavigationView.setNavigationItemSelectedListener(item -> {
            item.setChecked(true);
            MainDrawerLayout.closeDrawers();

            if (item.getItemId() == R.id.nav_logout) {
                mAuth.signOut();

                Toast.makeText(Dashboard.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Dashboard.this, SigninActivity.class));
                finish();
            }else if (item.getItemId() == R.id.nav_profile) {
                startActivity(new Intent(Dashboard.this, Profile.class));

            }
          else if (item.getItemId() == R.id.nav_contact_us) {
                startActivity(new Intent(Dashboard.this, ContactUs.class));

            }else if (item.getItemId() == R.id.nav_help) {
                startActivity(new Intent(Dashboard.this, HelpActivity.class));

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
        startActivity(new Intent(Dashboard.this, newDetectorActivity.class));
    }
}
