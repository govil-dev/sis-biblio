package com.acme.oms.domain.ports.in;

import com.acme.oms.domain.Result;
import com.acme.oms.application.commands.CreateOrderCommand;
import reactor.core.publisher.Mono;

public interface CreateOrderUseCase {
    Mono<Result<String>> execute(CreateOrderCommand command);
}
