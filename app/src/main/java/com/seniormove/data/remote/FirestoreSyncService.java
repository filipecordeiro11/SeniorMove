package com.seniormove.data.remote;

import android.content.Context;
import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;

import java.util.HashMap;
import java.util.Map;

/**
 * Envia os dados para o Firebase Firestore (coleções "idosos" e "exercicios").
 * Se o google-services.json não estiver no projeto, não faz nada e o app segue só com o banco local.
 */
public class FirestoreSyncService implements RemoteSyncService {

    private static final String TAG = "FirestoreSync";
    private final Context context;

    public FirestoreSyncService(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override
    public boolean disponivel() {
        return !FirebaseApp.getApps(context).isEmpty();
    }

    @Override
    public void syncIdoso(Idoso idoso) {
        Map<String, Object> dados = new HashMap<>();
        dados.put("nome", idoso.getNome());
        dados.put("idade", idoso.getIdade());
        dados.put("telefone", idoso.getTelefone());
        dados.put("ativo", idoso.isAtivo());
        dados.put("doencas", idoso.getDoencas());
        dados.put("restricoes", idoso.getRestricoes());
        dados.put("cep", idoso.getCep());
        dados.put("logradouro", idoso.getLogradouro());
        dados.put("bairro", idoso.getBairro());
        dados.put("cidade", idoso.getCidade());
        enviar("idosos", idoso.getId(), dados);
    }

    @Override
    public void removerIdoso(int id) {
        apagar("idosos", id);
    }

    @Override
    public void syncExercicio(Exercicio exercicio) {
        Map<String, Object> dados = new HashMap<>();
        dados.put("nome", exercicio.getNome());
        dados.put("descricao", exercicio.getDescricao());
        dados.put("duracaoMinutos", exercicio.getDuracaoMinutos());
        dados.put("categoria", exercicio.getCategoria());
        dados.put("restricoesIncompativeis", exercicio.getRestricoesIncompativeis());
        enviar("exercicios", exercicio.getId(), dados);
    }

    @Override
    public void removerExercicio(int id) {
        apagar("exercicios", id);
    }

    private void enviar(String colecao, int id, Map<String, Object> dados) {
        if (!disponivel()) return;
        FirebaseFirestore.getInstance().collection(colecao).document(String.valueOf(id)).set(dados)
                .addOnFailureListener(e -> Log.w(TAG, "Falha ao enviar " + colecao + "/" + id, e));
    }

    private void apagar(String colecao, int id) {
        if (!disponivel()) return;
        FirebaseFirestore.getInstance().collection(colecao).document(String.valueOf(id)).delete()
                .addOnFailureListener(e -> Log.w(TAG, "Falha ao apagar " + colecao + "/" + id, e));
    }
}
