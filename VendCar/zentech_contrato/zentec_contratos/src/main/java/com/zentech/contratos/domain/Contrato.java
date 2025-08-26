package com.zentech.contratos.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "vendedor_id")
    private Vendedor vendedor;

    private String nomeVendedor;
    private String nomeCliente;
    private String cpfCliente;
    private LocalDate dataNascimentoCliente;
    private String cep;
    private String modeloCarro;
    private LocalDate dataEnvioAdm;
    private Double valorVenda;
    private LocalDate dataVenda;
    private Double comissaoVendedor;

    public Contrato() {
    }

    public Contrato(Integer id, Vendedor vendedor, String nomeVendedor, String nomeCliente, String cpfCliente,
                    LocalDate dataNascimentoCliente, String cep, String modeloCarro, LocalDate dataEnvioAdm,
                    Double valorVenda, LocalDate dataVenda, Double comissaoVendedor) {
        this.id = id;
        this.vendedor = vendedor;
        this.nomeVendedor = nomeVendedor;
        this.nomeCliente = nomeCliente;
        this.cpfCliente = cpfCliente;
        this.dataNascimentoCliente = dataNascimentoCliente;
        this.cep = cep;
        this.modeloCarro = modeloCarro;
        this.dataEnvioAdm = dataEnvioAdm;
        this.valorVenda = valorVenda;
        this.dataVenda = dataVenda;
        this.comissaoVendedor = comissaoVendedor;
    }

    // Getters e setters...

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public String getNomeVendedor() {
        return nomeVendedor;
    }

    public void setNomeVendedor(String nomeVendedor) {
        this.nomeVendedor = nomeVendedor;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getCpfCliente() {
        return cpfCliente;
    }

    public void setCpfCliente(String cpfCliente) {
        this.cpfCliente = cpfCliente;
    }

    public LocalDate getDataNascimentoCliente() {
        return dataNascimentoCliente;
    }

    public void setDataNascimentoCliente(LocalDate dataNascimentoCliente) {
        this.dataNascimentoCliente = dataNascimentoCliente;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getModeloCarro() {
        return modeloCarro;
    }

    public void setModeloCarro(String modeloCarro) {
        this.modeloCarro = modeloCarro;
    }

    public LocalDate getDataEnvioAdm() {
        return dataEnvioAdm;
    }

    public void setDataEnvioAdm(LocalDate dataEnvioAdm) {
        this.dataEnvioAdm = dataEnvioAdm;
    }

    public Double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(Double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public Double getComissaoVendedor() {
        return comissaoVendedor;
    }

    public void setComissaoVendedor(Double comissaoVendedor) {
        this.comissaoVendedor = comissaoVendedor;
    }
}
