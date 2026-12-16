package com.atbank.transaction_test.controller;

import com.atbank.transaction_test.model.entity.Transaction;
import com.atbank.transaction_test.model.service.AbstractTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RequestMapping("api/transaction")
@RestController
public class TransactionController
{
    @Autowired
    private AbstractTransactionService transactionService;

    @GetMapping("user/{id}")
    public ResponseEntity getTransactionsOfUser(@PathVariable(name = "id") Integer userId)
    {
        List<Transaction> transactionList = transactionService.findAllByUserId(userId);

        return transactionList != null
                ? ResponseEntity.ok(transactionList)
                : new ResponseEntity<>("Transactions are not found.", HttpStatus.NOT_FOUND);
    }


    @PostMapping
    public ResponseEntity<Transaction> save(@RequestBody Transaction transaction)
    {
        transaction.setTransactionTime(new Date());

        Transaction savedTransaction = transactionService.insert(transaction);

        return new ResponseEntity<>(savedTransaction, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllSortByTransactionTime()
    {
        List<Transaction> transactionList = transactionService.findAllByOrderByTransactionTimeDesc();

        // Bu yöntemi çok sayıda veri içeren veritabanlarında kullanmak yerine,
        // JpaRepository üzerinden sort kullanamak daha verimli olacaktır.
        // Collections.sort(transactionList);

        // return new ResponseEntity<>(productList, HttpStatus.OK);
        return  ResponseEntity.ok(transactionList);
    }
}
