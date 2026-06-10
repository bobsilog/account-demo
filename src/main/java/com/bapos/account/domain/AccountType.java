package com.bapos.account.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AccountType {
    S("Savings"),
    C("Checking");

    private final String description;

    AccountType(String description) {
        this.description = description;
    }

    @JsonValue
    public String getCode() {
        return name();
    }

    public String getDescription() {
        return description;
    }

    @JsonCreator
    public static AccountType fromValue(String value) {
        if (value == null) {
            return null;
        }
        return AccountType.valueOf(value.trim().toUpperCase());
    }
}
