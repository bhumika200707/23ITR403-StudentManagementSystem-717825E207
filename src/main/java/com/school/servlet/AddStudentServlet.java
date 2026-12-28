package com.school.servlet;

import java.io.IOException;

import com.school.dao.StudentDAO;
import com.school.dao.StudentDAOImpl;
import com.school.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Student student = new Student();

        student.setName(request.getParameter("name"));
        student.setEmail(request.getParameter("email"));
        student.setCourse(request.getParameter("course"));
        student.setGpa(Float.parseFloat(request.getParameter("gpa")));
        student.setPhone(request.getParameter("phone"));
        student.setDepartment(request.getParameter("department"));

        StudentDAO dao = new StudentDAOImpl();

        dao.addStudent(student);

        response.sendRedirect("viewStudents");
    }
}