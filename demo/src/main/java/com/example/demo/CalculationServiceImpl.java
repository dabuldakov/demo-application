package com.example.demo;

import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class CalculationServiceImpl implements CalculationService {

    private final RichClient richClient;
    private final ExecutorService executor = Executors.newFixedThreadPool(10);

    private static final Logger log = LoggerFactory.getLogger(CalculationServiceImpl.class);

    @Autowired
    public CalculationServiceImpl(RichClient richClient) {
        this.richClient = richClient;
    }

    @Override
    public Integer calculateSum(List<Integer> values) {
        RichClient.CurrencyConvert currencyConvert = new RichClient.CurrencyConvert("RUS", "EUR");

        return values.stream()
                .map(x -> CompletableFuture.supplyAsync(() -> richNumber(x, currencyConvert), executor))
                .map(CompletableFuture::join)
                .reduce(0, Integer::sum);
    }

    private Integer richNumber(Integer number, RichClient.CurrencyConvert currencyConvert) {
        logging(number);
        return richClient.get(currencyConvert) * number;
    }

    private static void logging(Integer number) {
        Thread currentThread = Thread.currentThread();
        log.info("Обработка числа {} в потоке: {} (ID: {})", number, currentThread.getName(), currentThread.threadId());
    }

    @PreDestroy
    public void cleanup() {
        executor.shutdown();
    }
}
