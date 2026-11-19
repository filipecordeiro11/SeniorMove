package com.seniormove.data.local;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;
import com.seniormove.model.Notificacao;
import com.seniormove.model.Usuario;

@Database(entities = {Idoso.class, Exercicio.class, Notificacao.class, Usuario.class}, version = 3, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instancia;

    public abstract IdosoDao idosoDao();
    public abstract ExercicioDao exercicioDao();
    public abstract NotificacaoDao notificacaoDao();
    public abstract UsuarioDao usuarioDao();

    /** Versão 1 -> 2: foto e endereço do idoso, e a tabela de usuários (login). Os dados antigos são mantidos. */
    private static final Migration MIGRACAO_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("ALTER TABLE idoso ADD COLUMN fotoPath TEXT");
            db.execSQL("ALTER TABLE idoso ADD COLUMN cep TEXT");
            db.execSQL("ALTER TABLE idoso ADD COLUMN logradouro TEXT");
            db.execSQL("ALTER TABLE idoso ADD COLUMN bairro TEXT");
            db.execSQL("ALTER TABLE idoso ADD COLUMN cidade TEXT");
            db.execSQL("CREATE TABLE IF NOT EXISTS usuario (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, "
                    + "login TEXT, senhaHash TEXT, perfil TEXT)");
        }
    };

    /** Versão 2 -> 3: pergunta de segurança (recuperar senha sem internet). */
    private static final Migration MIGRACAO_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("ALTER TABLE usuario ADD COLUMN perguntaSeguranca TEXT");
            db.execSQL("ALTER TABLE usuario ADD COLUMN respostaHash TEXT");
        }
    };

    public static AppDatabase getInstance(Context context) {
        if (instancia == null) {
            synchronized (AppDatabase.class) {
                if (instancia == null) {
                    instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "seniormove.db"
                    ).addMigrations(MIGRACAO_1_2, MIGRACAO_2_3)
                     .allowMainThreadQueries()
                     .build();
                }
            }
        }
        return instancia;
    }
}
