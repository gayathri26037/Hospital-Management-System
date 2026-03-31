<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Patient</title>
</head>
<body>
<h2>Add Patient</h2>

<form action="save" method="post">
    Name: <input type="text" name="name"/><br>
    Age: <input type="number" name="age"/><br>
    Disease: <input type="text" name="disease"/><br>
    Doctor: <input type="text" name="doctor"/><br>
    <button type="submit">Save</button>
</form>
</body>
</html>