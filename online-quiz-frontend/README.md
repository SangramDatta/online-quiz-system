# QuizPulse — Frontend for Java Spring Boot Online Quiz System

All quiz questions are fetched dynamically from your MySQL database via `GET http://localhost:8080/api/questions` (zero hardcoded questions, no OTP).

## Pages
1. `index.html` — Landing page with top navigation bar (brand, Login, Register)
2. `login.html` — Email & password login (`POST /api/students/login`)
3. `register.html` — Registration with Student Name, Email, and Password (`POST /api/students/register`)
4. `dashboard.html` — Main page showing database exam status and student past results (`GET /api/questions`, `GET /api/results/student/{studentId}`)
5. `quiz.html` — Timed exam page with Question text, Options A–D, Question Number grid, Previous, Next, and Submit (`POST /api/results`)
6. `result.html` — Result page with Student Name, Total Questions, Correct Answer, Wrong Answer, Score, Answer Breakdown, Try Again, and Back to Main Page

## How to Run
1. Start `OnlinequizApplication` in IntelliJ (port `8080`) with your MySQL `online_quiz` database running.
2. Copy all files from this folder into `src/main/resources/static/` and open `http://localhost:8080/index.html`, **or** open `index.html` directly with VS Code Live Server (your controllers already have `@CrossOrigin(origins = "*")`).
