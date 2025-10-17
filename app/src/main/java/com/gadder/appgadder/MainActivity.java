package com.gadder.appgadder;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.gadder.appgadder.Views.Home;
import com.google.firebase.analytics.FirebaseAnalytics;

public class MainActivity<val> extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Eventos personalizados
        FirebaseAnalytics instance = FirebaseAnalytics.getInstance(this);
        Bundle bundle = new Bundle();
        bundle.putString("message", "Integracion de Firebase Completa");
        instance.logEvent("InitScreen", bundle);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent irHome = new Intent(MainActivity.this, Home.class);
                startActivity(irHome);
                finish();
            }
        }, 1000);
    }
}