package com.vaishnavi.Banking.dto;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


public class AccountHolderRequestDto {

    @NotBlank(message = "Name is required")
    private String name;



    @NotNull(message = "Initial balance is required")
    private Double balance;

    // getters & setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }





    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}

