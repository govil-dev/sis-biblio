package com.acme.oms.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public record OrderNumber(String value) {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static OrderNumber generate() {
        String date = LocalDate.now().format(DATE_FMT);
        String seq = String.format("%05d", ThreadLocalRandom.current().nextInt(1, 100_000));
        return new OrderNumber("ORD-" + date + "-" + seq);
    }

    public static OrderNumber of(String value) {
        return new OrderNumber(value);
    }
}
