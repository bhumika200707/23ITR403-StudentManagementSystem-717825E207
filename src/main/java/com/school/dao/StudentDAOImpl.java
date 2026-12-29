package com.school.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.school.model.Student;
import com.school.util.DBConnection;

public class StudentDAOImpl implements StudentDAO {


    @Override
    public void addStudent(Student student) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO SYSTEM.STUDENTS(NAME,EMAIL,COURSE,GPA,PHONE,DEPARTMENT) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setFloat(4, student.getGpa());
            ps.setString(5, student.getPhone());
            ps.setString(6, student.getDepartment());

            ps.executeUpdate();

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }



    @Override
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM SYSTEM.STUDENTS";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();


            while(rs.next()) {

                Student student = new Student();

                student.setId(rs.getInt("ID"));
                student.setName(rs.getString("NAME"));
                student.setEmail(rs.getString("EMAIL"));
                student.setCourse(rs.getString("COURSE"));
                student.setGpa(rs.getFloat("GPA"));
                student.setPhone(rs.getString("PHONE"));
                student.setDepartment(rs.getString("DEPARTMENT"));

                students.add(student);
            }

            System.out.println("DAO SIZE = " + students.size());

            con.close();


        } catch(Exception e) {

            e.printStackTrace();

        }

        return students;
    }



    @Override
    public Student getStudentById(int id) {

        Student student = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM SYSTEM.STUDENTS WHERE ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();


            if(rs.next()) {

                student = new Student();

                student.setId(rs.getInt("ID"));
                student.setName(rs.getString("NAME"));
                student.setEmail(rs.getString("EMAIL"));
                student.setCourse(rs.getString("COURSE"));
                student.setGpa(rs.getFloat("GPA"));
                student.setPhone(rs.getString("PHONE"));
                student.setDepartment(rs.getString("DEPARTMENT"));
            }

            con.close();


        } catch(Exception e) {

            e.printStackTrace();

        }

        return student;
    }



    @Override
    public void updateStudent(Student student) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE SYSTEM.STUDENTS SET NAME=?, EMAIL=?, COURSE=?, GPA=?, PHONE=?, DEPARTMENT=? WHERE ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setFloat(4, student.getGpa());
            ps.setString(5, student.getPhone());
            ps.setString(6, student.getDepartment());
            ps.setInt(7, student.getId());

            ps.executeUpdate();

            con.close();


        } catch(Exception e) {

            e.printStackTrace();

        }
    }



    @Override
    public void deleteStudent(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM SYSTEM.STUDENTS WHERE ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            con.close();


        } catch(Exception e) {

            e.printStackTrace();

        }
    }



    @Override
    public List<Student> searchStudents(String keyword) {

        List<Student> students = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM SYSTEM.STUDENTS WHERE LOWER(NAME) LIKE LOWER(?) OR LOWER(EMAIL) LIKE LOWER(?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");


            ResultSet rs = ps.executeQuery();


            while(rs.next()) {

                Student student = new Student();

                student.setId(rs.getInt("ID"));
                student.setName(rs.getString("NAME"));
                student.setEmail(rs.getString("EMAIL"));
                student.setCourse(rs.getString("COURSE"));
                student.setGpa(rs.getFloat("GPA"));
                student.setPhone(rs.getString("PHONE"));
                student.setDepartment(rs.getString("DEPARTMENT"));

                students.add(student);
            }

            con.close();


        } catch(Exception e) { 

            e.printStackTrace();

        }

        return students;
    }

}