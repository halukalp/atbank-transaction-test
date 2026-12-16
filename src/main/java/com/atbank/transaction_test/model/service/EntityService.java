package com.atbank.transaction_test.model.service;

import java.util.List;

public interface EntityService<E, I>
{
    List<E> getAll();

    E insert(E entity);
}

