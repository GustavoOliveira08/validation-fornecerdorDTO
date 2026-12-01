package com.dt2.fornecedores.repositories;

import com.dt2.fornecedores.model.Fornecedores;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository <Fornecedores, Integer>{
}
