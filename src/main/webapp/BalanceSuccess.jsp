<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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

    .container {
        text-align: center;
        background: rgba(255, 255, 255, 0.1);
        padding: 50px 80px;
        border-radius: 20px;
        box-shadow: 0 8px 16px rgba(0,0,0,0.3);
        width: 350px;
    }

    h4 {
        font-size: 24px;
        margin-bottom: 20px;
        text-shadow: 2px 2px 4px rgba(0,0,0,0.4);
    }

    .balance {
        font-size: 28px;
        font-weight: bold;
        color: #aaffaa;
        text-shadow: 2px 2px 6px rgba(0,0,0,0.5);
        margin-bottom: 30px;
    }

    a {
        display: inline-block;
        margin-top: 10px;
        padding: 12px 30px;
        background-color: white;
        color: #0077b6;
        text-decoration: none;
        border-radius: 30px;
        font-weight: bold;
        transition: all 0.3s ease;
        box-shadow: 0 4px 6px rgba(0,0,0,0.2);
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
<div class="container">
	<h4>Balance fetched</h4>
	<h4>
		<%
		out.println(session.getAttribute("balance"));
		%>
	</h4>
	</div>
</body>
</html>