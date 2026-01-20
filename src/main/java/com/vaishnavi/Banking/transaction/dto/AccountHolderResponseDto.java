package com.vaishnavi.Banking.dto;

public class AccountHolderResponseDto {

    private Long id;
    private String name;

    private Double balance;

    public AccountHolderResponseDto(Long id, String name, Double balance) {
        this.id = id;
        this.name = name;

        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }



    public Double getBalance() {
        return balance;
    }
}

