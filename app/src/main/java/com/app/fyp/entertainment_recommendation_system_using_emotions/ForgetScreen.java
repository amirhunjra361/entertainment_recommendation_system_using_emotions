package com.app.fyp.entertainment_recommendation_system_using_emotions;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class ForgetScreen extends AppCompatActivity {

    private EditText forgotEmail;
    private Button resetPasswordBtn;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_screen);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Bind UI components
        forgotEmail = findViewById(R.id.forgotEmail);
        resetPasswordBtn = findViewById(R.id.resetPasswordBtn);

        // Set click listener
        resetPasswordBtn.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        String email = forgotEmail.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            forgotEmail.setError("Email is required!");
            forgotEmail.requestFocus();
            return;
        }

        ProgressDialog dialog = ProgressDialog.show(this, "Resetting Password", "Please wait...", false, false);

        mAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {
                    dialog.dismiss();
                    if (task.isSuccessful()) {
                        Toast.makeText(ForgetScreen.this, "Password reset email sent!", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(ForgetScreen.this, "Failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}
