package com.example.f1app;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class VideoActivity extends AppCompatActivity {

    private WebView webViewVideo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);

        webViewVideo = findViewById(R.id.webViewVideo);

        // Configuración segura de WebView
        WebSettings webSettings = webViewVideo.getSettings();
        webSettings.setJavaScriptEnabled(true); // Seguro para contenido de YouTube
        webViewVideo.setWebViewClient(new WebViewClient());

        // ID del video de YouTube
        String videoId = "7U_fFy9vOyY";
        String html = "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/"
                + videoId + "\" frameborder=\"0\" allowfullscreen></iframe>";

        webViewVideo.loadDataWithBaseURL("https://www.youtube.com", html, "text/html", "utf-8", null);

        // Manejar botón de atrás y gestos modernos
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webViewVideo.canGoBack()) {
                    webViewVideo.goBack();
                } else {
                    finish(); // Evita usar el deprecated onBackPressed()
                }
            }
        });
    }
}


