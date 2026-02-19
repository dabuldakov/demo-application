package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculationServiceTest {

    @InjectMocks
    private CalculationServiceImpl service;

    @Mock
    private RichClientImpl richClient;

    @Test
    void calculateSum() {
        List<Integer> values = new ArrayList<>();
        values.add(5);
        values.add(6);
        values.add(7);

        Set<String> threadSet = ConcurrentHashMap.newKeySet();

        when(richClient.get(any(RichClient.CurrencyConvert.class)))
                .thenAnswer(invocationOnMock -> {
                    threadSet.add(Thread.currentThread().getName());
                    return 50;
                });

        Integer result = service.calculateSum(values);

        assertEquals(900, result);
        assertEquals(values.size(), threadSet.size());

        verify(richClient, times(3)).get(any(RichClient.CurrencyConvert.class));
    }

    @Test
    void shouldThrow() {
        List<Integer> values = new ArrayList<>();
        values.add(5);
        values.add(6);
        values.add(7);

        when(richClient.get(any(RichClient.CurrencyConvert.class)))
                .thenThrow(new RuntimeException("Rich service error"));

        assertThrows(RuntimeException.class, () -> service.calculateSum(values));
    }

    @Test
    void emptyList() {
        List<Integer> values = new ArrayList<>();

        Integer result = service.calculateSum(values);

        assertEquals(0, result);

        verify(richClient, times(0)).get(any(RichClient.CurrencyConvert.class));
    }
}