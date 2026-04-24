package com.example.feedback.servlet;

import com.example.feedback.util.DBUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String sql = "SELECT rolle FROM bruker WHERE brukernavn = ? AND passord = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String role = rs.getString("rolle");

                    HttpSession session = request.getSession();
                    session.setAttribute("username", username);
                    session.setAttribute("role", role);

                    if ("ADMIN".equals(role)) {
                        response.sendRedirect(request.getContextPath() + "/admin.jsp");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/student.jsp");
                    }
                    return;
                }
            }

            response.sendRedirect(request.getContextPath() + "/login.jsp?error=1");

        } catch (Exception e) {
            throw new ServletException("Login failed", e);
        }
    }
}