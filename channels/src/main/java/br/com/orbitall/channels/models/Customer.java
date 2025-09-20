package br.com.orbitall.channels.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "CUSTOMERS")
@Data
public class Customer {
    @Id private UUID id;

    @NotBlank(message = "Full name is required")
    @Size(max = 255, message = "Full name must be up to 255 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Size(max = 100, message = "Email must be up to 100 characters")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Phone is required")
    private String phone;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean active;
}