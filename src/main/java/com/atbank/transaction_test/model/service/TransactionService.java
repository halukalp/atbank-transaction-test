package com.atbank.transaction_test.model.service;

import com.atbank.transaction_test.model.entity.Transaction;
import com.atbank.transaction_test.utility.Util;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService extends AbstractTransactionService
{
    @Override
    public List<Transaction> findAllByOrderByTransactionTimeDesc()
    {
        try
        {
            return transactionRepository.findAllByOrderByTransactionTimeDesc();
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Transaction> findAllByUserId(Integer userId)
    {
        try
        {
            return transactionRepository
                    .findAllByUserId(userId)
                    .orElseThrow(() -> new RuntimeException("Entity is not found."));
        }

        catch (IllegalArgumentException | NullPointerException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Transaction> getAll()
    {
        return transactionRepository.findAll();
    }

    @Override
    public Transaction insert(Transaction entity)
    {
        try
        {
            return transactionRepository.save(entity);
        }
        catch (IllegalArgumentException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
        catch (OptimisticLockingFailureException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }
}
