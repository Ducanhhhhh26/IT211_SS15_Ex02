# Ex02 - REST API SecurityFilterChain + CSRF

This project implements the SRS requirements for Spring Security on REST APIs.

## Implemented requirements

- Public endpoints:
  - `POST /api/auth/register`
  - `POST /api/auth/login`
- Protected endpoints:
  - all routes under `/api/**` except the two public auth routes
- Default form login is disabled.
- Session policy is stateless.
- CSRF is ignored for `/api/**` to fit API/mobile workflows.

## Demo credentials for protected API tests

- username: `mobile-client`
- password: `secret123`

## Quick test

Run tests:

```powershell
.\gradlew.bat test
```

Run app:

```powershell
.\gradlew.bat bootRun
```

