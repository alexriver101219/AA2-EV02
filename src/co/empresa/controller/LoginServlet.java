package co.empresa.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String user = req.getParameter("user");
        String pass = req.getParameter("pass");

        if ("admin".equals(user) && "1234".equals(pass)) {
            res.sendRedirect("documento");
        } else {
            res.sendRedirect("login.jsp?error=1");
        }
    }
}
