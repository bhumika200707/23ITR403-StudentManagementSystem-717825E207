<%@ page import="com.school.dao.StudentDAO" %>
<%@ page import="com.school.dao.StudentDAOImpl" %>
<%@ page import="com.school.model.Student" %>

<!DOCTYPE html>
<html>

<head>
<title>Update Student</title>
</head>

<body>

<h2>Update Student</h2>

<%

int id = Integer.parseInt(request.getParameter("id"));

StudentDAO dao = new StudentDAOImpl();

Student student = dao.getStudentById(id);

%>

<form action="updateStudent" method="post">

<input type="hidden" name="id" value="<%=student.getId()%>">

Name:
<input type="text" name="name" value="<%=student.getName()%>" required>
<br><br>

Email:
<input type="email" name="email" value="<%=student.getEmail()%>" required>
<br><br>

Course:
<input type="text" name="course" value="<%=student.getCourse()%>" required>
<br><br>

GPA:
<input type="number" step="0.01" name="gpa" value="<%=student.getGpa()%>" required>
<br><br>

Phone:
<input type="text" name="phone" value="<%=student.getPhone()%>" required>
<br><br>

Department:
<input type="text" name="department" value="<%=student.getDepartment()%>" required>
<br><br>

<input type="submit" value="Update Student">

</form>

<br>

<a href="viewStudents">Back to Students</a>

</body>

</html>