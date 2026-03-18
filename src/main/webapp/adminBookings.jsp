<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>

<%
List<String[]> bookings = (List<String[]>) request.getAttribute("bookings");
%>

<!DOCTYPE html>

<html>
<head>
    <title>All Bookings</title>


<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        padding: 30px;
        background: #f4f4f4;
    }

    table {
        width: 100%;
        background: white;
        border-collapse: collapse;
    }

    th, td {
        padding: 12px;
        border-bottom: 1px solid #ddd;
    }

    th {
        background: #4A00E0;
        color: white;
    }
</style>


</head>

<body>

<h2>All Bookings 📋</h2>

<table>
<tr>
    <th>Name</th>
    <th>Email</th>
    <th>Event</th>
    <th>Date</th>
</tr>

<%
for (String[] b : bookings) {
%>

<tr>
    <td><%= b[0] %></td>
    <td><%= b[1] %></td>
    <td><%= b[2] %></td>
    <td><%= b[3] %></td>
</tr>

<%
}
%>

</table>

<a href="adminDashboard.jsp">⬅ Back</a>

</body>
</html>
