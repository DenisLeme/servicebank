package com.empresa.banco.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CreateAccountDTO {
    @NotBlank
    private String numeroConta;
    @NotBlank
    @Size(min=3)
    private String nomeTitular;
    @NotNull
    @DecimalMin(value="0.00")
    private BigDecimal saldo;

    public String getNumeroConta(){return numeroConta;}
    public void setNumeroConta(String n){this.numeroConta=n;}
    public String getNomeTitular(){return nomeTitular;}
    public void setNomeTitular(String n){this.nomeTitular=n;}
    public BigDecimal getSaldo(){return saldo;}
    public void setSaldo(BigDecimal s){this.saldo=s;}
}
