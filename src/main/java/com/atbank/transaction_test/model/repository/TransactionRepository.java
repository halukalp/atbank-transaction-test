package com.atbank.transaction_test.model.repository;

import com.atbank.transaction_test.model.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface TransactionRepository extends JpaRepository<Transaction, Integer>
{
    List<Transaction> findAllByOrderByTransactionTimeDesc();

    Optional<List<Transaction>> findAllByUserId(Integer userId);
}
