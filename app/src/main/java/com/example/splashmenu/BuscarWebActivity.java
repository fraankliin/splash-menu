package com.example.splashmenu;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class BuscarWebActivity extends AppCompatActivity {

    EditText urlInput;
    Button loadButton;
    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_buscar_web);

        urlInput=findViewById(R.id.urlInput);

        loadButton=findViewById(R.id.loadButton);

        webView=findViewById(R.id.webView);

        webView.setWebViewClient(
                new WebViewClient());

        WebSettings settings=
                webView.getSettings();

        settings.setJavaScriptEnabled(true);

        loadButton.setOnClickListener(v->{

            String url=
                    urlInput.getText()
                            .toString();

            if(!url.startsWith("http")){

                url="https://"+url;

            }

            webView.loadUrl(url);

        });

    }
}
