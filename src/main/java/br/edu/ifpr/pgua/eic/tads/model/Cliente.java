package br.edu.ifpr.pgua.eic.tads.model;

public class Cliente {
    private int idCliente;
    private String nomeRazaoSocial;
    private String cpfCnpj;
    private char tipoCliente; // 'P' = Pessoa Física, 'J' = Pessoa Jurídica
    private String endereco;
    private String telefone;
    private String email;

    public Cliente(String nomeRazaoSocial, String cpfCnpj, char tipoCliente, String endereco, String telefone,
            String email) {
        this.nomeRazaoSocial = nomeRazaoSocial;
        this.cpfCnpj = cpfCnpj;
        this.tipoCliente = tipoCliente;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public Cliente(int idCliente, String nomeRazaoSocial, String cpfCnpj, char tipoCliente, String endereco,
            String telefone, String email) {
        this(nomeRazaoSocial, cpfCnpj, tipoCliente, endereco, telefone, email);
        this.idCliente = idCliente;
    }

    // Getters
    public int getIdCliente() {
        return idCliente;
    }

    public String getNomeRazaoSocial() {
        return nomeRazaoSocial;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public char getTipoCliente() {
        return tipoCliente;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setNomeRazaoSocial(String nomeRazaoSocial) {
        this.nomeRazaoSocial = nomeRazaoSocial;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", nomeRazaoSocial='" + nomeRazaoSocial + '\'' +
                ", cpfCnpj='" + cpfCnpj + '\'' +
                ", tipoCliente=" + tipoCliente +
                ", endereco='" + endereco + '\'' +
                ", telefone='" + telefone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
