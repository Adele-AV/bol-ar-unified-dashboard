package com.example.banking.service;
import com.example.banking.model.Models.*;
import java.time.Instant;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
/** Fictional fixture only. No production data or remote connections. */
public class DemoStore {
    public static final String USER="DEMO-U01", CLIENT="DEMO-C01";
    private final List<Account> catalogue=List.of(new Account("DEMO-A01","****A01","CURRENT","ZAR"),new Account("DEMO-A02","****A02","SAVINGS","ZAR"),new Account("DEMO-A03","****A03","CURRENT","USD"));
    private final Map<String,Balance> balances=new ConcurrentHashMap<>();
    private final Map<String,Set<Grant>> grants=new ConcurrentHashMap<>();
    private final Set<String> failed=ConcurrentHashMap.newKeySet();
    private volatile boolean relationship=true, catalogueFailure=false;
    public DemoStore(){
        setBalance("DEMO-A01","12500.00","13000.00"); setBalance("DEMO-A02","8000.00","8000.00"); setBalance("DEMO-A03","300.00","350.00");
        setGrants("DEMO-A01",Set.of(Grant.VIEW_ACCOUNT,Grant.VIEW_BALANCE)); setGrants("DEMO-A03",Set.of(Grant.VIEW_ACCOUNT));
    }
    public boolean clientAllowed(String user,String client){return relationship && USER.equals(user)&&CLIENT.equals(client);}
    public boolean has(String user,String client,String account,Grant grant){return clientAllowed(user,client)&&grants.getOrDefault(account,Set.of()).contains(grant);}
    public List<Account> accounts(){if(catalogueFailure) throw new ApiFailure(503,"SERVICE_UNAVAILABLE"); return catalogue;}
    public Optional<Balance> balance(String account){return failed.contains(account)?Optional.empty():Optional.ofNullable(balances.get(account));}
    // Package-private test controls; intentionally not exposed as HTTP operations.
    void setGrants(String id,Set<Grant> value){grants.put(id,Set.copyOf(value));}
    void setBalance(String id,String available,String ledger){balances.put(id,new Balance(new BigDecimal(available),new BigDecimal(ledger),Instant.parse("2026-12-01T10:00:00Z")));}
    void failBalance(String id){failed.add(id);}
    void failCatalogue(){catalogueFailure=true;}
    void revokeClient(){relationship=false;}
}
