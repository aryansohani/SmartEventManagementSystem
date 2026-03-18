package com.aryan.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.EventDAO;

@WebServlet("/DeleteEventServlet")
public class DeleteEventServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));

    EventDAO dao = new EventDAO();
    dao.deleteEvent(id);

    response.sendRedirect("AdminEventServlet");
}


}
