package com.empresa.banco.controller;

import com.empresa.banco.dto.AccountDTO;
import com.empresa.banco.dto.CreateAccountDTO;
import com.empresa.banco.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/contas")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service){
        this.service = service;
    }

    @Operation(summary="Cria uma nova conta")
    @PostMapping
    public ResponseEntity<AccountDTO> create(@Valid @RequestBody CreateAccountDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @Operation(summary="Lista todas as contas")
    @GetMapping
    public List<AccountDTO> list(){
        return service.list();
    }

    @Operation(summary="Obtém uma conta pelo número")
    @GetMapping("/{numeroConta}")
    public AccountDTO get(@PathVariable String numeroConta){
        return service.getDTOByNumero(numeroConta);
    }

    @Operation(summary="Exclui uma conta (saldo deve ser zero)")
    @DeleteMapping("/{numeroConta}")
    public ResponseEntity<Void> delete(@PathVariable String numeroConta){
        service.delete(numeroConta);
        return ResponseEntity.noContent().build();
    }
}
