<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Transaction Result | Banking Application</title>
<style>
  body {
    font-family: 'Poppins', sans-serif;
    background: linear-gradient(135deg, #00b4d8, #0077b6, #023e8a);
    color: #fff;
    height: 100vh;
    margin: 0;
    display: flex;
    justify-content: center;
    align-items: center;
  }

  .result-container {
    background: rgba(255, 255, 255, 0.1);
    padding: 40px 60px;
    border-radius: 20px;
    box-shadow: 0 8px 25px rgba(0, 0, 0, 0.3);
    backdrop-filter: blur(10px);
    text-align: center;
    width: 480px;
  }

  h2 {
    font-size: 30px;
    margin-bottom: 25px;
    text-shadow: 0 0 10px rgba(0,0,0,0.3);
  }

  .message {
    background: rgba(255, 255, 255, 0.15);
    border-radius: 12px;
    padding: 20px;
    margin-bottom: 30px;
    font-size: 18px;
    line-height: 1.5;
    color: #e0f7fa;
  }

  a {
    display: inline-block;
    padding: 12px 30px;
    background: #00ffcc;
    color: #003333;
    font-weight: 600;
    text-decoration: none;
    border-radius: 30px;
    transition: all 0.3s ease;
  }

  a:hover {
    background: #00cc99;
    color: white;
    transform: translateY(-3px);
    box-shadow: 0 0 20px #00ffcc;
  }

  .links {
    margin-top: 15px;
  }

</style>
</head>
<body>
  <div class="result-container">
    <h2>Transaction Status</h2>
    <div class="message">
      <%
        Object msg = request.getAttribute("message");
        if (msg != null) {
          out.println(msg.toString());
        } else {
          out.println("No transaction details available.");
        }
      %>
    </div>
    <div class="links">
      <a href="Transaction.html">Back to Transfer Page</a>
      <br><br>
      <a href="Home.html">Back to Home</a>
    </div>
  </div>
</body>
</html>