package com.bapos.account.controller;

import com.bapos.account.dto.CustomerAccountRequest;
import com.bapos.account.dto.CustomerAccountResponse;
import com.bapos.account.domain.CustomerAccount;
import com.bapos.account.service.CustomerAccountService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/account")
public class CustomerAccountController {

    private final CustomerAccountService service;

    public CustomerAccountController(CustomerAccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerAccountResponse> createAccount(@Valid @RequestBody CustomerAccountRequest request) {
        CustomerAccount account = service.createCustomerAccount(request);
        CustomerAccountResponse response = new CustomerAccountResponse(
                account.getCustomerNumber(),
                HttpStatus.CREATED.value(),
                "Customer account created"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
