package br.com.caredrop.model;

/** Dados de cadastro de um doador de sangue. */
public class Doador {
    private int id;
    private String nome, cpf, tipoSanguineo, telefone;

    public int getId() {
        return id;
    }

    public void setId(int v) {
        id = v;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String v) {
        nome = v;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String v) {
        cpf = v;
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String v) {
        tipoSanguineo = v;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String v) {
        telefone = v;
    }
}
