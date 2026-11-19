package com.seniormove.ui.idoso;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.FileProvider;

import com.seniormove.R;
import com.seniormove.model.IdadeValidador;
import com.seniormove.model.Idoso;
import com.seniormove.network.ApiClient;
import com.seniormove.network.ViaCepResponse;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.util.FotoUtil;
import com.seniormove.util.Sessao;

import java.io.File;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class IdosoFormActivity extends BaseActivity {

    private IdosoRepository repository;
    private Idoso idosoAtual;
    private EditText edtNome, edtIdade, edtTelefone, edtCep, edtLogradouro, edtBairro, edtCidade;
    private CheckBox chkAtivo;
    private ImageView imgFoto;
    private File fotoArquivo;

    /** Abre a câmera do celular; quando a foto é tirada, reduz o arquivo e mostra no formulário. */
    private final ActivityResultLauncher<Uri> tirarFoto =
            registerForActivityResult(new ActivityResultContracts.TakePicture(), sucesso -> {
                if (sucesso && fotoArquivo != null) {
                    FotoUtil.reduzir(fotoArquivo);
                    idosoAtual.setFotoPath(fotoArquivo.getAbsolutePath());
                    FotoUtil.carregar(imgFoto, idosoAtual.getFotoPath());
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_idoso_form);

        repository = new IdosoRepository(this);
        edtNome = findViewById(R.id.edtNome);
        edtIdade = findViewById(R.id.edtIdade);
        edtTelefone = findViewById(R.id.edtTelefone);
        edtCep = findViewById(R.id.edtCep);
        edtLogradouro = findViewById(R.id.edtLogradouro);
        edtBairro = findViewById(R.id.edtBairro);
        edtCidade = findViewById(R.id.edtCidade);
        chkAtivo = findViewById(R.id.chkAtivo);
        imgFoto = findViewById(R.id.imgFoto);

        int idosoId = getIntent().getIntExtra(IdosoListActivity.EXTRA_IDOSO_ID, 0);
        if (idosoId != 0) {
            configurarToolbar(getString(R.string.editar_idoso), true);
            idosoAtual = repository.buscarPorId(idosoId);
            preencherCampos();
            if (Sessao.isAdmin(this)) {
                findViewById(R.id.btnExcluir).setVisibility(View.VISIBLE);
            }
        } else {
            configurarToolbar(getString(R.string.novo_idoso), true);
            idosoAtual = new Idoso();
        }

        findViewById(R.id.btnFoto).setOnClickListener(v -> abrirCamera());
        findViewById(R.id.btnBuscarCep).setOnClickListener(v -> buscarCep());
        findViewById(R.id.btnSalvar).setOnClickListener(v -> salvar());
        findViewById(R.id.btnExcluir).setOnClickListener(v -> excluir());
    }

    private void preencherCampos() {
        if (idosoAtual == null) return;
        edtNome.setText(idosoAtual.getNome());
        edtIdade.setText(String.valueOf(idosoAtual.getIdade()));
        edtTelefone.setText(idosoAtual.getTelefone());
        edtCep.setText(idosoAtual.getCep());
        edtLogradouro.setText(idosoAtual.getLogradouro());
        edtBairro.setText(idosoAtual.getBairro());
        edtCidade.setText(idosoAtual.getCidade());
        chkAtivo.setChecked(idosoAtual.isAtivo());
        FotoUtil.carregar(imgFoto, idosoAtual.getFotoPath());
    }

    private void abrirCamera() {
        try {
            File pasta = new File(getFilesDir(), "fotos");
            pasta.mkdirs();
            fotoArquivo = new File(pasta, "idoso_" + System.currentTimeMillis() + ".jpg");
            Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", fotoArquivo);
            tirarFoto.launch(uri);
        } catch (Exception e) {
            mostrarMensagem("Não foi possível abrir a câmera.");
        }
    }

    /** API externa (ViaCEP): preenche rua, bairro e cidade a partir do CEP. */
    private void buscarCep() {
        String cep = edtCep.getText().toString().replaceAll("[^0-9]", "");
        if (cep.length() != 8) {
            mostrarMensagem("Digite um CEP com 8 números.");
            return;
        }
        ApiClient.getViaCepService().buscar(cep).enqueue(new Callback<ViaCepResponse>() {
            @Override
            public void onResponse(Call<ViaCepResponse> call, Response<ViaCepResponse> resposta) {
                ViaCepResponse dados = resposta.body();
                if (!resposta.isSuccessful() || dados == null || dados.isErro()) {
                    mostrarMensagem("CEP não encontrado.");
                    return;
                }
                edtLogradouro.setText(dados.getLogradouro());
                edtBairro.setText(dados.getBairro());
                edtCidade.setText(dados.getLocalidade());
            }

            @Override
            public void onFailure(Call<ViaCepResponse> call, Throwable erro) {
                mostrarMensagem("Sem conexão para buscar o CEP.");
            }
        });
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

        String erroIdade = IdadeValidador.validar(idade);
        if (erroIdade != null) {
            mostrarMensagem(erroIdade);
            return;
        }

        idosoAtual.setNome(nome);
        idosoAtual.setIdade(idade);
        idosoAtual.setTelefone(edtTelefone.getText().toString().trim());
        idosoAtual.setCep(edtCep.getText().toString().trim());
        idosoAtual.setLogradouro(edtLogradouro.getText().toString().trim());
        idosoAtual.setBairro(edtBairro.getText().toString().trim());
        idosoAtual.setCidade(edtCidade.getText().toString().trim());
        idosoAtual.setAtivo(chkAtivo.isChecked());
        repository.salvar(idosoAtual);
        finalizarComMensagem("Idoso salvo!");
    }

    private void excluir() {
        if (!Sessao.isAdmin(this)) {
            mostrarMensagem("Apenas o Administrador pode excluir.");
            return;
        }
        if (idosoAtual != null && idosoAtual.getId() != 0) {
            repository.excluir(idosoAtual);
            finalizarComMensagem("Idoso excluído.");
        }
    }
}
