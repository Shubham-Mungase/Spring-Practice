<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Styled Form</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        text-align: center;
        margin: 50px;
    }
    .container {
        background: white;
        padding: 20px;
        width: 300px;
        margin: auto;
        box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
        border-radius: 10px;
    }
    h3 {
        color: #333;
    }
    p {
        color: #666;
    }
    input {
        width: 100%;
        padding: 8px;
        margin: 10px 0;
        border: 1px solid #ccc;
        border-radius: 5px;
    }
    button {
        background-color: #007bff;
        color: white;
        padding: 10px;
        border: none;
        width: 100%;
        border-radius: 5px;
        cursor: pointer;
    }
    button:hover {
        background-color: #0056b3;
    }
</style>
</head>
<body>
    <div class="container">
        <h3>${header1}</h3>
        <p>${Desc}</p>
        <form action="processform3" method="post">
            <label>Email:</label>
            <input type="email" name="email" required>
            <label>User Name:</label>
            <input type="text" name="userName" required>
            <label>Password:</label>
            <input type="password" name="password" required>
            <button type="submit">Submit</button>
        </form>
    </div>
</body>
</html>
