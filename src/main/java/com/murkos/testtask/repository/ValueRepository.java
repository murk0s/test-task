package com.murkos.testtask.repository;

import com.murkos.testtask.model.Value;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ValueRepository extends CrudRepository<Value, Long> {
    List<Value> findAll();
}
