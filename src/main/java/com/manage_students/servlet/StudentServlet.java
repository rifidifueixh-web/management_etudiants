package com.manage_students.servlet;

import com.manage_students.dao.StudentDao;
import com.manage_students.dao.StudentDaoImpl;
import com.manage_students.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private StudentDao dao;

    @Override
    public void init() {
        dao = new StudentDaoImpl();
    }

    // ── GET ──────────────────────────────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {

                case "new":
                    // Show empty form
                    req.getRequestDispatcher("WEB-INF/views/student-form.jsp")
                       .forward(req, resp);
                    break;

                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    Student student = dao.getStudentById(id);
                    req.setAttribute("student", student);
                    req.getRequestDispatcher("WEB-INF/views/student-form.jsp")
                       .forward(req, resp);
                    break;

                case "delete":
                    int delId = Integer.parseInt(req.getParameter("id"));
                    dao.deleteStudent(delId);
                    resp.sendRedirect(req.getContextPath() + "/students");
                    break;

                default:
                    // List all
                    List<Student> students = dao.getAllStudents();
                    req.setAttribute("students", students);
                    req.getRequestDispatcher("WEB-INF/views/student-list.jsp")
                       .forward(req, resp);
            }

        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    // ── POST ─────────────────────────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        String firstName = req.getParameter("firstName");
        String lastName  = req.getParameter("lastName");
        String email     = req.getParameter("email");
        int    age       = Integer.parseInt(req.getParameter("age"));

        try {
            if ("insert".equals(action)) {
                dao.addStudent(new Student(firstName, lastName, email, age));

            } else if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.updateStudent(new Student(id, firstName, lastName, email, age));
            }

            resp.sendRedirect(req.getContextPath() + "/students");

        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}