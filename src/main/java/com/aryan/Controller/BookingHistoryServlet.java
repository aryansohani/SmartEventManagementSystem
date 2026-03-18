package com.aryan.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.BookingDAO;
import com.aryan.Model.Event;
import com.aryan.Model.User;

@WebServlet("/BookingHistoryServlet")
public class BookingHistoryServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    BookingDAO dao = new BookingDAO();
    List<Event> list = dao.getUserBookings(user.getId());

    request.setAttribute("bookings", list);

    request.getRequestDispatcher("bookingHistory.jsp").forward(request, response);
}


}
