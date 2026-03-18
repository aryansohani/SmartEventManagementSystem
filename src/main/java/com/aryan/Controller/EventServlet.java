package com.aryan.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.EventDAO;
import com.aryan.Model.Event;

@WebServlet("/EventServlet")
public class EventServlet extends HttpServlet {


private static final long serialVersionUID = 1L;

protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    // 1. Fetch events from DAO
    EventDAO dao = new EventDAO();
    List<Event> eventList = dao.getAllEvents();

    // 2. Set data to request
    request.setAttribute("events", eventList);

    // 3. Forward to dashboard
    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
}


}
