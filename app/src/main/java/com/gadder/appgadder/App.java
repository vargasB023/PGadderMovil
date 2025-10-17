package com.gadder.appgadder;

import android.app.Application;
import android.content.Context;

public class App extends Application {
    private static App instance;

    @Override
    public void onCreate() {
        super.onCreate();
        // Guardamos una referencia global
        instance = this;
    }

    // Método para obtener un Context válido en cualquier parte de la app
    public static Context getContext() {
        return instance.getApplicationContext();
    }
}