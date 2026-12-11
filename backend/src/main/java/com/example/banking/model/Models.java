package com.example.banking.model;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
public final class Models {
    private Models(){}
    public enum Grant { VIEW_ACCOUNT, VIEW_BALANCE }
    public enum Status { FRESH, STALE, RESTRICTED, UNAVAILABLE }
    public record Account(String accountId,String maskedId,String type,String currency){}
    public record Balance(BigDecimal available, BigDecimal ledger, Instant asOf){}
    public record Detail(String availableBalance,String ledgerBalance,String currency,String asOfUtc){}
    public record Row(String maskedId,String type,String currency,String availableBalance,String asOfUtc,Status status){}
    public record Dashboard(List<Row> accounts,String correlationId){}
    public record ErrorBody(String code,String correlationId){}
}
