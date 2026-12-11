# Architecture and code discovery

Independent synthetic reference application. No real institution, internal documents, credentials or proprietary code are included.

## Current and target flows

- Existing: `AccountsList.tsx` -> `AccountsController.list` -> `AccountsService.list` -> `EntitlementService.accountAllowed`. `AccountDetail.tsx` -> `AccountsController.detail` -> `AccountsService.detail` -> `EntitlementService.balanceAllowed` -> `BalanceService.find`.
- Target: `DashboardAccounts.tsx` -> `DashboardController.list` -> `DashboardService.load` -> `EntitlementService.requireClient` -> filtered catalogue -> `project` -> `BalanceService.find` only for entitled rows -> `Models.Row` projection.
- Both controllers are covered by `AuditFilter`; safe error envelopes come from `ApiErrors`.

## Decisions and boundaries

- DEC-01: no cross-currency total; money is BigDecimal in Java and decimal string over HTTP.
- DEC-02: account and balance grants are distinct; no role override. No public entitlement mutation API.
- DEC-03: stale when age exceeds 300 seconds. Manual refresh only. Fixed reference clock for reproducibility. A future timestamp is mapped to UNAVAILABLE as a reference implementation choice, not an approved rule.
- OD-01 pagination, OD-02 automatic refresh and OD-03 expansion remain open. Production concurrency, timeout, identity propagation, caching, revocation consistency, data retention and deployment are not established by this reference.

## Implementation status

Spring Boot HTTP adapters and React UI are provided. Fixture store is intentionally in-memory; PostgreSQL schema is illustrative and not wired. X-Demo-User is a fixed local fixture header, not JWT or secure authentication. Do not expose the service to the internet or connect real systems. Replace with approved identity and persistence before any non-fictional use.
