package com.zentech.contratos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zentech.contratos.domain.Contrato;
import com.zentech.contratos.domain.Vendedor;
import com.zentech.contratos.domain.dtos.ContratoDTO;
import com.zentech.contratos.repositories.ContratoRepository;
import com.zentech.contratos.repositories.VendedorRepository;
import com.zentech.contratos.service.exceptions.ObjectnotFoundException;

@Service
public class ContratoService {

    @Autowired
    private ContratoRepository contratoRepository;

    @Autowired
    private VendedorRepository vendedorRepository;

    public Contrato findById(Integer id) {
        Optional<Contrato> obj = contratoRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectnotFoundException("Contrato não encontrado com ID: " + id));
    }

    public List<Contrato> findAll() {
        return contratoRepository.findAll();
    }

    public Contrato create(ContratoDTO dto) {
        Contrato contrato = fromDTO(dto);
        contrato.setId(null);  // garante que será um insert
        return contratoRepository.save(contrato);
    }

    public Contrato update(Integer id, ContratoDTO dto) {
    //    Contrato contratoExistente = findById(id);
        Contrato contratoAtualizado = fromDTO(dto);
        contratoAtualizado.setId(id);
        return contratoRepository.save(contratoAtualizado);
    }

    public void delete(Integer id) {
        findById(id);
        contratoRepository.deleteById(id);
    }

    private Contrato fromDTO(ContratoDTO dto) {
        Vendedor vendedor = vendedorRepository.findById(dto.getVendedorId())
            .orElseThrow(() -> new ObjectnotFoundException("Vendedor não encontrado com ID: " + dto.getVendedorId()));

        return new Contrato(
            dto.getId(),
            vendedor,
            vendedor.getNome(),  // você pode usar dto.getNomeVendedor() caso queira
            dto.getNomeCliente(),
            dto.getCpfCliente(),
            dto.getDataNascimentoCliente(),
            dto.getCep(),
            dto.getModeloCarro(),
            dto.getDataEnvioAdm(),
            dto.getValorVenda(),
            dto.getDataVenda(),
            dto.getComissaoVendedor()
        );
    }
}
