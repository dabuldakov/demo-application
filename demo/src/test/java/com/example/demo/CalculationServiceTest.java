package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CalculationServiceTest {

    @InjectMocks
    private CalculationServiceImpl service;

    @Mock
    private RichClientImpl richClient;

    @Test
    void calculateSum(){
        List<Integer> values = new ArrayList<>();
        values.add(5);
        values.add(6);
        values.add(7);

        when(richClient.get(any())).thenReturn(50);

        Integer result = service.calculateSum(values);

        assertEquals(900, result);
    }
}