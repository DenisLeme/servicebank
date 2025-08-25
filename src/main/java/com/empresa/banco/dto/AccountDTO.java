package com.empresa.banco.dto;

import java.math.BigDecimal;

public class AccountDTO {
    private String numeroConta;
    private String nomeTitular;
    private BigDecimal saldo;

    public AccountDTO(String numeroConta, String nomeTitular, BigDecimal saldo){
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.saldo = saldo;
    }

    public String getNumeroConta(){return numeroConta;}
    public String getNomeTitular(){return nomeTitular;}
    public BigDecimal getSaldo(){return saldo;}
}
