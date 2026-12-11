package com.example.banking.service;
import com.example.banking.model.Models.*;
import java.time.*;
import java.util.*;
/** API-02, REQ-01..05, BR-01..06. No raw identifiers or ledger balances in target DTO. */
public class DashboardService {
    private final DemoStore store; private final EntitlementService grants; private final BalanceService balances; private final Clock clock;
    public DashboardService(DemoStore s,EntitlementService g,BalanceService b,Clock clock){store=s;grants=g;balances=b;this.clock=clock;}
    public Dashboard load(String user,String client,String correlationId){
        grants.requireClient(user,client);
        List<Row> rows=new ArrayList<>();
        // Sequential fixture reads; production fan-out requires capacity validation.
        for(Account a:store.accounts()){
            if(!grants.accountAllowed(user,client,a.accountId())) continue;
            Row row=project(user,client,a);
            if(grants.accountAllowed(user,client,a.accountId())){
                if(!grants.balanceAllowed(user,client,a.accountId())) row=state(a,Status.RESTRICTED);
                rows.add(row);
            }
        }
        grants.requireClient(user,client);
        return new Dashboard(List.copyOf(rows),correlationId);
    }
    private Row project(String u,String c,Account a){
        if(!grants.balanceAllowed(u,c,a.accountId())) return state(a,Status.RESTRICTED);
        Optional<Balance> value=balances.find(a.accountId());
        if(value.isEmpty()) return state(a,Status.UNAVAILABLE);
        Balance b=value.get();
        if(b.available()==null || b.asOf()==null || b.asOf().isAfter(clock.instant())) return state(a,Status.UNAVAILABLE);
        Status status=Duration.between(b.asOf(),clock.instant()).compareTo(Duration.ofSeconds(300))>0?Status.STALE:Status.FRESH;
        return new Row(a.maskedId(),a.type(),a.currency(),b.available().toPlainString(),b.asOf().toString(),status);
    }
    private Row state(Account a,Status s){return new Row(a.maskedId(),a.type(),a.currency(),null,null,s);}
}
