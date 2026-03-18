<%@ page contentType="text/html;charset=UTF-8" %>

<%
String message = request.getParameter("msg");
%>

<!DOCTYPE html>

<html>
<head>
    <title>Booking Status</title>
</head>

<body style="text-align:center; font-family:sans-serif; margin-top:100px;">

<h2>
<%
    if ("success".equals(message)) {
%>
    🎉 Booking Successful!
<%
    } else {
%>
    ❌ Booking Failed (No Seats)
<%
    }
%>
</h2>

<a href="EventServlet">Back to Dashboard</a>

</body>
</html>
