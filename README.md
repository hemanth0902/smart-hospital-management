# Smart Hospital Management System

Full-stack demo application with React, Spring Boot, MySQL, Docker Compose, GitHub Actions and Jenkins.

## Run with Docker (recommended)
1. Install and start Docker Desktop.
2. Extract this folder and open a terminal inside it.
3. Run:

```powershell
docker compose up --build
```

4. Open http://localhost:3000

The UI supports:
- Dashboard summary
- Add, view, search and delete patients
- Book appointments
- View appointment list

Backend endpoints:
- `GET /api/health`
- `GET /api/patients`
- `POST /api/patients`
- `DELETE /api/patients/{id}`
- `GET /api/appointments`
- `POST /api/appointments`

Stop with `docker compose down`. To delete database data too, use `docker compose down -v`.

## CI/CD notes
GitHub Actions workflow runs Maven tests and the frontend production build on pushes and pull requests to `main` or `master`.
The Jenkinsfile performs checkout, backend test/build, frontend build and Docker image build.
For cloud deployment, configure Docker Hub credentials and AWS access as protected CI secrets; do not commit credentials.
