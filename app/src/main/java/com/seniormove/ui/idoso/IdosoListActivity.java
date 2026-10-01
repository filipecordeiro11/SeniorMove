package com.seniormove.ui.idoso;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Idoso;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;

import java.util.List;

public class IdosoListActivity extends BaseActivity {

    public static final String EXTRA_IDOSO_ID = "idoso_id";

    private IdosoRepository repository;
    private RecyclerView recyclerView;
    private ActivityResultLauncher<Intent> launcherFormulario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_idoso_list);
        configurarToolbar(getString(R.string.menu_idosos), true);
        configurarEstadoVazio(R.drawable.ic_idosos,
                getString(R.string.idosos_vazio_titulo),
                getString(R.string.vazio_dica_adicionar));
        launcherFormulario = criarLauncherDeFormulario();

        repository = new IdosoRepository(this);
        recyclerView = findViewById(R.id.recyclerIdosos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.fabNovoIdoso).setOnClickListener(v ->
                launcherFormulario.launch(new Intent(this, IdosoFormActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }

    private void carregarLista() {
        List<Idoso> lista = repository.listarTodos();
        atualizarEstadoVazio(lista.isEmpty(), recyclerView);

        IdosoAdapter adapter = new IdosoAdapter(lista, idoso -> {
            Intent intent = new Intent(this, IdosoFormActivity.class);
            intent.putExtra(EXTRA_IDOSO_ID, idoso.getId());
            launcherFormulario.launch(intent);
        });
        recyclerView.setAdapter(adapter);
    }
}
