# OrangeHRM – HRMS UI Test Automation

[![Tests](https://github.com/DevajiRupali/OrangeHRM-UI-Automation/actions/workflows/tests.yml/badge.svg)](https://github.com/DevajiRupali/OrangeHRM-UI-Automation/actions/workflows/tests.yml)

UI automation for the public [OrangeHRM demo](https://opensource-demo.orangehrmlive.com) (open-source HR system)
using **Java 17 · Selenium 4 · TestNG · Maven · Page Object Model · Extent Reports · GitHub Actions**.

## Coverage (~25 test runs)

| Area | Scenarios |
|---|---|
| Authentication | valid login, invalid/blank credentials (Excel), logout + protected URL |
| Dashboard | widgets, logged-in user, all admin menu items, menu search, navigation to 8 modules (Excel) |
| PIM – Employees | add employee → profile opens, **add → search by id → delete → verify gone**, required fields, unknown-id search |
| Admin – Users | users list, search Admin user + role, unknown user |

## Design highlights

- **`OxdPage`** – one place for OrangeHRM's component library: label-based inputs (`labelInput("Employee Id")`), loaders, toasts, table rows, delete dialog. Pages stay small.
- **Independent data** – each run creates its own employee with a unique id and deletes it, so tests don't clash with other people using the shared demo.
- **LoggedInTest** base class logs in once per test; tests read like business steps.
- ThreadLocal driver, explicit waits, retry for a slow public server, screenshot on failure, groups `smoke/sanity/regression`.

## Run

```bash
mvn test -Dsuite=smoke.xml
mvn test                                  # regression
mvn test -Dsuite=smoke.xml -Dheadless=true
```
Report: `reports/OrangeHRM_Report.html`

> The demo is shared and resets regularly; an occasional failure caused by someone else's changes is possible.

## CI (GitHub Actions)

The workflow is in `ci/github-actions-tests.yml`. Before pushing, move it to `.github/workflows/tests.yml`
(GitHub only runs workflows from that folder). It runs smoke on every push/PR, regression nightly,
lets you pick a suite manually, and uploads the Extent report as a build artifact.
