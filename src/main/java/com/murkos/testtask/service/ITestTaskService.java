package com.murkos.testtask.service;

import java.util.List;

public interface ITestTaskService {
    void save(Integer value);

    List<Integer> getAll();
}
