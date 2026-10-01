package com.seniormove.network;

import retrofit2.Call;
import retrofit2.http.GET;
public interface AdviceApiService {
    @GET("advice")
    Call<AdviceResponse> pegarDicaAleatoria();
}
