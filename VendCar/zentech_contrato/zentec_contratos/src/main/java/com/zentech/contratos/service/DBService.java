package com.zentech.contratos.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zentech.contratos.domain.Cliente;
import com.zentech.contratos.domain.Contrato;
import com.zentech.contratos.domain.Vendedor;
import com.zentech.contratos.repositories.ClienteRepository;
import com.zentech.contratos.repositories.ContratoRepository;
import com.zentech.contratos.repositories.VendedorRepository;

@Service
public class DBService {
    @Autowired
    private VendedorRepository vendedorRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ContratoRepository contratoRepository;

    public void instanciaDB() {
        Vendedor vendedor1 = new Vendedor(null, "Valdir Cesar", "63653230268", "valdir@mail.com", LocalDate.now());
        Cliente cliente1 = new Cliente(null, "test", "23589897423", "test@gmail.com", LocalDate.now());

        // Primeiro salva vendedor e cliente para gerar IDs
        vendedorRepository.save(vendedor1);
        clienteRepository.save(cliente1);

        Contrato contrato1 = new Contrato(
                null,
                vendedor1,                       // referência do vendedor aqui
                vendedor1.getNome(),
                cliente1.getNome(),
                cliente1.getCpf(),
                LocalDate.of(1990, 1, 1),
                "70658150",
                "Honda Civic",
                LocalDate.of(2025, 8, 1),
                85000.0,
                LocalDate.now(),
                8500.0
        );

        // Atualiza lista de contratos do vendedor
        vendedor1.getContratos().add(contrato1);

        // Salva contrato
        contratoRepository.save(contrato1);

        // Atualiza vendedor para refletir a relação (pode ser opcional dependendo do cascade)
        vendedorRepository.save(vendedor1);
    }
}
