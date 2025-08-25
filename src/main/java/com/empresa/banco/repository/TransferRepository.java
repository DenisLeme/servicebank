package com.empresa.banco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.empresa.banco.entity.Transfer;
import com.empresa.banco.entity.Account;
import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findByOrigemOrDestino(Account origem, Account destino);
}
