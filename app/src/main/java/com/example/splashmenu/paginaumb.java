package com.example.splashmenu;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class paginaumb extends AppCompatActivity {

    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_paginaumb);

        webView=findViewById(R.id.webView);

        webView.setWebViewClient(new WebViewClient());

        WebSettings settings=
                webView.getSettings();

        settings.setJavaScriptEnabled(true);

        webView.loadUrl(
                "https://www.umb.edu.co/");

    }
}