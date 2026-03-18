<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.aryan.Model.Event" %>

<%
List<Event> bookings = (List<Event>) request.getAttribute("bookings");


// 🔥 Create map to count events
Map<Integer, Integer> countMap = new HashMap<>();
Map<Integer, Event> eventMap = new HashMap<>();

if (bookings != null) {
    for (Event e : bookings) {
        int id = e.getId();

        countMap.put(id, countMap.getOrDefault(id, 0) + 1);
        eventMap.put(id, e);
    }
}


%>

<!DOCTYPE html>

<html>
<head>
    <title>My Bookings</title>


<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background: #f4f4f4;
        padding: 20px;
    }

    .card {
        background: white;
        margin-bottom: 15px;
        padding: 15px;
        border-radius: 10px;
        display: flex;
        gap: 15px;
        box-shadow: 0 5px 10px rgba(0,0,0,0.1);
    }

    img {
        width: 120px;
        height: 80px;
        object-fit: cover;
        border-radius: 8px;
    }

    .info {
        flex: 1;
    }
</style>


</head>

<body>

<h2>My Bookings 🎟️</h2>

<%
for (Integer id : eventMap.keySet()) {
Event e = eventMap.get(id);
int count = countMap.get(id);
%>

<div class="card">
    <img src="<%= request.getContextPath() + "/" + e.getImage() %>">


<div class="info">
    <h3>
        <%= e.getTitle() %> 
        <span style="color:#8E2DE2;">x<%= count %></span>
    </h3>
    <p><b>Date:</b> <%= e.getEventDate() %></p>
    <p><b>Location:</b> <%= e.getLocation() %></p>
</div>


</div>

<%
}
%>

<a href="EventServlet">⬅ Back to Dashboard</a>

</body>
</html>
