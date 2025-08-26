package com.zentech.contratos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.zentech.contratos.domain.Pessoa;
import com.zentech.contratos.domain.Vendedor;
import com.zentech.contratos.domain.dtos.VendedorDTO;
import com.zentech.contratos.repositories.PessoaRepository;
import com.zentech.contratos.repositories.VendedorRepository;
import com.zentech.contratos.service.exceptions.ObjectnotFoundException;

import jakarta.validation.Valid;

@Service
public class VendedorService {

	@Autowired
	private VendedorRepository repository;
	@Autowired
	private PessoaRepository pessoaRepository;

	public Vendedor findById(Integer id) {
		Optional<Vendedor> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ObjectnotFoundException("Objeto não encontrado! ID: " + id));
	}

	public List<Vendedor> findAll() {
		return repository.findAll();
	}

	public Vendedor create(VendedorDTO objDTO) {
		objDTO.setId(null);
		validaPorCpfEEmail(objDTO);
		Vendedor newObj = new Vendedor(objDTO);
		return repository.save(newObj);

	}

	public Vendedor update(Integer id, @Valid VendedorDTO objDTO) {
		objDTO.setId(id);
		Vendedor oldObj = findById(id);

		validaPorCpfEEmail(objDTO);
		oldObj = new Vendedor(objDTO);
		return repository.save(oldObj);
	}

	public void delete(Integer id) {
		Vendedor obj = findById(id);
		if (obj.getContratos() != null && !obj.getContratos().isEmpty()) {
		    throw new DataIntegrityViolationException("Vendedor possui vendas em aberto e não pode ser deletado!");
		} else {
		    repository.deleteById(id);
		}

	}

	private void validaPorCpfEEmail(VendedorDTO objDTO) {

		Optional<Pessoa> obj = pessoaRepository.findByCpf(objDTO.getCpf());
		if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
			throw new DataIntegrityViolationException("CPF Já cadastrado no sistema!");
		}

		obj = pessoaRepository.findByEmail(objDTO.getEmail());
		if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
			throw new DataIntegrityViolationException("EMAIL Já cadastrado no sistema!");
		}
	}

}
