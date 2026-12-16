package com.atbank.transaction_test.model.entity;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Data
@SequenceGenerator(name = "TRANSACTIONS_SEQUENCE", sequenceName = "TEST_TRANSACTIONS_SEQ", initialValue = 1, allocationSize = 1)
@Table(name = "TRANSACTIONS")
@Entity
public class Transaction implements Comparable<Transaction>
{
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TRANSACTIONS_SEQUENCE")
    @Column(name = "TRANSACTION_ID")
    @Id
    private Integer transactionId;

    @Column(name = "PRODUCT_ID")
    private Integer productId;

    @Column(name = "USER_ID")
    private Integer userId;

    @Column(name = "TRANSACTION_TIME")
    private Date transactionTime = new Date();

    @Override
    public int compareTo(Transaction transaction)
    {
        if(transactionTime.compareTo(transaction.transactionTime) < 0)
        {
            return 1;
        }
        else if(transactionTime.compareTo(transaction.transactionTime) > 0)
        {
            return -1;
        }
        else
        {
            return 0;
        }
    }
}
