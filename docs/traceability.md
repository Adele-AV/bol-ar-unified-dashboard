# Requirement-to-code traceability (fictional reference)

| Requirement | Rule | Code symbol | Story | Test |
|---|---|---|---|---|
| REQ-01 | BR-01 | DashboardService.load, EntitlementService.accountAllowed | STORY-01 | TC-01/02/06/11 |
| REQ-02 | BR-02/03 | DashboardService.project, Models.Row, DashboardAccounts | STORY-02 | TC-03/04/14 |
| REQ-03 | BR-04 | DashboardService.project, ApiErrors, DashboardAccounts | STORY-03 | TC-05/06/07 |
| REQ-04 | BR-05 | DashboardService.project, DashboardAccounts refresh | STORY-03 | TC-08/09 |
| REQ-05 | BR-01/02/06 | EntitlementService, AccountsService.detail, AuditFilter | STORY-04 | TC-02/09/10/12/13 |

Code evidence comes from the files in this repository, not a live banking application. The IDs above are local synthetic references, not external work item keys. Core checks cover 13 numbered scenarios plus one existing detail regression. TC-10 audit inspection, TC-15 administrator scenario (no role model), TC-16 accessibility and TC-17 performance require separate validation. The frontend and HTTP test suites are supplied but not verified by the offline core harness. No release acceptance is implied.
