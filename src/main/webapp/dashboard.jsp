<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.aryan.Model.Event, com.aryan.Model.User" %>

<%
// 🔐 Session Check
User user = (User) session.getAttribute("user");
if (user == null) {
response.sendRedirect("login.jsp");
return;
}


// Get events from servlet
List<Event> events = (List<Event>) request.getAttribute("events");


%>

<!DOCTYPE html>

<html>
<head>
    <title>User Dashboard</title>


<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', sans-serif;
        background: #f4f4f4;
    }

    .navbar {
        background: #4A00E0;
        color: white;
        padding: 15px 30px;
        display: flex;
        justify-content: space-between;
    }

    .container {
        padding: 20px;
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
        height: 180px;
        object-fit: cover;
    }

    .card-content {
        padding: 15px;
    }

    .card h3 {
        margin: 0 0 10px;
    }

    .btn {
        display: inline-block;
        padding: 8px 12px;
        background: #8E2DE2;
        color: white;
        border-radius: 5px;
        text-decoration: none;
        margin-top: 10px;
    }

    .logout-btn {
        color: white;
        text-decoration: none;
    }
</style>


</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
    <div>Welcome, <%= user.getName() %> 👋</div>
    <a href="LogoutServlet" class="logout-btn">Logout</a>
    
    <a href="BookingHistoryServlet" class="logout-btn" style="margin-right:15px;">
    My Bookings
</a>

</div>

<!-- EVENTS -->
<div class="container">
    <h2>Available Events</h2>

    <div class="events">

        <%
            if (events != null && !events.isEmpty()) {
                for (Event e : events) {
        %>

        <div class="card">
            <img src="<%= request.getContextPath() + "/" + e.getImage() %>" alt="event">

            <div class="card-content">
                <h3><%= e.getTitle() %></h3>
                <p><%= e.getDescription() %></p>
                <p><b>Date:</b> <%= e.getEventDate() %></p>
                <p><b>Location:</b> <%= e.getLocation() %></p>
                <p><b>Seats Left:</b> <%= e.getAvailableSeats() %></p>

                <a href="BookingServlet?eventId=<%= e.getId() %>" class="btn">Book Now</a>
            </div>
        </div>

        <%
                }
            } else {
        %>
            <p>No events available.</p>
        <%
            }
        %>

    </div>
</div>


</body>
</html>
