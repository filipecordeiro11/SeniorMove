package com.seniormove.network;

/** Resposta do ViaCEP. Os nomes dos campos são os mesmos do JSON. */
public class ViaCepResponse {

    private String logradouro;
    private String bairro;
    private String localidade;
    private String uf;
    private Boolean erro;

    public String getLogradouro() { return logradouro; }
    public String getBairro() { return bairro; }
    public String getLocalidade() { return localidade; }
    public String getUf() { return uf; }

    /** O ViaCEP responde {"erro": true} quando o CEP não existe. */
    public boolean isErro() { return Boolean.TRUE.equals(erro); }
}
