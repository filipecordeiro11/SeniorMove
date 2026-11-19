package com.seniormove.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.seniormove.model.Usuario;
import com.seniormove.ui.login.LoginActivity;

/** Guarda quem está logado (usuário e perfil) e responde "esse usuário é administrador?". */
public final class Sessao {

    private Sessao() { }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(LoginActivity.PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static void entrar(Context context, Usuario usuario) {
        prefs(context).edit()
                .putString(LoginActivity.CHAVE_USUARIO, usuario.getLogin())
                .putString(LoginActivity.CHAVE_PERFIL, usuario.getPerfil())
                .apply();
    }

    public static void sair(Context context) {
        prefs(context).edit()
                .remove(LoginActivity.CHAVE_USUARIO)
                .remove(LoginActivity.CHAVE_PERFIL)
                .apply();
    }

    public static String usuario(Context context) {
        return prefs(context).getString(LoginActivity.CHAVE_USUARIO, "");
    }

    public static String perfil(Context context) {
        return prefs(context).getString(LoginActivity.CHAVE_PERFIL, Usuario.PERFIL_CUIDADOR);
    }

    public static boolean isAdmin(Context context) {
        return Usuario.PERFIL_ADMIN.equals(perfil(context));
    }
}
