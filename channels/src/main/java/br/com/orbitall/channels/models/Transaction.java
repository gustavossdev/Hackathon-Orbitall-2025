package br.com.orbitall.channels.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "TRANSACTIONS")
@Data
public class Transaction {
    @Id private UUID id;

    @NotNull(message = "Customer ID is required")
    private UUID customerId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotBlank(message = "Card type is required")
    @Pattern(regexp = "DEBIT|CREDIT", message = "Card type must be DEBIT or CREDIT")
    private String cardType;

    private LocalDateTime createdAt;
    private boolean active;
}