package com.empresa.banco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.empresa.banco.entity.Account;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByNumeroConta(String numeroConta);
    boolean existsByNumeroConta(String numeroConta);
    void deleteByNumeroConta(String numeroConta);
}
