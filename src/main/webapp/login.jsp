<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login | Smart Event</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


<style>
    body {
        height: 100vh;
        background: linear-gradient(135deg, #4A00E0, #8E2DE2);
        display: flex;
        justify-content: center;
        align-items: center;
        font-family: 'Segoe UI', sans-serif;
    }

    .box {
        width: 350px;
        padding: 30px;
        background: white;
        border-radius: 15px;
        box-shadow: 0 10px 25px rgba(0,0,0,0.2);
    }

    h2 {
        text-align: center;
        margin-bottom: 20px;
    }

    input {
        width: 100%;
        padding: 12px;
        margin-bottom: 15px;
        border-radius: 8px;
        border: 1px solid #ccc;
    }

    button {
        width: 100%;
        padding: 12px;
        background: #8E2DE2;
        color: white;
        border: none;
        border-radius: 8px;
        cursor: pointer;
    }

    button:hover {
        background: #4A00E0;
    }

    .error {
        color: red;
        text-align: center;
        margin-bottom: 10px;
    }
</style>


</head>
<body>

<div class="box">
    <h2>Login</h2>


<!-- Error Message -->
<%
    String error = request.getParameter("error");
    if (error != null) {
%>
    <div class="error">Invalid Email or Password</div>
<%
    }
%>

<form action="LoginServlet" method="post">
    <input type="email" name="email" placeholder="Email" required>
    <input type="password" name="password" placeholder="Password" required>

    <button type="submit">Login</button>
</form>


</div>

</body>
</html>
