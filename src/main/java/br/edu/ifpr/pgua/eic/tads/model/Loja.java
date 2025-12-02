package br.edu.ifpr.pgua.eic.tads.model;

public class Loja {
    private int idLoja;
    private String nomeLoja;
    private String cnpj;
    private String endereco;
    private String email;
    private String telefone;

    public Loja(String nomeLoja, String cnpj, String endereco, String email, String telefone) {
        this.nomeLoja = nomeLoja;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.email = email;
        this.telefone = telefone;
    }

    public Loja(int idLoja, String nomeLoja, String cnpj, String endereco, String email, String telefone) {
        this(nomeLoja, cnpj, endereco, email, telefone);
        this.idLoja = idLoja;
    }

    // Getters
    public int getIdLoja() {
        return idLoja;
    }

    public String getNomeLoja() {
        return nomeLoja;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    // Setters
    public void setIdLoja(int idLoja) {
        this.idLoja = idLoja;
    }

    public void setNomeLoja(String nomeLoja) {
        this.nomeLoja = nomeLoja;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Loja{" +
                "idLoja=" + idLoja +
                ", nomeLoja='" + nomeLoja + '\'' +
                ", cnpj='" + cnpj + '\'' +
                ", endereco='" + endereco + '\'' +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '\'' +
                '}';
    }
}
