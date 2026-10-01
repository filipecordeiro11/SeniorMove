package com.seniormove.ui.saude;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.material.checkbox.MaterialCheckBox;
import com.seniormove.R;
import com.seniormove.model.CatalogoSaude;
import com.seniormove.model.Idoso;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.ui.idoso.IdosoListActivity;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Cadastro das doenças e restrições físicas de um idoso. */
public class SaudeFormActivity extends BaseActivity {

    private IdosoRepository repository;
    private Idoso idoso;
    private final List<MaterialCheckBox> checksDoencas = new ArrayList<>();
    private final List<MaterialCheckBox> checksRestricoes = new ArrayList<>();
    private TextView txtAplicadas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saude_form);
        configurarToolbar(getString(R.string.menu_saude), true);

        repository = new IdosoRepository(this);
        idoso = repository.buscarPorId(getIntent().getIntExtra(IdosoListActivity.EXTRA_IDOSO_ID, 0));
        if (idoso == null) {
            finish();
            return;
        }

        ((TextView) findViewById(R.id.txtSaudeIdoso)).setText(idoso.getNome());
        txtAplicadas = findViewById(R.id.txtRestricoesAplicadas);

        List<String> doencasMarcadas = CatalogoSaude.paraLista(idoso.getDoencas());
        List<String> restricoesMarcadas = CatalogoSaude.paraLista(idoso.getRestricoes());

        LinearLayout containerDoencas = findViewById(R.id.containerDoencas);
        for (String doenca : CatalogoSaude.doencas()) {
            MaterialCheckBox check = criarCheckbox(doenca, doencasMarcadas.contains(doenca));
            check.setOnCheckedChangeListener((botao, marcado) -> atualizarRestricoesAplicadas());
            containerDoencas.addView(check);
            checksDoencas.add(check);
        }

        LinearLayout containerRestricoes = findViewById(R.id.containerRestricoes);
        for (String restricao : CatalogoSaude.RESTRICOES) {
            MaterialCheckBox check = criarCheckbox(restricao, restricoesMarcadas.contains(restricao));
            containerRestricoes.addView(check);
            checksRestricoes.add(check);
        }

        atualizarRestricoesAplicadas();
        findViewById(R.id.btnSalvarSaude).setOnClickListener(v -> salvar());
    }

    /** Mostra as restrições que as doenças marcadas trazem automaticamente. */
    private void atualizarRestricoesAplicadas() {
        Set<String> aplicadas = new LinkedHashSet<>();
        for (String doenca : marcados(checksDoencas)) {
            aplicadas.addAll(CatalogoSaude.restricoesDaDoenca(doenca));
        }
        String texto = aplicadas.isEmpty() ? getString(R.string.nenhuma) : TextUtils.join(", ", aplicadas);
        txtAplicadas.setText(getString(R.string.restricoes_aplicadas, texto));
    }

    private List<String> marcados(List<MaterialCheckBox> checks) {
        List<String> marcados = new ArrayList<>();
        for (MaterialCheckBox check : checks) {
            if (check.isChecked()) marcados.add(check.getText().toString());
        }
        return marcados;
    }

    private void salvar() {
        idoso.setDoencas(CatalogoSaude.paraTexto(marcados(checksDoencas)));
        idoso.setRestricoes(CatalogoSaude.paraTexto(marcados(checksRestricoes)));
        repository.salvar(idoso);
        finalizarComMensagem("Saúde de " + idoso.getNome() + " atualizada!");
    }
}
