package com.zentech.contratos.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.zentech.contratos.domain.dtos.VendedorDTO;
import com.zentech.contratos.domain.enums.Perfil;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
public class Vendedor extends Pessoa {
	private static final long serialVersionUID = 1L;

	@JsonIgnore
	@OneToMany(mappedBy = "vendedor")
	private List<Contrato> contratos = new ArrayList<>();

	// Construtor padrão
	public Vendedor() {
		super();
		addPerfil(Perfil.VENDEDOR);
	}

	// Construtor com campos principais
	public Vendedor(Integer id, String nome, String cpf, String email,  LocalDate dataCriacao) {
		super(id, nome, cpf, email, dataCriacao);
		addPerfil(Perfil.VENDEDOR);
	}

	// Construtor que transforma um DTO em entidade
	public Vendedor(VendedorDTO obj) {
		super();
		this.setId(obj.getId());
		this.setNome(obj.getNome());
		this.setCpf(obj.getCpf());
		this.setEmail(obj.getEmail());
		this.setPerfis(obj.getPerfis()); // Assumindo que Pessoa tem setPerfis que aceita Set<Integer>
		this.setDataCriacao(obj.getDataCriacao());
		addPerfil(Perfil.VENDEDOR);
	}

	// Getters e setters para vendas
	public List<Contrato> getContratos() {
		return contratos;
	}

	public void setVendas(List<Contrato> contratos) {
		this.contratos = contratos;
	}
}
