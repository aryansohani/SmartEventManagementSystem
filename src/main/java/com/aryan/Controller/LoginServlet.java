package com.aryan.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.aryan.Dao.UserDAO;
import com.aryan.Model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {


private static final long serialVersionUID = 1L;

protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    // 1. Get form data
    String email = request.getParameter("email");
    String password = request.getParameter("password");

    // 2. Null safety
    if (email == null) email = "";
    if (password == null) password = "";

    // 3. Admin Login Check
    if ("admin@gmail.com".equals(email) && "admin".equals(password)) {

        HttpSession session = request.getSession();
        session.setAttribute("admin", true);

        response.sendRedirect("adminDashboard.jsp");
        return;
    }

    // 4. Normal User Login
    UserDAO dao = new UserDAO();
    User user = dao.loginUser(email, password);

    if (user != null) {

        // Create session for user
        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        // Redirect to user dashboard
        response.sendRedirect("EventServlet");

    } else {
        // Login failed → back to login page
        response.sendRedirect("login.jsp?error=1");
    }
}


}
