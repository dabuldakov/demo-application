package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class RichClientImpl implements RichClient {
    @Override
    public Integer get(CurrencyConvert currency) {
        if ("RUS".equals(currency.from()) && "EUR".equals(currency.to()))
            return 100;
        else throw new RuntimeException("No such currency");
    }
}
