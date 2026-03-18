package com.aryan.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.BookingDAO;
import com.aryan.Model.User;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int eventId = Integer.parseInt(request.getParameter("eventId"));
    int userId = user.getId();

    BookingDAO dao = new BookingDAO();
    boolean status = dao.bookEvent(userId, eventId);

    if (status) {
        response.sendRedirect("bookingSuccess.jsp?msg=success");
    } else {
        response.sendRedirect("bookingSuccess.jsp?msg=fail");
    }
}


}
