package com.example.banking.service;
import com.example.banking.model.Models.Balance;
import java.util.Optional;
/** Fixture-backed balance provider. Must be invoked only after entitlement checks. */
public class BalanceService {
    private final DemoStore store;
    public BalanceService(DemoStore store){this.store=store;}
    public Optional<Balance> find(String account){return store.balance(account);}
}
