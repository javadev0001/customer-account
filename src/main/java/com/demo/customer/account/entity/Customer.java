package com.demo.customer.account.entity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
@Entity
@Table(name = "CUSTOMERS")
@Schema(description = "Customer Account Information")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Customer ID", example = "1")
    private Long customerId;

    @Schema(description = "Customer First Name", example = "Nikhil")
    private String firstName;

    @Schema(description = "Customer Last Name", example = "Kande")
    private String lastName;

    @Schema(description = "Customer Email", example = "nikhil@gmail.com")
    private String email;

    @Schema(description = "Phone Number", example = "9876543210")
    private String phoneNumber;

    @Schema(description = "Account Balance", example = "10000.50")
    private Double accountBalance;
    public Customer() {
    }

    public Customer(Long customerId,
                    String firstName,
                    String lastName,
                    String email,
                    String phoneNumber,
                    Double accountBalance) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.accountBalance = accountBalance;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(Double accountBalance) {
        this.accountBalance = accountBalance;
    }
}
