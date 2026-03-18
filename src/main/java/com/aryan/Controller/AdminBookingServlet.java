package com.aryan.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.BookingDAO;

@WebServlet("/AdminBookingServlet")
public class AdminBookingServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    BookingDAO dao = new BookingDAO();
    List<String[]> bookings = dao.getAllBookings();

    request.setAttribute("bookings", bookings);

    request.getRequestDispatcher("adminBookings.jsp").forward(request, response);
}


}
