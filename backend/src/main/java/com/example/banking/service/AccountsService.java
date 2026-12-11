package com.example.banking.service;
import com.example.banking.model.Models.*;
import java.util.List;
import java.time.Clock;
/** ASIS-01/02 and API-01: existing list and separate detail flow. */
public class AccountsService {
    private final DemoStore store; private final EntitlementService grants; private final BalanceService balances;
    public AccountsService(DemoStore s,EntitlementService g,BalanceService b,Clock unused){store=s;grants=g;balances=b;}
    public List<Account> list(String user,String client){grants.requireClient(user,client);return store.accounts().stream().filter(a->grants.accountAllowed(user,client,a.accountId())).toList();}
    public Detail detail(String user,String client,String id){
        grants.requireClient(user,client);
        if(!grants.balanceAllowed(user,client,id)) throw new ApiFailure(403,"ACCESS_DENIED");
        Account account=store.accounts().stream().filter(a->a.accountId().equals(id)).findFirst().orElseThrow(()->new ApiFailure(403,"ACCESS_DENIED"));
        Balance balance=balances.find(id).orElseThrow(()->new ApiFailure(503,"BALANCE_UNAVAILABLE"));
        if(!grants.balanceAllowed(user,client,id)) throw new ApiFailure(403,"ACCESS_DENIED");
        return new Detail(balance.available().toPlainString(),balance.ledger().toPlainString(),account.currency(),balance.asOf().toString());
    }
}
