<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.aryan.Model.Event" %>

<%
List<Event> events = (List<Event>) request.getAttribute("events");
%>

<!DOCTYPE html>

<html>
<head>
    <title>Manage Events</title>


<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', sans-serif;
        background: #f4f4f4;
    }

    .container {
        padding: 30px;
    }

    h2 {
        margin-bottom: 20px;
    }

    .events {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        gap: 20px;
    }

    .card {
        background: white;
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 5px 15px rgba(0,0,0,0.1);
    }

    .card img {
        width: 100%;
        height: 150px;
        object-fit: cover;
    }

    .card-content {
        padding: 15px;
    }

    .btn {
        display: inline-block;
        margin-top: 10px;
        padding: 6px 10px;
        background: red;
        color: white;
        text-decoration: none;
        border-radius: 5px;
        font-size: 14px;
    }

    .back-btn {
        display: inline-block;
        margin-top: 20px;
        padding: 8px 12px;
        background: #4A00E0;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
</style>


</head>

<body>

<div class="container">

<h2>Manage Events 📋</h2>

<div class="events">

<%
if (events != null && !events.isEmpty()) {
for (Event e : events) {
%>

<div class="card">
    <img src="<%= request.getContextPath() + "/" + e.getImage() %>">


<div class="card-content"> <h3><%= e.getTitle() %></h3> <p><%= e.getLocation() %></p> <p>Seats Left: <%= e.getAvailableSeats() %></p> <!-- DELETE BUTTON --> <a href="DeleteEventServlet?id=<%= e.getId() %>" class="btn" onclick="return confirm('Are you sure you want to delete this event?');"> Delete </a> </div>


</div>

<%
}
} else {
%> <p>No events found.</p>
<%
}
%>

</div>

<a href="adminDashboard.jsp" class="back-btn">⬅ Back to Dashboard</a>

</div>

</body>
</html>
