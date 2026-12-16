package com.atbank.transaction_test.model.service;

import com.atbank.transaction_test.model.entity.Transaction;
import com.atbank.transaction_test.model.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public abstract class AbstractTransactionService implements EntityService<Transaction, Integer>
{
    @Autowired
    protected TransactionRepository transactionRepository;

    public abstract List<Transaction> findAllByOrderByTransactionTimeDesc();

    public abstract List<Transaction> findAllByUserId(Integer userId);
}
