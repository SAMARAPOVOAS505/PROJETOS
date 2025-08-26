package com.zentech.contratos.resource;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.zentech.contratos.domain.Contrato;
import com.zentech.contratos.domain.dtos.ContratoDTO;
import com.zentech.contratos.service.ContratoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/contratos")
public class ContratoResource {

    @Autowired
    private ContratoService service;

    @GetMapping
    public ResponseEntity<List<ContratoDTO>> findAll() {
        List<Contrato> list = service.findAll();
        List<ContratoDTO> listDTO = list.stream().map(ContratoDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ContratoDTO> findById(@PathVariable Integer id) {
        Contrato obj = service.findById(id);
        return ResponseEntity.ok().body(new ContratoDTO(obj));
    }

    @PostMapping
    public ResponseEntity<ContratoDTO> create(@Valid @RequestBody ContratoDTO dto) {
        Contrato obj = service.create(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new ContratoDTO(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ContratoDTO> update(@PathVariable Integer id, @Valid @RequestBody ContratoDTO dto) {
        Contrato obj = service.update(id, dto);
        return ResponseEntity.ok().body(new ContratoDTO(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
