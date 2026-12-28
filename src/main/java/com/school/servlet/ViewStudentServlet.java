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

@WebServlet("/viewStudents")
public class ViewStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        StudentDAO dao = new StudentDAOImpl();

        List<Student> students = dao.getAllStudents();


        System.out.println("Number of students: " + students.size());


        request.setAttribute("students", students);


        request.getRequestDispatcher("view_students.jsp")
               .forward(request, response);

    }
}