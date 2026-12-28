<%@ page import="java.util.List" %>
<%@ page import="com.school.model.Student" %>

<!DOCTYPE html>
<html>

<head>

<title>View Students</title>

<style>

body{
    font-family: Arial;
    background:#f2f2f2;
}

.container{
    width:90%;
    margin:30px auto;
    background:white;
    padding:20px;
}

table{
    width:100%;
    border-collapse:collapse;
}

th, td{
    border:1px solid black;
    padding:10px;
    text-align:center;
}

th{
    background:#007bff;
    color:white;
}

a{
    text-decoration:none;
    padding:5px 10px;
    background:green;
    color:white;
    border-radius:5px;
}

.delete{
    background:red;
}

</style>

</head>

<body>

<div class="container">

<h2>Student Details</h2>

<form action="searchStudent" method="get">

<input type="text" name="keyword" placeholder="Search Student">

<input type="submit" value="Search">

</form>

<br>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Course</th>
<th>GPA</th>
<th>Phone</th>
<th>Department</th>
<th>Action</th>
</tr>


<%

List<Student> students = 
(List<Student>) request.getAttribute("students");

out.println("Students received: " + (students == null ? "NULL" : students.size()));

if(students != null)
{
    for(Student s : students)
    {

%>

<tr>

<td><%=s.getId()%></td>

<td><%=s.getName()%></td>

<td><%=s.getEmail()%></td>

<td><%=s.getCourse()%></td>

<td><%=s.getGpa()%></td>

<td><%=s.getPhone()%></td>

<td><%=s.getDepartment()%></td>

<td>

<a href="update_student.jsp?id=<%=s.getId()%>">
Edit
</a>

<a class="delete" href="deleteStudent?id=<%=s.getId()%>">
Delete
</a>

</td>

</tr>

<%

    }
}

%>


</table>

<br>

<a href="index.jsp">Home</a>

</div>

</body>

</html>