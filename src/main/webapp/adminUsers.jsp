<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.aryan.Model.User" %>

<%
List<User> users = (List<User>) request.getAttribute("users");
%>

<!DOCTYPE html>

<html>
<head>
    <title>Manage Users</title>

```
<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background: #f4f4f4;
        padding: 30px;
    }

    table {
        width: 100%;
        background: white;
        border-collapse: collapse;
        box-shadow: 0 5px 10px rgba(0,0,0,0.1);
    }

    th, td {
        padding: 12px;
        border-bottom: 1px solid #ddd;
        text-align: left;
    }

    th {
        background: #4A00E0;
        color: white;
    }

    tr:hover {
        background: #f1f1f1;
    }

    .back-btn {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 15px;
        background: #8E2DE2;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
</style>
```

</head>

<body>

<h2>Manage Users 👥</h2>

<table>
    <tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Action</th>
    </tr>

<%
if (users != null) {
for (User u : users) {
%>

<tr>
    <td><%= u.getId() %></td>
    <td><%= u.getName() %></td>
    <td><%= u.getEmail() %></td>

    <td>
        <a href="DeleteUserServlet?id=<%= u.getId() %>" 
           style="background:red; color:white; padding:5px 10px; border-radius:5px; text-decoration:none;"
           onclick="return confirm('Delete this user?');">
           Delete
        </a>
    </td>
</tr>

<%
}
}
%>

</table>

<a href="adminDashboard.jsp" class="back-btn">⬅ Back</a>

</body>
</html>
