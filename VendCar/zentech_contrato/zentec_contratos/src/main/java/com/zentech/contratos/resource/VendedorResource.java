package com.zentech.contratos.resource;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.zentech.contratos.domain.Vendedor;
import com.zentech.contratos.domain.dtos.VendedorDTO;
import com.zentech.contratos.service.VendedorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/vendedores")
public class VendedorResource {

	@Autowired
	private VendedorService service;

	@GetMapping(value = "/{id}")
	public ResponseEntity<VendedorDTO> findById(@PathVariable Integer id) {
		Vendedor obj = this.service.findById(id);
		return ResponseEntity.ok().body(new VendedorDTO(obj));
	}

	@GetMapping
	public ResponseEntity<List<VendedorDTO>> findAll() {
		List<Vendedor> list = service.findAll();
		List<VendedorDTO> listDTO = list.stream().map(obj -> new VendedorDTO(obj)).collect(Collectors.toList());
		return ResponseEntity.ok().body(listDTO);
	}

	@PostMapping
	public ResponseEntity<VendedorDTO> create(@Valid @RequestBody VendedorDTO objDto) {
		Vendedor newObj = service.create(objDto);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();
		return ResponseEntity.created(uri).build();
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<VendedorDTO> update(@PathVariable Integer id, @Valid @RequestBody VendedorDTO objDTO) {
		Vendedor obj = service.update(id, objDTO);
		return ResponseEntity.ok().body(new VendedorDTO(obj));
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<VendedorDTO> delete(@PathVariable Integer id) {
		service.delete(id);
		return ResponseEntity.noContent().build();

	}
}
