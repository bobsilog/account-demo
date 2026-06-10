package com.bapos.account.service;

import com.bapos.account.domain.CustomerAccount;
import com.bapos.account.dto.CustomerAccountRequest;
import com.bapos.account.repository.CustomerAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CustomerAccountService {

    private final CustomerAccountRepository repository;
    private final AtomicLong customerNumberSequence = new AtomicLong(10000000L);

    public CustomerAccountService(CustomerAccountRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CustomerAccount createCustomerAccount(CustomerAccountRequest request) {
        CustomerAccount account = new CustomerAccount();
        account.setCustomerName(request.getCustomerName());
        account.setCustomerMobile(request.getCustomerMobile());
        account.setCustomerEmail(request.getCustomerEmail());
        account.setAddress1(request.getAddress1());
        account.setAddress2(request.getAddress2());
        account.setAccountType(request.getAccountType());
        account.setCreatedAt(LocalDateTime.now());
        account.setCustomerNumber(customerNumberSequence.incrementAndGet());
        return repository.save(account);
    }
}
