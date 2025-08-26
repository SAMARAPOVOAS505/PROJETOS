package com.zentech.contratos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zentech.contratos.domain.Contrato;

public interface ContratoRepository extends JpaRepository<Contrato, Integer> {

}
