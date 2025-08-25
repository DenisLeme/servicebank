package com.empresa.banco.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransferResponseDTO {
    private String origem;
    private String destino;
    private BigDecimal valor;
    private LocalDateTime dataHora;

    public TransferResponseDTO(String origem, String destino, BigDecimal valor, LocalDateTime dataHora){
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public String getOrigem(){return origem;}
    public String getDestino(){return destino;}
    public BigDecimal getValor(){return valor;}
    public LocalDateTime getDataHora(){return dataHora;}
}
