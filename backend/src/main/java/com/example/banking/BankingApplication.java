package com.example.banking;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.banking.service.*;
import java.time.*;
@SpringBootApplication
public class BankingApplication {
    public static void main(String[] args) { SpringApplication.run(BankingApplication.class,args); }
    @Bean DemoStore demoStore(){ return new DemoStore(); }
    @Bean EntitlementService entitlements(DemoStore store){ return new EntitlementService(store); }
    @Bean BalanceService balances(DemoStore store){ return new BalanceService(store); }
    @Bean AccountsService accounts(DemoStore store, EntitlementService grants, BalanceService balances){ return new AccountsService(store,grants,balances,Clock.fixed(Instant.parse("2026-12-01T10:02:00Z"),ZoneOffset.UTC)); }
    @Bean DashboardService dashboard(DemoStore store, EntitlementService grants, BalanceService balances){ return new DashboardService(store,grants,balances,Clock.fixed(Instant.parse("2026-12-01T10:02:00Z"),ZoneOffset.UTC)); }
}
