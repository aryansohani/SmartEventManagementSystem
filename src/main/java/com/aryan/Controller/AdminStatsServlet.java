package com.aryan.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.EventDAO;

@WebServlet("/AdminStatsServlet")
public class AdminStatsServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    EventDAO dao = new EventDAO();
    List<String[]> stats = dao.getEventStats();

    request.setAttribute("stats", stats);

    request.getRequestDispatcher("adminStats.jsp").forward(request, response);
}


}

