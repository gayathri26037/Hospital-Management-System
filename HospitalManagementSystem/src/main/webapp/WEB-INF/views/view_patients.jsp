<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Patients</title>
</head>
<body>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Patient List</h2>

<table border="1">
<tr>
    <th>ID</th><th>Name</th><th>Age</th>
    <th>Disease</th><th>Doctor</th><th>Actions</th>
</tr>

<c:forEach var="p" items="${patients}">
<tr>
    <td>${p.id}</td>
    <td>${p.name}</td>
    <td>${p.age}</td>
    <td>${p.disease}</td>
    <td>${p.doctor}</td>
    <td>
        <a href="edit/${p.id}">Edit</a>
        <a href="delete/${p.id}">Delete</a>
    </td>
</tr>
</c:forEach>

</table>
</body>
</html>