package com.example.Project.customers.dtos;
import com.example.Project.enums.CustomerType;
import jakarta.validation.constraints.*;

public class CreateCustomerRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 100,
            message = "Full name must be between 3 and 100 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    @Pattern(
            regexp = "^\\+?[0-9]{10,15}$",
            message = "Invalid phone number"
    )
    private String phone;

    @NotNull(message = "Customer type is required")
    private CustomerType type;

    @Size(max = 150,
            message = "Company name must not exceed 150 characters")
    private String companyName;

    @Positive(message = "Tax number must be positive")
    private Integer taxNumber;

}