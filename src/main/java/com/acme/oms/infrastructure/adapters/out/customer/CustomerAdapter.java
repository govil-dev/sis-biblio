package com.acme.oms.infrastructure.adapters.out.customer;

import com.acme.oms.domain.ports.out.CustomerPort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Component
public class CustomerAdapter implements CustomerPort {

    @Override
    public Mono<CustomerInfo> findById(String customerId) {
        return Mono.just(new CustomerInfo(customerId, true, new BigDecimal("10000.00")));
    }
}
