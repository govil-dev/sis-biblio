package com.acme.oms.domain;

import java.math.BigDecimal;
import java.util.List;

public sealed interface DomainError
        permits DomainError.InsufficientStock,
                DomainError.CreditLimitExceeded,
                DomainError.InventoryTimeout,
                DomainError.FraudDetected,
                DomainError.CustomerInactive,
                DomainError.InvalidOrderSize {

    record InsufficientStock(List<String> productIds) implements DomainError {}

    record CreditLimitExceeded(BigDecimal total, BigDecimal limit) implements DomainError {}

    record InventoryTimeout() implements DomainError {}

    record FraudDetected() implements DomainError {}

    record CustomerInactive() implements DomainError {}

    record InvalidOrderSize(int size) implements DomainError {}
}
