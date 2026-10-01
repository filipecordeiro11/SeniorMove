package com.seniormove.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;
import com.seniormove.model.Notificacao;

@Database(entities = {Idoso.class, Exercicio.class, Notificacao.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instancia;

    public abstract IdosoDao idosoDao();
    public abstract ExercicioDao exercicioDao();
    public abstract NotificacaoDao notificacaoDao();

    public static AppDatabase getInstance(Context context) {
        if (instancia == null) {
            synchronized (AppDatabase.class) {
                if (instancia == null) {
                    instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "seniormove.db"
                    ).allowMainThreadQueries()
                     .build();
                }
            }
        }
        return instancia;
    }
}
