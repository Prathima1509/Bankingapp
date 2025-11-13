<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your CIBIL Score</title>
<style>
    body {
        background: linear-gradient(to right, #0077b6, #00b4d8);
        font-family: Arial, sans-serif;
        color: white;
        margin: 0;
        padding: 0;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .form-container {
        background: rgba(255, 255, 255, 0.1);
        padding: 40px 50px;
        border-radius: 20px;
        box-shadow: 0 8px 16px rgba(0,0,0,0.3);
        text-align: center;
        width: 350px;
    }

    h2 {
        margin-bottom: 15px;
        font-size: 22px;
        text-shadow: 2px 2px 4px rgba(0,0,0,0.4);
    }

    p {
        font-size: 18px;
        margin-bottom: 20px;
    }

    b {
        color: #fff;
        font-size: 20px;
    }

    a {
        display: inline-block;
        color: #0077b6;
        background-color: white;
        padding: 10px 20px;
        border-radius: 25px;
        font-weight: bold;
        text-decoration: none;
        transition: 0.3s;
    }

    a:hover {
        background-color: #0077b6;
        color: white;
        transform: scale(1.05);
        box-shadow: 0 6px 10px rgba(0,0,0,0.3);
    }
</style>
</head>
<body>
    <div class="form-container">
        <h2>Hello <%= request.getAttribute("uname") %>!</h2>
        <p>Your random CIBIL score is: <b><%= request.getAttribute("score") %></b></p>
        <a href="Home.html">Back to Home</a>
    </div>
</body>
</html>
