package com.mapstructpoc.domain;

import java.util.Objects;

public class AvalistaDomain {
    private String nomeOuRazaoSocialAvalista;
    private String cpfOuCnpjAvalista;
    private String tipoAval;
    private String bairroAvalista;

    public AvalistaDomain() {
    }

    public AvalistaDomain(String nomeOuRazaoSocialAvalista, String cpfOuCnpjAvalista, String tipoAval, String bairroAvalista) {
        this.nomeOuRazaoSocialAvalista = nomeOuRazaoSocialAvalista;
        this.cpfOuCnpjAvalista = cpfOuCnpjAvalista;
        this.tipoAval = tipoAval;
        this.bairroAvalista = bairroAvalista;
    }

    public String getNomeOuRazaoSocialAvalista() {
        return nomeOuRazaoSocialAvalista;
    }

    public void setNomeOuRazaoSocialAvalista(String nomeOuRazaoSocialAvalista) {
        this.nomeOuRazaoSocialAvalista = nomeOuRazaoSocialAvalista;
    }

    public String getCpfOuCnpjAvalista() {
        return cpfOuCnpjAvalista;
    }

    public void setCpfOuCnpjAvalista(String cpfOuCnpjAvalista) {
        this.cpfOuCnpjAvalista = cpfOuCnpjAvalista;
    }

    public String getTipoAval() {
        return tipoAval;
    }

    public void setTipoAval(String tipoAval) {
        this.tipoAval = tipoAval;
    }

    public String getBairroAvalista() {
        return bairroAvalista;
    }

    public void setBairroAvalista(String bairroAvalista) {
        this.bairroAvalista = bairroAvalista;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AvalistaDomain that = (AvalistaDomain) o;
        return Objects.equals(nomeOuRazaoSocialAvalista, that.nomeOuRazaoSocialAvalista) &&
                Objects.equals(cpfOuCnpjAvalista, that.cpfOuCnpjAvalista) &&
                Objects.equals(tipoAval, that.tipoAval) &&
                Objects.equals(bairroAvalista, that.bairroAvalista);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeOuRazaoSocialAvalista, cpfOuCnpjAvalista, tipoAval, bairroAvalista);
    }

    @Override
    public String toString() {
        return "AvalistaDomain{" +
                "nomeOuRazaoSocialAvalista='" + nomeOuRazaoSocialAvalista + '\'' +
                ", cpfOuCnpjAvalista='" + cpfOuCnpjAvalista + '\'' +
                ", tipoAval='" + tipoAval + '\'' +
                ", bairroAvalista='" + bairroAvalista + '\'' +
                '}';
    }
}