<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
Boolean isAdmin = (Boolean) session.getAttribute("admin");

if (isAdmin == null || !isAdmin) {
response.sendRedirect("login.jsp");
return;
}
%>

<!DOCTYPE html>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>


<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', sans-serif;
        background: #f4f4f4;
    }

    /* SIDEBAR */
    .sidebar {
        width: 240px;
        height: 100vh;
        background: linear-gradient(180deg, #4A00E0, #8E2DE2);
        color: white;
        position: fixed;
        padding-top: 30px;
    }

    .sidebar h2 {
        text-align: center;
        margin-bottom: 40px;
        font-size: 22px;
    }

    .sidebar a {
        display: block;
        padding: 14px 25px;
        color: white;
        text-decoration: none;
        transition: 0.3s;
        font-size: 15px;
    }

    .sidebar a:hover {
        background: rgba(255,255,255,0.15);
        padding-left: 30px;
    }

    /* MAIN */
    .main {
        margin-left: 240px;
        padding: 30px;
    }

    /* TOPBAR */
    .topbar {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 30px;
    }

    .topbar h1 {
        margin: 0;
        font-size: 24px;
    }

    .logout-btn {
        background: #4A00E0;
        color: white;
        padding: 8px 16px;
        border-radius: 5px;
        text-decoration: none;
        transition: 0.3s;
    }

    .logout-btn:hover {
        background: #8E2DE2;
    }

    /* CARDS */
    .cards {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
        gap: 20px;
    }

    .card {
        background: white;
        padding: 20px;
        border-radius: 12px;
        box-shadow: 0 5px 15px rgba(0,0,0,0.1);
        transition: 0.3s;
    }

    .card:hover {
        transform: translateY(-5px);
    }

    .card h3 {
        margin-bottom: 10px;
        font-size: 18px;
    }

    .card p {
        color: gray;
        font-size: 14px;
    }

    .card a {
        display: inline-block;
        margin-top: 10px;
        padding: 8px 12px;
        background: #8E2DE2;
        color: white;
        border-radius: 5px;
        text-decoration: none;
        font-size: 14px;
    }

</style>


</head>

<body>

<!-- SIDEBAR -->

<div class="sidebar">
    <h2>Admin Panel 🛠️</h2>


<a href="adminDashboard.jsp">🏠 Dashboard</a>
<a href="addEvent.jsp">➕ Add Event</a>
<a href="AdminEventServlet">📋 Manage Events</a>
<a href="AdminUserServlet">👥 Manage Users</a>
<a href="AdminBookingServlet">📋 View Bookings</a>
<a href="AdminStatsServlet">📊 Analytics</a>


</div>

<!-- MAIN -->

<div class="main">


<!-- TOPBAR -->
<div class="topbar">
    <h1>Welcome Admin 👑</h1>
    <a href="LogoutServlet" class="logout-btn">Logout</a>
</div>

<!-- CARDS -->
<div class="cards">

    <div class="card">
        <h3>➕ Add New Event</h3>
        <p>Create and publish new events.</p>
        <a href="addEvent.jsp">Add Event</a>
    </div>

    <div class="card">
        <h3>📋 Manage Events</h3>
        <p>View, edit, or delete events.</p>
        <a href="AdminEventServlet">View Events</a>
    </div>

    <div class="card">
        <h3>👥 Users</h3>
        <p>Manage registered users.</p>
        <a href="AdminUserServlet">👥 Manage Users</a>
    </div>

    <div class="card">
        <h3>📊 Reports</h3>
        <p>View system analytics.</p>
        <a href="AdminBookingServlet">📋 View Bookings</a>
    </div>

</div>


</div>

</body>
</html>
