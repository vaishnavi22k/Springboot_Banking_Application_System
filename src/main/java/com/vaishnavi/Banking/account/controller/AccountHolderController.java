package com.vaishnavi.Banking.account.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.vaishnavi.Banking.account.service.AccountHolderService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;


@Tag(name = "Account Management", description = "APIs for bank accounts")
@RestController
@RequestMapping("/api/accounts")
public class AccountHolderController {

    @Autowired
    private AccountHolderService accountHolderService;

    // create Account

    @Operation(summary = "Create a new account")
    @PostMapping
    public ResponseEntity<com.vaishnavi.Banking.dto.AccountHolderResponseDto> createAccount(
            @Valid @RequestBody com.vaishnavi.Banking.dto.AccountHolderRequestDto dto) {

        com.vaishnavi.Banking.dto.AccountHolderResponseDto response = accountHolderService.createAccount(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // getAllAccountHolder
    @Operation(summary = "Get account by ID")
    @GetMapping("/getAll")
    public JsonNode getAllAccountHolderData(){
        return accountHolderService.getAllAccountHolderData();
    }

    // getAccountHolderByAccountId
    @GetMapping("/{accountId}")
    public JsonNode getAccountHolderByAccountId(@PathVariable("accountId") Long accountId){
        return accountHolderService.getAccountHolderByAccountId(accountId);
    }

    // DeleteAccountHolder
    @DeleteMapping("/{accountId}")
    public JsonNode deleteAccountHolderByAccountId(@PathVariable("accountId") Long accountId){
        return accountHolderService.deleteAccountHolderByAccountId(accountId);
    }

    // Deposit --> money deposit in our bank account
    @GetMapping("/deposit/{accountId}")
    public JsonNode deposit(@PathVariable Long accountId, @RequestParam Double amount){
        return accountHolderService.deposit(accountId,amount);
    }

    //Withdrawal --> Money can be withdraw from bank account

    @GetMapping("/withdrawal/{accountId}")
    public JsonNode withdraw(@PathVariable Long accountId,@RequestParam Double amount){
        return accountHolderService.withdraw(accountId,amount);
    }

    // Download bank statement

    @GetMapping("statement/{accountId}")
    public JsonNode getBankStatement(@PathVariable Long accountId){
        return accountHolderService.getBankStatement(accountId);
    }

    // Download bank statement by date range --> fromDate to toDate

    @PostMapping("/statement/dateRange/{accountId}")
    public JsonNode getBankStatementByDateRange(@PathVariable Long accountId,@RequestBody JsonNode jsonNode){
        return accountHolderService.getBankStatementByDateRange(accountId,jsonNode);
    }

}
