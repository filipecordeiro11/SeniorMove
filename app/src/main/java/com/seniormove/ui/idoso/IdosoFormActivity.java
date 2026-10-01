package com.seniormove.ui.idoso;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;

import com.seniormove.R;
import com.seniormove.model.Idoso;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;

public class IdosoFormActivity extends BaseActivity {

    private IdosoRepository repository;
    private Idoso idosoAtual;
    private EditText edtNome, edtIdade, edtTelefone;
    private CheckBox chkAtivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_idoso_form);

        repository = new IdosoRepository(this);
        edtNome = findViewById(R.id.edtNome);
        edtIdade = findViewById(R.id.edtIdade);
        edtTelefone = findViewById(R.id.edtTelefone);
        chkAtivo = findViewById(R.id.chkAtivo);

        int idosoId = getIntent().getIntExtra(IdosoListActivity.EXTRA_IDOSO_ID, 0);
        if (idosoId != 0) {
            configurarToolbar(getString(R.string.editar_idoso), true);
            idosoAtual = repository.buscarPorId(idosoId);
            preencherCampos();
            findViewById(R.id.btnExcluir).setVisibility(View.VISIBLE);
        } else {
            configurarToolbar(getString(R.string.novo_idoso), true);
            idosoAtual = new Idoso();
        }

        findViewById(R.id.btnSalvar).setOnClickListener(v -> salvar());
        findViewById(R.id.btnExcluir).setOnClickListener(v -> excluir());
    }

    private void preencherCampos() {
        if (idosoAtual == null) return;
        edtNome.setText(idosoAtual.getNome());
        edtIdade.setText(String.valueOf(idosoAtual.getIdade()));
        edtTelefone.setText(idosoAtual.getTelefone());
        chkAtivo.setChecked(idosoAtual.isAtivo());
    }

    private void salvar() {
        String nome = edtNome.getText().toString().trim();
        String idadeStr = edtIdade.getText().toString().trim();

        if (nome.isEmpty() || idadeStr.isEmpty()) {
            mostrarMensagem("Preencha nome e idade.");
            return;
        }

        int idade;
        try {
            idade = Integer.parseInt(idadeStr);
        } catch (NumberFormatException e) {
            mostrarMensagem("Idade inválida.");
            return;
        }

        idosoAtual.setNome(nome);
        idosoAtual.setIdade(idade);
        idosoAtual.setTelefone(edtTelefone.getText().toString().trim());
        idosoAtual.setAtivo(chkAtivo.isChecked());
        repository.salvar(idosoAtual);
        finalizarComMensagem("Idoso salvo!");
    }

    private void excluir() {
        if (idosoAtual != null && idosoAtual.getId() != 0) {
            repository.excluir(idosoAtual);
            finalizarComMensagem("Idoso excluído.");
        }
    }
}
