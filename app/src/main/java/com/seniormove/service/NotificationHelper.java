package com.seniormove.service;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import com.seniormove.R;

import java.io.File;

public class NotificationHelper {

    private static final String CANAL_ID = "seniormove_exercicios";

    public static void criarCanal(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel canal = new NotificationChannel(
                    CANAL_ID,
                    "Lembretes de exercício",
                    NotificationManager.IMPORTANCE_HIGH
            );
            canal.setDescription("Notificações de exercício do SeniorMove");
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(canal);
            }
        }
    }
    public static void enviar(Context context, int idNotificacao, String titulo, String mensagem, String fotoPath) {
        Intent confirmar = new Intent(context, ConfirmarNotificacaoReceiver.class);
        confirmar.setAction(ConfirmarNotificacaoReceiver.ACAO_CONFIRMAR);
        confirmar.putExtra(ConfirmarNotificacaoReceiver.EXTRA_NOTIFICACAO_ID, idNotificacao);
        PendingIntent acaoConfirmar = PendingIntent.getBroadcast(
                context,
                idNotificacao, // requestCode único por notificação
                confirmar,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CANAL_ID)
                .setSmallIcon(R.drawable.ic_notificacoes)
                .setColor(ContextCompat.getColor(context, R.color.seniormove_primary))
                .setContentTitle(titulo)
                .setContentText(mensagem)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(mensagem))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .addAction(R.drawable.ic_check, context.getString(R.string.confirmar), acaoConfirmar)
                .setAutoCancel(true);

        // Se o idoso tem foto, ela aparece grande na notificação
        if (fotoPath != null && new File(fotoPath).exists()) {
            Bitmap foto = BitmapFactory.decodeFile(fotoPath);
            if (foto != null) {
                builder.setLargeIcon(foto);
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        NotificationManagerCompat.from(context).notify(idNotificacao, builder.build());
    }
}
