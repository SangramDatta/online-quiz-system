// Spring Boot REST API Client (matches OnlinequizApplication on http://localhost:8080)
const API_BASE = "http://localhost:8080/api";

const QuizAPI = {
  // POST /api/students/register -> returns saved Student
  async registerStudent({ name, email, password }) {
    const res = await fetch(`${API_BASE}/students/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ name, email, password })
    });
    if (!res.ok) {
      let msg = "Registration failed.";
      try {
        const errObj = await res.json();
        if (errObj && errObj.message) msg = errObj.message;
      } catch (_) {
        const text = await res.text();
        if (text) msg = text;
      }
      throw new Error(msg);
    }
    return res.json();
  },

  // POST /api/students/login -> returns Student or null (Optional.empty())
  async loginStudent({ email, password }) {
    const res = await fetch(`${API_BASE}/students/login`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password })
    });
    if (!res.ok) throw new Error("Server error during login.");
    const text = await res.text();
    if (!text || text === "null") return null;
    return JSON.parse(text);
  },

  // GET /api/questions -> returns all Question rows from MySQL `questions` table
  async getQuestions() {
    const res = await fetch(`${API_BASE}/questions`);
    if (!res.ok) throw new Error("Failed to fetch questions from database.");
    return res.json();
  },

  // POST /api/results -> saves Result row in MySQL `results` table
  async saveResult({ studentId, totalQuestions, correctAnswers, score }) {
    const res = await fetch(`${API_BASE}/results`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        student: { studentId },
        totalQuestions,
        correctAnswers,
        score
      })
    });
    if (!res.ok) throw new Error("Failed to save result to database.");
    return res.json();
  },

  // GET /api/results/student/{studentId} -> returns List<Result>
  async getStudentResults(studentId) {
    const res = await fetch(`${API_BASE}/results/student/${studentId}`);
    if (!res.ok) throw new Error("Failed to load student results.");
    return res.json();
  }
};

function getLoggedInStudent() {
  try {
    return JSON.parse(localStorage.getItem("quiz_student"));
  } catch (_) {
    return null;
  }
}

function setLoggedInStudent(student) {
  localStorage.setItem("quiz_student", JSON.stringify(student));
}

function logoutStudent() {
  localStorage.removeItem("quiz_student");
  window.location.href = "index.html";
}

function escapeHtml(str) {
  return String(str ?? "")
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}
