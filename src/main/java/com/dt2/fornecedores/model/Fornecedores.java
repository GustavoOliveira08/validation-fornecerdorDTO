package com.dt2.fornecedores.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CNPJ;

@Entity
public class Fornecedores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Seu leigo isso é obrigatório")
    @Size(min = 3, max = 120, message = "Caraca BICHO!! escreve direito")
    private String razaoSocial;

    @NotBlank(message = "Mn, quer ser fornecedor e não quer colocar CNPJ? Se liga malandro")
    @CNPJ(message = "VC NÃO SABE SEU CNPJ ANIMAL!!!!")
    private String cnpj;

    @NotBlank(message = "Escreve bb")
    @Email(message = "As bb quer o seu email po")
    private String emailCorporativo;

    public Fornecedores(){}

    public Fornecedores(int id, String razaoSocial, String cnpj, String emailCorporativo) {
        this.id = id;
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.emailCorporativo = emailCorporativo;
    }

    public Fornecedores(String razaoSocial, String cnpj, String emailCorporativo) {
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.emailCorporativo = emailCorporativo;
    }

    public int getId() {
        return id;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getEmailCorporativo() {
        return emailCorporativo;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public void setEmailCorporativo(String emailCorporativo) {
        this.emailCorporativo = emailCorporativo;
    }
}
