package com.bapos.account.controller;

import com.bapos.account.dto.CustomerAccountInquiryResponse;
import com.bapos.account.dto.CustomerAccountRequest;
import com.bapos.account.dto.CustomerAccountResponse;
import com.bapos.account.domain.CustomerAccount;
import com.bapos.account.service.CustomerAccountService;
import java.util.stream.Collectors;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerAccountInquiryResponse> getCustomerAccount(@PathVariable Long customerNumber) {
        return service.findByCustomerNumber(customerNumber)
                .map(this::toInquiryResponse)
                .map(response -> ResponseEntity.status(HttpStatus.FOUND).body(response))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new CustomerAccountInquiryResponse(null, null, null, null, null, null, null, HttpStatus.NOT_FOUND.value(), "Customer not found")));
    }

    private CustomerAccountInquiryResponse toInquiryResponse(CustomerAccount account) {
        CustomerAccountInquiryResponse response = new CustomerAccountInquiryResponse();
        response.setCustomerNumber(account.getCustomerNumber());
        response.setCustomerName(account.getCustomerName());
        response.setCustomerMobile(account.getCustomerMobile());
        response.setCustomerEmail(account.getCustomerEmail());
        response.setAddress1(account.getAddress1());
        response.setAddress2(account.getAddress2());
        response.setSavings(account.getBankAccounts().stream()
                .map(bankAccount -> new CustomerAccountInquiryResponse.AccountSummary(
                        bankAccount.getAccountNumber(),
                        bankAccount.getAccountType().getDescription(),
                        bankAccount.getAvailableBalance()
                ))
                .collect(Collectors.toList()));
        response.setTransactionStatusCode(HttpStatus.FOUND.value());
        response.setTransactionStatusDescription("Customer Account found");
        return response;
    }
}
