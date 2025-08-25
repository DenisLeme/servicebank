package com.empresa.banco.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "contas", uniqueConstraints = @UniqueConstraint(name="uk_numero_conta", columnNames = "numero_conta"))
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="numero_conta", nullable=false, unique=true, length=32)
    private String numeroConta;

    @Column(name="nome_titular", nullable=false, length=120)
    private String nomeTitular;

    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal saldo;

    public Account() {}

    public Account(String numeroConta, String nomeTitular, BigDecimal saldo) {
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.saldo = saldo;
    }

    public Long getId() { return id; }
    public String getNumeroConta() { return numeroConta; }
    public void setNumeroConta(String numeroConta) { this.numeroConta = numeroConta; }
    public String getNomeTitular() { return nomeTitular; }
    public void setNomeTitular(String nomeTitular) { this.nomeTitular = nomeTitular; }
    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }
}
