package com.seniormove.ui.exercicio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Exercicio;
import com.seniormove.repository.ExercicioRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.ui.login.LoginActivity;

import java.util.List;

public class ExercicioListActivity extends BaseActivity {

    public static final String EXTRA_EXERCICIO_ID = "exercicio_id";

    private ExercicioRepository repository;
    private RecyclerView recyclerView;
    private String perfil;
    private boolean podeEditar;
    private ActivityResultLauncher<Intent> launcherFormulario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercicio_list);
        configurarToolbar(getString(R.string.menu_exercicios), true);
        launcherFormulario = criarLauncherDeFormulario();

        repository = new ExercicioRepository(this);
        recyclerView = findViewById(R.id.recyclerExercicios);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        perfil = getIntent().getStringExtra(LoginActivity.CHAVE_PERFIL);
        podeEditar = LoginActivity.PERFIL_ADMIN.equals(perfil);

        configurarEstadoVazio(R.drawable.ic_exercicios,
                getString(R.string.exercicios_vazio_titulo),
                getString(podeEditar ? R.string.vazio_dica_adicionar : R.string.vazio_dica_exercicio_cuidador));

        View fab = findViewById(R.id.fabNovoExercicio);
        fab.setVisibility(podeEditar ? View.VISIBLE : View.GONE);
        fab.setOnClickListener(v ->
                launcherFormulario.launch(new Intent(this, ExercicioFormActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }

    private void carregarLista() {
        List<Exercicio> lista = repository.listarTodos();
        atualizarEstadoVazio(lista.isEmpty(), recyclerView);

        ExercicioAdapter adapter = new ExercicioAdapter(lista, exercicio -> {
            if (!podeEditar) {
                mostrarMensagem("Apenas o Administrador pode editar exercícios.");
                return;
            }
            Intent intent = new Intent(this, ExercicioFormActivity.class);
            intent.putExtra(EXTRA_EXERCICIO_ID, exercicio.getId());
            launcherFormulario.launch(intent);
        });
        recyclerView.setAdapter(adapter);
    }
}
