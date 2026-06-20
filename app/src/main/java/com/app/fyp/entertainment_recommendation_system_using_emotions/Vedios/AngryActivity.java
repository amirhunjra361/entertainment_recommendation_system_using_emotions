package com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.app.fyp.entertainment_recommendation_system_using_emotions.Detection.Playvedios;
import com.app.fyp.entertainment_recommendation_system_using_emotions.R;

public class AngryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_angry);
    }

    public void angryone(View view) {
        Intent intent = new Intent(getApplicationContext(), Playvedios.class);
        intent.setAction(Intent.ACTION_SEND);
        intent.putExtra("mood", "Angry");
        intent.putExtra("url", "https://www.youtube.com/watch?v=668nUCeBHyY");
        startActivity(intent);
    }

    public void angrytwo(View view) {
        Intent intent = new Intent(getApplicationContext(), Playvedios.class);
        intent.setAction(Intent.ACTION_SEND);
        intent.putExtra("mood", "Angry");
        intent.putExtra("url", "https://www.youtube.com/watch?v=668nUCeBHyY");
        startActivity(intent);
    }
}