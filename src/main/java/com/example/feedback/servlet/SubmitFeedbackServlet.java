package com.example.feedback.servlet;

import com.example.feedback.util.DBUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/submitFeedback")
public class SubmitFeedbackServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String lectureIdStr = request.getParameter("forelesningId");
        String farge = request.getParameter("farge");
        String username = (String) request.getSession().getAttribute("username");

        if (lectureIdStr == null || lectureIdStr.isBlank() || farge == null || farge.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/lectures?error=1");
            return;
        }

        String sql = "INSERT INTO tilbakemelding (forelesning_id, student_brukernavn, farge) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(lectureIdStr));
            ps.setString(2, username);
            ps.setString(3, farge);

            ps.executeUpdate();

            response.sendRedirect(request.getContextPath() + "/student.jsp?success=1");

        } catch (Exception e) {
            String msg = e.getMessage() == null ? "" : e.getMessage().toLowerCase();

            if (msg.contains("unique") || msg.contains("duplicate")) {
                response.sendRedirect(request.getContextPath() + "/student.jsp?duplicate=1");
            } else {
                throw new ServletException("Could not submit feedback", e);
            }
        }
    }
}