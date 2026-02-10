package org.project.datas.repositories;

import org.project.datas.models.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByAccountNumberAndTransactionDateBetween(
            String accountNumber,
            LocalDateTime start,
            LocalDateTime end
    );

    List<Transaction> findByAccountNumber(String accountNumber);
}

