package com.empresa.banco.service;

import com.empresa.banco.dto.TransferRequestDTO;
import com.empresa.banco.dto.TransferResponseDTO;
import com.empresa.banco.entity.Account;
import com.empresa.banco.entity.Transfer;
import com.empresa.banco.exception.BusinessException;
import com.empresa.banco.repository.TransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransferService {

    private final AccountService accountService;
    private final TransferRepository transferRepository;

    public TransferService(AccountService accountService, TransferRepository transferRepository){
        this.accountService = accountService;
        this.transferRepository = transferRepository;
    }

    @Transactional
    public TransferResponseDTO transfer(TransferRequestDTO dto){
        if(dto.getNumeroContaOrigem().equals(dto.getNumeroContaDestino())){
            throw new BusinessException("Não é permitido transferir para a mesma conta.");
        }
        if(dto.getValor().compareTo(BigDecimal.ZERO) <= 0){
            throw new BusinessException("Valor da transferência deve ser maior que zero.");
        }

        Account origem = accountService.getByNumero(dto.getNumeroContaOrigem());
        Account destino = accountService.getByNumero(dto.getNumeroContaDestino());

        if(origem.getSaldo().compareTo(dto.getValor()) < 0){
            throw new BusinessException("Saldo insuficiente! Seu saldo atual é de R$ " + origem.getSaldo() + ". Transferência não realizada.");
        }

        origem.setSaldo(origem.getSaldo().subtract(dto.getValor()));
        destino.setSaldo(destino.getSaldo().add(dto.getValor()));

        Transfer t = new Transfer(origem, destino, dto.getValor(), LocalDateTime.now());
        transferRepository.save(t);

        return new TransferResponseDTO(origem.getNumeroConta(), destino.getNumeroConta(), t.getValor(), t.getDataHora());
    }

    @Transactional(readOnly = true)
    public List<TransferResponseDTO> listAll(){
        return transferRepository.findAll().stream()
                .map(t -> new TransferResponseDTO(t.getOrigem().getNumeroConta(), t.getDestino().getNumeroConta(), t.getValor(), t.getDataHora()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TransferResponseDTO> listByConta(String numeroConta){
        Account conta = accountService.getByNumero(numeroConta);
        return transferRepository.findByOrigemOrDestino(conta, conta).stream()
                .map(t -> new TransferResponseDTO(t.getOrigem().getNumeroConta(), t.getDestino().getNumeroConta(), t.getValor(), t.getDataHora()))
                .toList();
    }
}
