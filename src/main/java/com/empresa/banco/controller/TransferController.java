package com.empresa.banco.controller;

import com.empresa.banco.dto.TransferRequestDTO;
import com.empresa.banco.dto.TransferResponseDTO;
import com.empresa.banco.service.TransferService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/transferencias")
public class TransferController {

    private final TransferService service;

    public TransferController(TransferService service){
        this.service = service;
    }

    @Operation(summary="Realiza uma transferência entre contas")
    @PostMapping
    public ResponseEntity<TransferResponseDTO> transfer(@Valid @RequestBody TransferRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.transfer(dto));
    }

    @Operation(summary="Lista todas as transferências")
    @GetMapping
    public List<TransferResponseDTO> listAll(){
        return service.listAll();
    }

    @Operation(summary="Lista transferências por número de conta")
    @GetMapping("/conta/{numeroConta}")
    public List<TransferResponseDTO> listByConta(@PathVariable String numeroConta){
        return service.listByConta(numeroConta);
    }
}
