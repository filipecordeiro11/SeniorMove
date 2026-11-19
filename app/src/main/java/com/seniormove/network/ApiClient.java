package com.seniormove.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String VIACEP_URL = "https://viacep.com.br/";
    private static ViaCepService viaCep;

    public static ViaCepService getViaCepService() {
        if (viaCep == null) {
            viaCep = new Retrofit.Builder()
                    .baseUrl(VIACEP_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(ViaCepService.class);
        }
        return viaCep;
    }
}
