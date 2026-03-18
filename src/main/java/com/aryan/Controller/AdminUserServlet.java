package com.aryan.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.UserDAO;
import com.aryan.Model.User;

@WebServlet("/AdminUserServlet")
public class AdminUserServlet extends HttpServlet {


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    UserDAO dao = new UserDAO();
    List<User> users = dao.getAllUsers();

    request.setAttribute("users", users);

    request.getRequestDispatcher("adminUsers.jsp").forward(request, response);
}


}

