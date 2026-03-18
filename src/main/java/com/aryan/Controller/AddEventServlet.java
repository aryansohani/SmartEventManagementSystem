package com.aryan.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.EventDAO;

@WebServlet("/AddEventServlet")
public class AddEventServlet extends HttpServlet {


protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String title = request.getParameter("title");
    String description = request.getParameter("description");
    String date = request.getParameter("date");
    String location = request.getParameter("location");
    String image = request.getParameter("image");
    int seats = Integer.parseInt(request.getParameter("seats"));

    EventDAO dao = new EventDAO();
    dao.addEvent(title, description, date, location, image, seats);

    response.sendRedirect("AdminEventServlet");
}


}
