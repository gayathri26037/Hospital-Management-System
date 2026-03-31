<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Patient</title>
</head>
<body>
<h2>Update Patient</h2>

<form action="/update" method="post">
    <input type="hidden" name="id" value="${patient.id}"/>

    Name: <input type="text" name="name" value="${patient.name}"/><br>
    Age: <input type="number" name="age" value="${patient.age}"/><br>
    Disease: <input type="text" name="disease" value="${patient.disease}"/><br>
    Doctor: <input type="text" name="doctor" value="${patient.doctor}"/><br>

    <button type="submit">Update</button>
</form>
</body>
</html>