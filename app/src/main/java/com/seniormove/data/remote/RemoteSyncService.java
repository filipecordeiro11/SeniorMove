package com.seniormove.data.remote;

import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;

/** Contrato da persistência remota: o banco local (Room) continua sendo a fonte principal. */
public interface RemoteSyncService {

    /** Diz se a nuvem está configurada (google-services.json presente). */
    boolean disponivel();

    void syncIdoso(Idoso idoso);

    void removerIdoso(int id);

    void syncExercicio(Exercicio exercicio);

    void removerExercicio(int id);
}
