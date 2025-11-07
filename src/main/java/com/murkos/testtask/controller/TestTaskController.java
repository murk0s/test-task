package com.murkos.testtask.controller;

import com.murkos.testtask.service.TestTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("test")
@RequiredArgsConstructor
public class TestTaskController {

    private final TestTaskService testTaskService;

    @PostMapping
    public List<Integer> test(@RequestParam("value") Integer value) {
        testTaskService.save(value);
        return testTaskService.getAll();
    }
}
