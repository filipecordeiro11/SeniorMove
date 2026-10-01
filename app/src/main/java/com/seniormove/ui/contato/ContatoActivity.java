package com.seniormove.ui.contato;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Idoso;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;

import java.util.List;
public class ContatoActivity extends BaseActivity {

    private IdosoRepository repository;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_simples);
        configurarToolbar(getString(R.string.menu_contato), true);
        configurarEstadoVazio(R.drawable.ic_telefone,
                getString(R.string.idosos_vazio_titulo),
                getString(R.string.contato_vazio_dica));

        repository = new IdosoRepository(this);
        recyclerView = findViewById(R.id.recyclerLista);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Idoso> lista = repository.listarTodos();
        atualizarEstadoVazio(lista.isEmpty(), recyclerView);
        recyclerView.setAdapter(new ContatoAdapter(lista, new ContatoAdapter.OnContatoListener() {
            @Override
            public void onLigar(Idoso idoso) {
                abrirDiscador(idoso);
            }

            @Override
            public void onMensagem(Idoso idoso) {
                abrirMensagem(idoso);
            }
        }));
    }
    private void abrirDiscador(Idoso idoso) {
        String numero = apenasNumero(idoso);
        if (numero.isEmpty()) return;
        iniciar(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + numero)));
    }

    private void abrirMensagem(Idoso idoso) {
        String numero = apenasNumero(idoso);
        if (numero.isEmpty()) return;
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + numero));
        intent.putExtra("sms_body", "Olá, " + idoso.getNome() + "! Já fez o seu exercício de hoje?");
        iniciar(intent);
    }

    private String apenasNumero(Idoso idoso) {
        String telefone = idoso.getTelefone() == null ? "" : idoso.getTelefone();
        return telefone.replaceAll("[^0-9+]", "");
    }

    private void iniciar(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            mostrarMensagem("Este aparelho não tem um app para isso.");
        }
    }
}
