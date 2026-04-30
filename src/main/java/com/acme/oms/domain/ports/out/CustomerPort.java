package com.acme.oms.domain.ports.out;

import java.math.BigDecimal;

import reactor.core.publisher.Mono;

public interface CustomerPort {

    Mono<CustomerInfo> findById(String customerId);

    record CustomerInfo(String customerId, boolean active, BigDecimal creditLimit) {}
}
