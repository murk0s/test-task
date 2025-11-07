package com.murkos.testtask.service;

import static org.junit.jupiter.api.Assertions.*;

import com.murkos.testtask.model.Value;
import com.murkos.testtask.repository.ValueRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TestTaskServiceTest {

    @Mock
    private ValueRepository valueRepository;

    @InjectMocks
    private TestTaskService testTaskService;

    @Test
    void save_ShouldSaveValue() {
        Integer testValue = 42;
        Value savedValue = Value.builder()
                .id(1L)
                .value(testValue)
                .build();

        when(valueRepository.save(any(Value.class))).thenReturn(savedValue);

        testTaskService.save(testValue);

        verify(valueRepository, times(1)).save(any(Value.class));
    }

    @Test
    void getAll_ShouldReturnSortedValues() {
        // Given
        Value value1 = Value.builder().id(1L).value(30).build();
        Value value2 = Value.builder().id(2L).value(10).build();
        Value value3 = Value.builder().id(3L).value(20).build();

        List<Value> values = Arrays.asList(value1, value2, value3);
        when(valueRepository.findAll()).thenReturn(values);

        // When
        List<Integer> result = testTaskService.getAll();

        // Then
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(10, result.get(0));
        assertEquals(20, result.get(1));
        assertEquals(30, result.get(2));
        verify(valueRepository, times(1)).findAll();
    }

    @Test
    void getAll_WhenNoValues_ShouldReturnEmptyList() {
        when(valueRepository.findAll()).thenReturn(List.of());

        List<Integer> result = testTaskService.getAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(valueRepository, times(1)).findAll();
    }

    @Test
    void save_WithNullValue_ShouldThrowException() {
        when(valueRepository.save(any(Value.class)))
                .thenThrow(new RuntimeException("Constraint violation"));

        assertThrows(RuntimeException.class, () -> testTaskService.save(null));
    }
}