package com.dt2.fornecedores.controller;

import com.dt2.fornecedores.model.Fornecedores;
import com.dt2.fornecedores.repositories.FornecedorRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fornecedor")
public class FornecedorController {
    private final FornecedorRepository repository;
    public FornecedorController(FornecedorRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Fornecedores> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public Fornecedores criar(@Valid @RequestBody Fornecedores f){
        try{
            return repository.save(f);
        }catch (Exception e){
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deletar(@Valid @PathVariable int id){
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@Valid @PathVariable int id, @RequestBody Fornecedores popo){
        Fornecedores fornecedores = repository.getReferenceById(id);
        fornecedores.setCnpj(popo.getCnpj());
        fornecedores.setEmailCorporativo(popo.getEmailCorporativo());
        fornecedores.setRazaoSocial(popo.getRazaoSocial());
    }
}
