<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Loan Application Result</title>
<style>
    body {
        background: linear-gradient(to right, #00b09b, #96c93d);
        font-family: Arial, sans-serif;
        color: white;
        height: 100vh;
        margin: 0;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .container {
        background: rgba(255, 255, 255, 0.1);
        padding: 40px 50px;
        border-radius: 20px;
        box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
        text-align: center;
        width: 380px;
    }

    h3 {
        margin-bottom: 15px;
        font-size: 22px;
        text-shadow: 2px 2px 4px rgba(0,0,0,0.4);
    }

    p {
        font-size: 18px;
        margin-bottom: 25px;
    }

    a {
        text-decoration: none;
        background-color: white;
        color: #00796b;
        padding: 10px 20px;
        border-radius: 25px;
        font-weight: bold;
        transition: 0.3s;
    }

    a:hover {
        background-color: #00796b;
        color: white;
        transform: scale(1.05);
        box-shadow: 0 6px 10px rgba(0,0,0,0.3);
    }
</style>
</head>
<body>
    <div class="container">
        <h3 style="color:<%= request.getAttribute("color") %>;">
            <%= request.getAttribute("message") %>
        </h3>
        <p><%= request.getAttribute("details") %></p>
        <a href="Home.html">Back to Home</a>
    </div>
</body>
</html>
