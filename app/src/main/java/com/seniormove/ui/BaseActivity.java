package com.seniormove.ui;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.DrawableRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.snackbar.Snackbar;
import com.seniormove.R;

public abstract class BaseActivity extends AppCompatActivity {

    public static final String EXTRA_MENSAGEM = "mensagem";
    protected void configurarToolbar(String titulo, boolean mostrarVoltar) {
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(titulo);
        if (mostrarVoltar) {
            toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
            toolbar.setNavigationContentDescription(R.string.voltar);
            toolbar.setNavigationOnClickListener(v -> finish());
        }
    }
    protected void mostrarMensagem(String texto) {
        View raiz = findViewById(R.id.raiz);
        if (raiz == null) {
            raiz = findViewById(android.R.id.content);
        }
        Snackbar.make(raiz, texto, Snackbar.LENGTH_SHORT).show();
    }
    protected void configurarEstadoVazio(@DrawableRes int icone, String titulo, String dica) {
        ((ImageView) findViewById(R.id.imgEstadoVazio)).setImageResource(icone);
        ((TextView) findViewById(R.id.txtEstadoVazioTitulo)).setText(titulo);
        ((TextView) findViewById(R.id.txtEstadoVazioDica)).setText(dica);
    }
    protected void atualizarEstadoVazio(boolean vazio, View lista) {
        findViewById(R.id.estadoVazio).setVisibility(vazio ? View.VISIBLE : View.GONE);
        lista.setVisibility(vazio ? View.GONE : View.VISIBLE);
    }
    protected ActivityResultLauncher<Intent> criarLauncherDeFormulario() {
        return registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), resultado -> {
            Intent dados = resultado.getData();
            if (resultado.getResultCode() == RESULT_OK && dados != null) {
                String mensagem = dados.getStringExtra(EXTRA_MENSAGEM);
                if (mensagem != null) {
                    mostrarMensagem(mensagem);
                }
            }
        });
    }protected MaterialCheckBox criarCheckbox(String texto, boolean marcado) {
        MaterialCheckBox checkbox = new MaterialCheckBox(this);
        checkbox.setText(texto);
        checkbox.setTextSize(16);
        checkbox.setChecked(marcado);
        checkbox.setMinimumHeight((int) (48 * getResources().getDisplayMetrics().density));
        return checkbox;
    }protected void finalizarComMensagem(String mensagem) {
        setResult(RESULT_OK, new Intent().putExtra(EXTRA_MENSAGEM, mensagem));
        finish();
    }
}
