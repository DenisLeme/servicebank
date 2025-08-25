package com.empresa.banco.service;

import com.empresa.banco.dto.AccountDTO;
import com.empresa.banco.dto.CreateAccountDTO;
import com.empresa.banco.entity.Account;
import com.empresa.banco.exception.BusinessException;
import com.empresa.banco.exception.NotFoundException;
import com.empresa.banco.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository){
        this.repository = repository;
    }

    @Transactional
    public AccountDTO create(CreateAccountDTO dto){
        if(repository.existsByNumeroConta(dto.getNumeroConta())){
            throw new BusinessException("Já existe conta com esse número.");
        }
        if(dto.getNomeTitular().trim().length() < 3){
            throw new BusinessException("Nome do titular deve ter pelo menos 3 caracteres.");
        }
        if(dto.getSaldo().compareTo(BigDecimal.ZERO) < 0){
            throw new BusinessException("Saldo inicial não pode ser negativo.");
        }
        Account account = new Account(dto.getNumeroConta().trim(), dto.getNomeTitular().trim(), dto.getSaldo());
        repository.save(account);
        return new AccountDTO(account.getNumeroConta(), account.getNomeTitular(), account.getSaldo());
    }

    @Transactional(readOnly = true)
    public List<AccountDTO> list(){
        return repository.findAll().stream()
                .map(a -> new AccountDTO(a.getNumeroConta(), a.getNomeTitular(), a.getSaldo()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Account getByNumero(String numero){
        return repository.findByNumeroConta(numero).orElseThrow(() -> new NotFoundException("Conta não encontrada."));
    }

    @Transactional(readOnly = true)
    public AccountDTO getDTOByNumero(String numero){
        Account a = getByNumero(numero);
        return new AccountDTO(a.getNumeroConta(), a.getNomeTitular(), a.getSaldo());
    }

    @Transactional
    public void delete(String numero){
        Account a = getByNumero(numero);
        if(a.getSaldo().compareTo(BigDecimal.ZERO) != 0){
            throw new BusinessException("Só é possível excluir uma conta com saldo zero.");
        }
        repository.delete(a);
    }
}
