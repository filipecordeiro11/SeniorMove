package com.seniormove.data.remote;

import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;
public interface RemoteSyncService {
    boolean disponivel();

    void syncIdoso(Idoso idoso);

    void removerIdoso(int id);

    void syncExercicio(Exercicio exercicio);

    void removerExercicio(int id);
}
