package com.empresa.banco.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class TransferRequestDTO {
    @NotBlank
    private String numeroContaOrigem;
    @NotBlank
    private String numeroContaDestino;
    @NotNull
    @DecimalMin(value="0.01")
    private BigDecimal valor;

    public String getNumeroContaOrigem(){return numeroContaOrigem;}
    public void setNumeroContaOrigem(String s){this.numeroContaOrigem=s;}
    public String getNumeroContaDestino(){return numeroContaDestino;}
    public void setNumeroContaDestino(String s){this.numeroContaDestino=s;}
    public BigDecimal getValor(){return valor;}
    public void setValor(BigDecimal v){this.valor=v;}
}
