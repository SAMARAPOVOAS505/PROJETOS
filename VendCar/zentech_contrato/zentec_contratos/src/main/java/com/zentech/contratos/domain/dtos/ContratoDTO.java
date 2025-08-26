package com.zentech.contratos.domain.dtos;

import java.time.LocalDate;

import com.zentech.contratos.domain.Contrato;

public class ContratoDTO {

    private Integer id;
    private Integer vendedorId;        // referência ao vendedor
    private String nomeVendedor;       // opcional, pode ser preenchido para exibir nome
    private String nomeCliente;
    private String cpfCliente;
    private LocalDate dataNascimentoCliente;
    private String cep;
    private String modeloCarro;
    private LocalDate dataEnvioAdm;
    private Double valorVenda;
    private LocalDate dataVenda;
    private Double comissaoVendedor;

    public ContratoDTO() {
    }

    // Construtor que transforma entidade em DTO
    public ContratoDTO(Contrato contrato) {
        this.id = contrato.getId();
        this.vendedorId = contrato.getVendedor() != null ? contrato.getVendedor().getId() : null;
        this.nomeVendedor = contrato.getNomeVendedor();
        this.nomeCliente = contrato.getNomeCliente();
        this.cpfCliente = contrato.getCpfCliente();
        this.dataNascimentoCliente = contrato.getDataNascimentoCliente();
        this.cep = contrato.getCep();
        this.modeloCarro = contrato.getModeloCarro();
        this.dataEnvioAdm = contrato.getDataEnvioAdm();
        this.valorVenda = contrato.getValorVenda();
        this.dataVenda = contrato.getDataVenda();
        this.comissaoVendedor = contrato.getComissaoVendedor();
    }

    // Getters e setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getVendedorId() {
        return vendedorId;
    }

    public void setVendedorId(Integer vendedorId) {
        this.vendedorId = vendedorId;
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
