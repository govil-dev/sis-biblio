package com.acme.oms.infrastructure.adapters.in.rest;

import com.acme.oms.domain.Result;
import com.acme.oms.application.commands.CreateOrderCommand;
import com.acme.oms.domain.DomainError;
import com.acme.oms.domain.PaymentMethod;
import com.acme.oms.domain.ports.in.CreateOrderUseCase;
import com.acme.oms.infrastructure.adapters.in.rest.dtos.CreateOrderRequest;
import com.acme.oms.infrastructure.adapters.in.rest.dtos.CreateOrderResponse;
import com.acme.oms.infrastructure.adapters.in.rest.dtos.ErrorResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    public OrderController(CreateOrderUseCase createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @PostMapping
    public Mono<ResponseEntity<?>> createOrder(@Valid @RequestBody CreateOrderRequest request,
                                               @AuthenticationPrincipal Jwt jwt) {
        String customerId = jwt.getSubject();
        List<CreateOrderCommand.Item> items = request.items().stream()
                .map(i -> new CreateOrderCommand.Item(i.productId(), i.quantity()))
                .toList();

        PaymentMethod paymentMethod;
        try {
            paymentMethod = PaymentMethod.valueOf(request.paymentMethod());
        } catch (IllegalArgumentException e) {
            return Mono.just(ResponseEntity.badRequest()
                    .body(new ErrorResponse("INVALID_PAYMENT_METHOD",
                            "Accepted values: CARD, CREDIT_30_DAYS")));
        }

        CreateOrderCommand command = new CreateOrderCommand(customerId, items, paymentMethod);

        return createOrderUseCase.execute(command)
                .map(result -> switch (result) {
                    case Result.Success<String> s -> ResponseEntity
                            .status(HttpStatus.CREATED)
                            .body((Object) new CreateOrderResponse(s.value(), "PENDING_PAYMENT"));
                    case Result.Failure<String> f -> mapError(f.error());
                });
    }

    private ResponseEntity<Object> mapError(DomainError error) {
        return switch (error) {
            case DomainError.InsufficientStock e -> ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new ErrorResponse("INSUFFICIENT_STOCK",
                            "Products out of stock: " + e.productIds()));
            case DomainError.CreditLimitExceeded e -> ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body(new ErrorResponse("CREDIT_LIMIT_EXCEEDED",
                            "Order total %s exceeds credit limit %s".formatted(e.total(), e.limit())));
            case DomainError.InventoryTimeout e -> ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new ErrorResponse("INVENTORY_TIMEOUT", "Inventory service unavailable, please retry"));
            case DomainError.FraudDetected e -> ResponseEntity
                    .status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(new ErrorResponse("FRAUD_DETECTED", "Too many orders in the last hour"));
            case DomainError.CustomerInactive e -> ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(new ErrorResponse("CUSTOMER_INACTIVE", "Customer account is not active"));
            case DomainError.InvalidOrderSize e -> ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse("INVALID_ORDER_SIZE",
                            "Order must have between 1 and 50 items, got: " + e.size()));
        };
    }
}
