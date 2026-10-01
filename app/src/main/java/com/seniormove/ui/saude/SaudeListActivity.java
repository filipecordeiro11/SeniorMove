package com.seniormove.ui.saude;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Idoso;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.ui.idoso.IdosoListActivity;

import java.util.List;

public class SaudeListActivity extends BaseActivity {

    private IdosoRepository repository;
    private RecyclerView recyclerView;
    private ActivityResultLauncher<Intent> launcherFormulario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_simples);
        configurarToolbar(getString(R.string.menu_saude), true);
        configurarEstadoVazio(R.drawable.ic_saude,
                getString(R.string.idosos_vazio_titulo),
                getString(R.string.saude_vazio_dica));
        launcherFormulario = criarLauncherDeFormulario();

        repository = new IdosoRepository(this);
        recyclerView = findViewById(R.id.recyclerLista);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Idoso> lista = repository.listarTodos();
        atualizarEstadoVazio(lista.isEmpty(), recyclerView);
        recyclerView.setAdapter(new SaudeAdapter(lista, idoso -> {
            Intent intent = new Intent(this, SaudeFormActivity.class);
            intent.putExtra(IdosoListActivity.EXTRA_IDOSO_ID, idoso.getId());
            launcherFormulario.launch(intent);
        }));
    }
}
