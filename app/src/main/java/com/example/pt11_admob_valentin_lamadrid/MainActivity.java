package com.example.pt11_admob_valentin_lamadrid;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.MobileAds;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar Mobile Ads SDK
        new Thread(() -> {
            MobileAds.initialize(this, initializationStatus -> {});
        }).start();

        Button btnBanner = findViewById(R.id.btnBanner);
        Button btnInterstitial = findViewById(R.id.btnInterstitial);

        btnBanner.setOnClickListener(v -> {
            if (isNetworkAvailable()) {
                startActivity(new Intent(MainActivity.this, BannerActivity.class));
            } else {
                showNoInternetToast();
            }
        });

        btnInterstitial.setOnClickListener(v -> {
            if (isNetworkAvailable()) {
                startActivity(new Intent(MainActivity.this, InterstitialActivity.class));
            } else {
                showNoInternetToast();
            }
        });
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private void showNoInternetToast() {
        Toast.makeText(this, "No hay conexión a Internet. Por favor, conéctate para ver anuncios.", Toast.LENGTH_SHORT).show();
    }
}
