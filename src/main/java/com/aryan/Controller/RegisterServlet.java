package com.aryan.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.aryan.Dao.UserDAO;
import com.aryan.Model.User;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {


protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    // 1. Get data from form
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String password = request.getParameter("password");

    // 2. Create User object
    User user = new User();
    user.setName(name);
    user.setEmail(email);
    user.setPassword(password);

    // 3. Call DAO
    UserDAO dao = new UserDAO();
    boolean status = dao.registerUser(user);

    // 4. Response
    if (status) {
        response.sendRedirect("login.jsp"); // success
    } else {
        response.getWriter().println("Registration Failed!");
    }
}


}
