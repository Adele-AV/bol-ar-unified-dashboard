# Unified banking dashboard — reference application

A fictional Accounts and Balances application for studying requirements-to-code traceability and source-code impact analysis. Independent sample; not affiliated with a bank. No production or customer data. Do not publish any internal documents, real source code or credentials alongside this sample.

## Run locally

Prerequisites: Java 21, Maven 3.9+, Node 22 and npm. Install dependencies from approved registries. In terminal 1:

```sh
cd backend
mvn spring-boot:run
```

In terminal 2:

```sh
cd frontend
npm install
npm run dev
```

Open http://127.0.0.1:5173. The default target shows A01 (ZAR 12,500.00, Fresh), A03 (USD, Restricted) and omits A02. Switch to Existing journey for the separate account details. The fixed sample clock is 2026-12-01 10:02 UTC; this is not real-time data.

## API example

```sh
curl -H "X-Demo-User: DEMO-U01" http://127.0.0.1:8080/v2/clients/DEMO-C01/dashboard/accounts
```

The header is a deliberately fixed fixture identity, NOT authentication. The service binds to loopback only. No real credentials, bank connections, transactions, write-back or permission-changing endpoints are included.

## Tests

```sh
bash scripts/test-core.sh
cd backend
mvn test
```

From frontend: `npm test` and `npm run build`. The standalone Java core harness requires only JDK 21. HTTP and UI tests require dependency installation. See `docs/traceability.md` for coverage and unvalidated scenarios.

## Repository map

- `backend`: Spring Boot controllers, pure Java services and models, fixture, audit filter, tests.
- `frontend`: React/TypeScript existing and target views, API client and styling.
- `api/openapi.yaml`: v1 and v2 contracts.
- `database`: optional PostgreSQL logical schema and fixture; not wired to runtime.
- `docs`: architecture, decisions and traceability.
- `scripts`: dependency-free core test runner.

For code intelligence, start with `DashboardController`, `DashboardService`, `EntitlementService`, `BalanceService`, `Models.Row`, `DashboardAccounts` and `docs/traceability.md`. Compare with the existing `AccountsController`, `AccountsService`, `AccountsList` and `AccountDetail`.

## Limitations

No production IAM/JWT, database integration, Docker deployment, real downstream balance service, measured performance, pagination or auto-refresh. Dependencies are example version selections, not a claim of latest or security approval. Review dependencies and establish approved authentication, data access and deployment controls before extending beyond local fictional use.
