package com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.app.fyp.entertainment_recommendation_system_using_emotions.Detection.Playvedios;
import com.app.fyp.entertainment_recommendation_system_using_emotions.R;

public class NeutralActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_neutral);
    }
    public void Neutralone(View view) {
        Intent intent = new Intent(getApplicationContext(), Playvedios.class);
        intent.setAction(Intent.ACTION_SEND);
        intent.putExtra("mood", "Neutral");
        intent.putExtra("url", "https://www.youtube.com/watch?v=668nUCeBHyY");
        startActivity(intent);
    }

    public void Neutraltwo(View view) {
        Intent intent = new Intent(getApplicationContext(), Playvedios.class);
        intent.setAction(Intent.ACTION_SEND);
        intent.putExtra("mood", "Neutral");
        intent.putExtra("url", "https://www.youtube.com/watch?v=zoCGiA6m9f0");
        startActivity(intent);
    }
}