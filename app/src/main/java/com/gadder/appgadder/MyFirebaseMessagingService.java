package com.gadder.appgadder;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.gadder.appgadder.Views.NotificacionesDeportista;
import com.gadder.appgadder.Views.NotificacionesEntrenador;
import com.gadder.appgadder.Model.SessionManager;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    private static final String TAG = "FCMService";

    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);

        Log.d(TAG, "Mensaje recibido: " + remoteMessage.getData());

        // Obtener datos del mensaje
        String title = remoteMessage.getData().get("nombre_Evento");
        String body = remoteMessage.getData().get("descripcion");
        String tipo = remoteMessage.getData().get("tipo");
        String idEquipo = remoteMessage.getData().get("ID_Equipo");

        // Si no hay título en data, usar notification
        if (title == null && remoteMessage.getNotification() != null) {
            title = remoteMessage.getNotification().getTitle();
            body = remoteMessage.getNotification().getBody();
        }

        // Valores por defecto si están vacíos
        if (title == null) title = "Nuevo Evento";
        if (body == null) body = "Tu equipo tiene un nuevo evento";

        SessionManager session = new SessionManager(getApplicationContext());
        String rol = session.getRol(); // "Entrenador" o "Deportista"

        Log.d(TAG, "Mostrando notificación - Rol: " + rol + ", Título: " + title);

        showNotification(title, body, rol, tipo, idEquipo);
    }

    private void showNotification(String title, String body, String rol, String tipo, String idEquipo) {
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        String channelId = "gadder_channel";

        // Crear canal de notificación para Android 8+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "GADDER Notificaciones",
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notificaciones de eventos y actividades del equipo");
            notificationManager.createNotificationChannel(channel);
        }

        // Intent según el rol
        Intent intent;
        if ("Entrenador".equalsIgnoreCase(rol)) {
            intent = new Intent(this, NotificacionesEntrenador.class);
        } else {
            intent = new Intent(this, NotificacionesDeportista.class);
        }
        
        // Agregar datos extra si están disponibles
        if (tipo != null) intent.putExtra("tipo", tipo);
        if (idEquipo != null) intent.putExtra("ID_Equipo", idEquipo);
        
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Crear notificación
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.drawable.notificaciones)
                .setContentTitle(title)
                .setContentText(body)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setDefaults(NotificationCompat.DEFAULT_ALL);

        // Generar ID único para cada notificación
        int notificationId = (int) System.currentTimeMillis();
        notificationManager.notify(notificationId, builder.build());
        
        Log.d(TAG, "Notificación mostrada con ID: " + notificationId);
    }

    @Override
    public void onNewToken(@NonNull String token) {
        super.onNewToken(token);
        Log.d(TAG, "Nuevo token FCM: " + token);
        
        // Enviar token al backend
        SessionManager session = new SessionManager(getApplicationContext());
        session.saveFirebaseToken(token);
        
        // Aquí podrías llamar a tu API para actualizar el token
        // enviarTokenAlBackend(token);
    }
}