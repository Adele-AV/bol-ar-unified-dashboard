package com.example.banking.service;
import com.example.banking.model.Models.*;
import java.time.*;
import java.util.*;
public class CoreChecks {
    static final String U=DemoStore.USER,C=DemoStore.CLIENT,A="DEMO-A01",B="DEMO-A02",D="DEMO-A03";
    static int passed=0;
    record Fixture(DemoStore store,DashboardService dashboard,AccountsService accounts){}
    static Fixture fixture(String time){DemoStore s=new DemoStore();var g=new EntitlementService(s);var b=new BalanceService(s);var c=Clock.fixed(Instant.parse(time),ZoneOffset.UTC);return new Fixture(s,new DashboardService(s,g,b,c),new AccountsService(s,g,b,c));}
    static Fixture fixture(){return fixture("2026-12-01T10:02:00Z");}
    static List<Row> rows(Fixture f){return f.dashboard.load(U,C,"TEST").accounts();}
    static void check(boolean b){if(!b)throw new AssertionError();}
    static void fail(int status,Runnable r){try{r.run();throw new AssertionError("expected failure");}catch(ApiFailure e){check(e.status==status);}}
    static void test(String id,Runnable r){r.run();passed++;System.out.println("PASS "+id);}
    public static void main(String[] args){
        test("TC-01 authorised projection",()->{var f=fixture();check(rows(f).stream().map(Row::maskedId).toList().equals(List.of("****A01","****A03")));});
        test("TC-02 direct access denied",()->{var f=fixture();fail(403,()->f.accounts.detail(U,C,B));});
        test("TC-03 balance visibility",()->{var r=rows(fixture());check(r.get(0).availableBalance().equals("12500.00")&&r.get(0).status()==Status.FRESH&&r.get(1).availableBalance()==null&&r.get(1).asOfUtc()==null&&r.get(1).status()==Status.RESTRICTED);});
        test("TC-04 currency separation",()->{var f=fixture();f.store.setGrants(D,Set.of(Grant.VIEW_ACCOUNT,Grant.VIEW_BALANCE));check(rows(f).get(1).availableBalance().equals("300.00")&&rows(f).get(1).currency().equals("USD"));});
        test("TC-05 partial failure",()->{var f=fixture();f.store.failBalance(A);check(rows(f).get(0).status()==Status.UNAVAILABLE&&rows(f).get(1).status()==Status.RESTRICTED);});
        test("TC-06 empty",()->{var f=fixture();f.store.setGrants(A,Set.of());f.store.setGrants(D,Set.of());check(rows(f).isEmpty());});
        test("TC-07 catalogue failure",()->{var f=fixture();f.store.failCatalogue();fail(503,()->rows(f));});
        test("TC-08 300/301 seconds",()->{check(rows(fixture("2026-12-01T10:05:00Z")).get(0).status()==Status.FRESH);check(rows(fixture("2026-12-01T10:05:01Z")).get(0).status()==Status.STALE);});
        test("TC-09 revoke",()->{var f=fixture();f.store.setGrants(A,Set.of(Grant.VIEW_ACCOUNT));check(rows(f).get(0).status()==Status.RESTRICTED&&rows(f).get(0).asOfUtc()==null);fail(403,()->f.accounts.detail(U,C,A));});
        test("TC-11 balance-only denied",()->{var f=fixture();f.store.setGrants(A,Set.of(Grant.VIEW_BALANCE));check(rows(f).size()==1);});
        test("TC-12 no identity",()->{var f=fixture();fail(401,()->f.dashboard.load(null,C,"TEST"));});
        test("TC-13 no relationship",()->{var f=fixture();f.store.revokeClient();fail(403,()->rows(f));});
        test("TC-14 valid zero",()->{var f=fixture();f.store.setBalance(A,"0.00","0.00");check(rows(f).get(0).availableBalance().equals("0.00"));});
        test("ASIS-02 detail preserves ledger",()->{var f=fixture();check(f.accounts.detail(U,C,A).ledgerBalance().equals("13000.00"));fail(403,()->f.accounts.detail(U,C,D));});
        System.out.println(passed+" core checks passed; HTTP, browser and performance not tested by this harness.");
    }
}
