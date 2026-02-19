package com.example.demo;

public interface RichClient {
    Integer get(CurrencyConvert currency);

    record CurrencyConvert (String from, String to) {}
}
