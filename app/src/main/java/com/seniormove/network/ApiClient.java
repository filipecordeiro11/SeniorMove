package com.seniormove.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String BASE_URL = "https://api.adviceslip.com/";
    private static AdviceApiService servico;

    public static AdviceApiService getAdviceApiService() {
        if (servico == null) {
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
            servico = retrofit.create(AdviceApiService.class);
        }
        return servico;
    }
}
