<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>

<%
List<String[]> stats = (List<String[]>) request.getAttribute("stats");
%>

<!DOCTYPE html>

<html>
<head>
    <title>Event Analytics</title>

```
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

<style>
    body {
        font-family: sans-serif;
        padding: 30px;
        background: #f4f4f4;
    }

    .chart-container {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
        gap: 30px;
    }

    .card {
        background: white;
        padding: 20px;
        border-radius: 10px;
        box-shadow: 0 5px 10px rgba(0,0,0,0.1);
        text-align: center;
    }

    canvas {
        max-width: 250px;
        margin: auto;
    }
</style>
```

</head>

<body>

<h2>🥧 Event-wise Seat Distribution</h2>

<div class="chart-container">

<%
int i = 0;
for (String[] s : stats) {
String title = s[0];
int booked = Integer.parseInt(s[1]);
int total = Integer.parseInt(s[2]);
int available = total - booked;
%>

<div class="card">
    <h3><%= title %></h3>
    <canvas id="chart<%= i %>"></canvas>
</div>

<script>
    new Chart(document.getElementById('chart<%= i %>'), {
        type: 'pie',
        data: {
            labels: ["Booked", "Available"],
            datasets: [{
                data: [<%= booked %>, <%= available %>]
            }]
        }
    });
</script>

<%
i++;
}
%>

</div>

<br>
<a href="adminDashboard.jsp">⬅ Back</a>

</body>
</html>
