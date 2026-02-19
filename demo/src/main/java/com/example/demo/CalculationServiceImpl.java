package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculationServiceImpl implements CalculationService {

    private final RichClient richClient;

    @Autowired
    public CalculationServiceImpl(RichClient richClient) {
        this.richClient = richClient;
    }

    @Override
    public Integer calculateSum(List<Integer> values) {

        return values.stream()
                .map(x -> richNumber(x, new RichClient.CurrencyConvert("RUS", "EUR")))
                .reduce(0, Integer::sum);
    }

    private Integer richNumber(Integer number, RichClient.CurrencyConvert currencyConvert) {
        return richClient.get(currencyConvert) * number;
    }
}
