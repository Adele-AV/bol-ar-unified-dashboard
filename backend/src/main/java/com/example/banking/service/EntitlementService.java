package com.example.banking.service;
import com.example.banking.model.Models.Grant;
/** BR-01, BR-02, DEC-02: independent client, account and balance gates. */
public class EntitlementService {
    private final DemoStore store;
    public EntitlementService(DemoStore store){this.store=store;}
    public void requireClient(String user,String client){
        if(user==null) throw new ApiFailure(401,"UNAUTHENTICATED");
        if(!store.clientAllowed(user,client)) throw new ApiFailure(403,"ACCESS_DENIED");
    }
    public boolean accountAllowed(String u,String c,String a){return store.has(u,c,a,Grant.VIEW_ACCOUNT);}
    public boolean balanceAllowed(String u,String c,String a){return accountAllowed(u,c,a)&&store.has(u,c,a,Grant.VIEW_BALANCE);}
}
