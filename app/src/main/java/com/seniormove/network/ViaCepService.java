package com.seniormove.network;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

/** API externa ViaCEP: devolve o endereço de um CEP (https://viacep.com.br). */
public interface ViaCepService {

    @GET("ws/{cep}/json/")
    Call<ViaCepResponse> buscar(@Path("cep") String cep);
}
