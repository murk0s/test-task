package com.murkos.testtask.service;

import com.murkos.testtask.model.Value;
import com.murkos.testtask.repository.ValueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestTaskService implements ITestTaskService{

    private final ValueRepository valueRepository;

    @Override
    @Transactional
    public void save(Integer value) {
        Value newValue = Value.builder()
                .value(value)
                .build();
        valueRepository.save(newValue);
    }

    @Override
    public List<Integer> getAll() {
        return valueRepository.findAll()
                .stream()
                .map(Value::getValue)
                .sorted()
                .toList();
    }

}
