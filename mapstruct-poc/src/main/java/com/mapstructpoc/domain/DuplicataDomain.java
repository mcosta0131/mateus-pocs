package com.mapstructpoc.domain;

import java.util.Objects;

public class DuplicataDomain {
    private String numeroControleCliente;
    private String segmentoEmpresa;
    private AvalistaDomain avalista;

    // Private constructor for builder
    private DuplicataDomain(Builder builder) {
        this.numeroControleCliente = builder.numeroControleCliente;
        this.segmentoEmpresa = builder.segmentoEmpresa;
        this.avalista = builder.avalista;
    }

    // No-args constructor for frameworks
    public DuplicataDomain() {
    }

    // All-args constructor for manual instantiation
    public DuplicataDomain(String numeroControleCliente, String segmentoEmpresa, AvalistaDomain avalista) {
        this.numeroControleCliente = numeroControleCliente;
        this.segmentoEmpresa = segmentoEmpresa;
        this.avalista = avalista;
    }

    // Builder class
    public static class Builder {
        private String numeroControleCliente;
        private String segmentoEmpresa;
        private AvalistaDomain avalista;

        public Builder numeroControleCliente(String numeroControleCliente) {
            this.numeroControleCliente = numeroControleCliente;
            return this;
        }

        public Builder segmentoEmpresa(String segmentoEmpresa) {
            this.segmentoEmpresa = segmentoEmpresa;
            return this;
        }

        public Builder avalista(AvalistaDomain avalista) {
            this.avalista = avalista;
            return this;
        }

        public DuplicataDomain build() {
            return new DuplicataDomain(this);
        }
    }

    // Static factory method for builder
    public static Builder builder() {
        return new Builder();
    }

    public String getNumeroControleCliente() {
        return numeroControleCliente;
    }

    public void setNumeroControleCliente(String numeroControleCliente) {
        this.numeroControleCliente = numeroControleCliente;
    }

    public String getSegmentoEmpresa() {
        return segmentoEmpresa;
    }

    public void setSegmentoEmpresa(String segmentoEmpresa) {
        this.segmentoEmpresa = segmentoEmpresa;
    }

    public AvalistaDomain getAvalista() {
        return avalista;
    }

    public void setAvalista(AvalistaDomain avalista) {
        this.avalista = avalista;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DuplicataDomain that = (DuplicataDomain) o;
        return Objects.equals(numeroControleCliente, that.numeroControleCliente) &&
               Objects.equals(segmentoEmpresa, that.segmentoEmpresa) &&
               Objects.equals(avalista, that.avalista);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroControleCliente, segmentoEmpresa, avalista);
    }

    @Override
    public String toString() {
        return "DuplicataDomain{" +
               "numeroControleCliente='" + numeroControleCliente + '\'' +
               ", segmentoEmpresa='" + segmentoEmpresa + '\'' +
               ", avalista=" + avalista +
               '}';
    }
    
    // Example of how to use the builder:
    // DuplicataDomain duplicata = DuplicataDomain.builder()
    //     .numeroControleCliente("12345")
    //     .segmentoEmpresa("VAREJO")
    //     .avalista(avalistaDomain)
    //     .build();
}
