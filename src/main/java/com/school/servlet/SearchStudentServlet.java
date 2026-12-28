package com.school.servlet;

import java.io.IOException;
import java.util.List;

import com.school.dao.StudentDAO;
import com.school.dao.StudentDAOImpl;
import com.school.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchStudent")
public class SearchStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        StudentDAO dao = new StudentDAOImpl();

        List<Student> students = dao.searchStudents(keyword);

        request.setAttribute("students", students);

        request.getRequestDispatcher("view_students.jsp").forward(request, response);
    }
}