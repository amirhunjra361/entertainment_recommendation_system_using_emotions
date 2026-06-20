package com.app.fyp.entertainment_recommendation_system_using_emotions.Detection;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.app.fyp.entertainment_recommendation_system_using_emotions.R;

public class Playvedios extends AppCompatActivity {
    String mood,urlvedio;
    WebView wv1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playvedios);
        Intent intent = getIntent();
        mood = intent.getStringExtra("mood");
        urlvedio = intent.getStringExtra("url");
        // Initialize WebView
        wv1=(WebView)findViewById(R.id.webview);


        wv1.setWebViewClient(new MyWebViewClient());

        String url = urlvedio;
        wv1.getSettings().setJavaScriptEnabled(true);
        wv1.loadUrl(url); // load the url on the web view
    }

    private class MyWebViewClient extends WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url); // load the url
            return true;
        }
    }
}