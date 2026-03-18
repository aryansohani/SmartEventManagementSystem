package com.aryan.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.EventDAO;
import com.aryan.Model.Event;

@WebServlet("/AdminEventServlet")
public class AdminEventServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    EventDAO dao = new EventDAO();
    List<Event> events = dao.getAllEvents();

    request.setAttribute("events", events);

    request.getRequestDispatcher("adminEvents.jsp").forward(request, response);
}


}
