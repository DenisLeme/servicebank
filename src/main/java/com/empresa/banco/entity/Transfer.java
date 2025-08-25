package com.empresa.banco.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="transferencias")
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="conta_origem_id", nullable=false)
    private Account origem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="conta_destino_id", nullable=false)
    private Account destino;

    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal valor;

    @Column(name="data_hora", nullable=false)
    private LocalDateTime dataHora;

    public Transfer() {}

    public Transfer(Account origem, Account destino, BigDecimal valor, LocalDateTime dataHora) {
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Long getId() { return id; }
    public Account getOrigem() { return origem; }
    public Account getDestino() { return destino; }
    public BigDecimal getValor() { return valor; }
    public LocalDateTime getDataHora() { return dataHora; }
}
