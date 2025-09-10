# Embed (Backend Only)

Spring Boot backend for embedding Power BI reports.

## Run (Eclipse or CLI)

- Update `src/main/resources/application.properties` with your Azure AD and Power BI details.
- In Eclipse: Run as **Spring Boot App**.
- CLI: `mvn spring-boot:run`

### API
`GET /api/embed/token?workspaceId={workspaceId}&reportId={reportId}`
Returns JSON with `token` and `expiry`.
