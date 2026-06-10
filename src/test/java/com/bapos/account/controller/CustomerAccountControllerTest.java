package com.bapos.account.controller;

import com.bapos.account.domain.AccountType;
import com.bapos.account.domain.CustomerAccount;
import com.bapos.account.service.CustomerAccountService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerAccountController.class)
class CustomerAccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerAccountService customerAccountService;

    @Test
    @DisplayName("POST /api/v1/account returns 201 when request is valid")
    void createAccountReturns201() throws Exception {
        CustomerAccount savedAccount = new CustomerAccount();
        savedAccount.setCustomerNumber(12345678L);
        savedAccount.setCustomerName("Test");
        savedAccount.setCustomerMobile("09081234567");
        savedAccount.setCustomerEmail("test12345@gmail.com");
        savedAccount.setAddress1("test");
        savedAccount.setAddress2("test");
        savedAccount.setAccountType(AccountType.S);

        when(customerAccountService.createCustomerAccount(any())).thenReturn(savedAccount);

        String requestJson = "{\n" +
                "  \"customerName\": \"Test\",\n" +
                "  \"customerMobile\": \"09081234567\",\n" +
                "  \"customerEmail\": \"test12345@gmail.com\",\n" +
                "  \"address1\": \"test\",\n" +
                "  \"address2\": \"test\",\n" +
                "  \"accountType\": \"S\"\n" +
                "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerNumber").value(12345678))
                .andExpect(jsonPath("$.transactionStatusCode").value(201))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer account created"));
    }

    @Test
    @DisplayName("POST /api/v1/account returns 400 when email is missing")
    void createAccountReturns400WhenEmailMissing() throws Exception {
        String requestJson = "{\n" +
                "  \"customerName\": \"Test\",\n" +
                "  \"customerMobile\": \"09081234567\",\n" +
                "  \"address1\": \"test\",\n" +
                "  \"address2\": \"test\",\n" +
                "  \"accountType\": \"S\"\n" +
                "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription").exists());
    }

    @Test
    @DisplayName("GET /api/v1/account/{customerNumber} returns 302 when customer exists")
    void getAccountReturns302WhenFound() throws Exception {
        CustomerAccount existingAccount = new CustomerAccount();
        existingAccount.setCustomerNumber(12345678L);
        existingAccount.setCustomerName("Test");
        existingAccount.setCustomerMobile("09081234567");
        existingAccount.setCustomerEmail("test12345@gmail.com");
        existingAccount.setAddress1("test");
        existingAccount.setAddress2("test");
        existingAccount.setAccountType(AccountType.S);

        when(customerAccountService.findByCustomerNumber(12345678L)).thenReturn(java.util.Optional.of(existingAccount));

        mockMvc.perform(get("/api/v1/account/12345678"))
                .andExpect(status().isFound())
                .andExpect(jsonPath("$.customerNumber").value(12345678))
                .andExpect(jsonPath("$.transactionStatusCode").value(302))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer Account found"));
    }

    @Test
    @DisplayName("GET /api/v1/account/{customerNumber} returns 404 when customer missing")
    void getAccountReturns404WhenMissing() throws Exception {
        when(customerAccountService.findByCustomerNumber(99999999L)).thenReturn(java.util.Optional.empty());

        mockMvc.perform(get("/api/v1/account/99999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.transactionStatusCode").value(404))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer not found"))
                .andExpect(jsonPath("$.customerNumber").doesNotExist())
                .andExpect(jsonPath("$.customerName").doesNotExist())
                .andExpect(jsonPath("$.savings").doesNotExist());
    }
}
