package com.seniormove.ui.exercicio;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;

import com.google.android.material.checkbox.MaterialCheckBox;
import com.seniormove.R;
import com.seniormove.model.CatalogoSaude;
import com.seniormove.model.Exercicio;
import com.seniormove.repository.ExercicioRepository;
import com.seniormove.ui.BaseActivity;

import java.util.ArrayList;
import java.util.List;

public class ExercicioFormActivity extends BaseActivity {

    private ExercicioRepository repository;
    private Exercicio exercicioAtual;
    private EditText edtNome, edtDescricao, edtDuracao, edtCategoria;
    private final List<MaterialCheckBox> checksRestricoes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercicio_form);

        repository = new ExercicioRepository(this);
        edtNome = findViewById(R.id.edtNomeExercicio);
        edtDescricao = findViewById(R.id.edtDescricaoExercicio);
        edtDuracao = findViewById(R.id.edtDuracaoExercicio);
        edtCategoria = findViewById(R.id.edtCategoriaExercicio);

        int exercicioId = getIntent().getIntExtra(ExercicioListActivity.EXTRA_EXERCICIO_ID, 0);
        if (exercicioId != 0) {
            configurarToolbar(getString(R.string.editar_exercicio), true);
            for (Exercicio e : repository.listarTodos()) {
                if (e.getId() == exercicioId) {
                    exercicioAtual = e;
                    break;
                }
            }
            preencherCampos();
            findViewById(R.id.btnExcluirExercicio).setVisibility(View.VISIBLE);
        } else {
            configurarToolbar(getString(R.string.novo_exercicio), true);
            exercicioAtual = new Exercicio();
        }

        montarRestricoesIncompativeis();

        findViewById(R.id.btnSalvarExercicio).setOnClickListener(v -> salvar());
        findViewById(R.id.btnExcluirExercicio).setOnClickListener(v -> excluir());
    }

    /** Lista as restrições do catálogo; as marcadas bloqueiam este exercício para idosos com elas. */
    private void montarRestricoesIncompativeis() {
        LinearLayout container = findViewById(R.id.containerRestricoesIncompativeis);
        List<String> marcadas = CatalogoSaude.paraLista(
                exercicioAtual == null ? "" : exercicioAtual.getRestricoesIncompativeis());
        for (String restricao : CatalogoSaude.RESTRICOES) {
            MaterialCheckBox check = criarCheckbox(restricao, marcadas.contains(restricao));
            container.addView(check);
            checksRestricoes.add(check);
        }
    }

    private void preencherCampos() {
        if (exercicioAtual == null) return;
        edtNome.setText(exercicioAtual.getNome());
        edtDescricao.setText(exercicioAtual.getDescricao());
        edtDuracao.setText(String.valueOf(exercicioAtual.getDuracaoMinutos()));
        edtCategoria.setText(exercicioAtual.getCategoria());
    }

    private void salvar() {
        String nome = edtNome.getText().toString().trim();
        String duracaoStr = edtDuracao.getText().toString().trim();

        if (nome.isEmpty() || duracaoStr.isEmpty()) {
            mostrarMensagem("Preencha nome e duração.");
            return;
        }

        int duracao;
        try {
            duracao = Integer.parseInt(duracaoStr);
        } catch (NumberFormatException e) {
            mostrarMensagem("Duração inválida.");
            return;
        }

        exercicioAtual.setNome(nome);
        exercicioAtual.setDescricao(edtDescricao.getText().toString().trim());
        exercicioAtual.setDuracaoMinutos(duracao);
        exercicioAtual.setCategoria(edtCategoria.getText().toString().trim().toUpperCase());
        List<String> incompativeis = new ArrayList<>();
        for (MaterialCheckBox check : checksRestricoes) {
            if (check.isChecked()) incompativeis.add(check.getText().toString());
        }
        exercicioAtual.setRestricoesIncompativeis(CatalogoSaude.paraTexto(incompativeis));
        repository.salvar(exercicioAtual);
        finalizarComMensagem("Exercício salvo!");
    }

    private void excluir() {
        if (exercicioAtual != null && exercicioAtual.getId() != 0) {
            repository.excluir(exercicioAtual);
            finalizarComMensagem("Exercício excluído.");
        }
    }
}
