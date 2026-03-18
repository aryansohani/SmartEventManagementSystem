package com.aryan.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

private static final long serialVersionUID = 1L;

protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    // 1. Get session (if exists)
    HttpSession session = request.getSession(false);

    // 2. Invalidate session
    if (session != null) {
        session.invalidate();
    }

    // 3. Redirect to login page
    response.sendRedirect("login.jsp");
}

}