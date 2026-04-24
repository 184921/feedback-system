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
import java.sql.Timestamp;

@WebServlet("/createLecture")
public class CreateLectureServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String navn = request.getParameter("navn");
        String tidspunkt = request.getParameter("tidspunkt");
        String sted = request.getParameter("sted");

        if (navn == null || navn.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/admin.jsp?error=1");
            return;
        }

        String sql = "INSERT INTO forelesning (navn, tidspunkt, sted) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, navn);
            if (tidspunkt == null || tidspunkt.isBlank()) {
                ps.setTimestamp(2, null);
            } else {
                ps.setTimestamp(2, Timestamp.valueOf(tidspunkt.replace("T", " ") + ":00"));
            }
            ps.setString(3, sted);

            ps.executeUpdate();

            response.sendRedirect(request.getContextPath() + "/admin.jsp?success=1");

        } catch (Exception e) {
            throw new ServletException("Could not create lecture", e);
        }
    }
}