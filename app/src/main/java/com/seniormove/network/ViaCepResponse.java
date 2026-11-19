package com.seniormove.network;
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
    public boolean isErro() { return Boolean.TRUE.equals(erro); }
}
