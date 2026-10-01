package com.seniormove.ui.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.seniormove.R;
import com.seniormove.ui.menu.MenuActivity;
public class LoginActivity extends AppCompatActivity {

    public static final String PREFS_NAME = "seniormove_prefs";
    public static final String CHAVE_PERFIL = "perfil";
    public static final String PERFIL_CUIDADOR = "CUIDADOR";
    public static final String PERFIL_ADMIN = "ADMINISTRADOR";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        findViewById(R.id.btnCuidador).setOnClickListener(v -> entrarComo(PERFIL_CUIDADOR));
        findViewById(R.id.btnAdministrador).setOnClickListener(v -> entrarComo(PERFIL_ADMIN));
    }

    private void entrarComo(String perfil) {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(CHAVE_PERFIL, perfil).apply();

        Intent intent = new Intent(this, MenuActivity.class);
        startActivity(intent);
        finish();
    }
}
