package com.zentech.contratos.domain;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import com.zentech.contratos.domain.dtos.ClienteDTO;
import com.zentech.contratos.domain.enums.Perfil;

import jakarta.persistence.Entity;

@Entity
public class Cliente extends Pessoa {
	private static final long serialVersionUID = 1L;

	/*@JsonIgnore
	@OneToMany(mappedBy = "cliente")
	private List<Contrato> contrato = new ArrayList<>();*/


	public List<Contrato> getContratos() {
		return getContratos();
	}

	public Cliente(Cliente obj) {
		this.id = obj.getId();
		this.nome = obj.getNome();
		this.cpf = obj.getCpf();
		this.email = obj.getEmail();
		this.perfis = obj.getPerfis().stream().map(Perfil::getCodigo).collect(Collectors.toSet());
		this.dataCriacao = obj.getDataCriacao();
		addPerfil(Perfil.CLIENTE);
	}

	public Cliente(ClienteDTO dto) {
		this.id = dto.getId();
		this.nome = dto.getNome();
		this.cpf = dto.getCpf();
		this.email = dto.getEmail();
		this.dataCriacao = dto.getDataCriacao();
		this.perfis = new HashSet<>(dto.getPerfis());
		addPerfil(Perfil.CLIENTE);
	}

	public Cliente(Integer id, String nome, String cpf, String email,  LocalDate dataCriacao) {
		super(id, nome, cpf, email, dataCriacao);
		addPerfil(Perfil.CLIENTE);
	}

	public Cliente() {
		super();
		addPerfil(Perfil.CLIENTE);
	}

}
