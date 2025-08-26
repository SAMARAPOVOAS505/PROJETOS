package com.zentech.contratos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zentech.contratos.domain.Cliente;



public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

}
