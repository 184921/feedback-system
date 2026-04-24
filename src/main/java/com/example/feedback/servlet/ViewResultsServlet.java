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
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/viewResults")
public class ViewResultsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String lectureIdStr = request.getParameter("forelesningId");
        if (lectureIdStr == null || lectureIdStr.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/admin.jsp");
            return;
        }

        int lectureId = Integer.parseInt(lectureIdStr);

        String lectureSql = "SELECT navn FROM forelesning WHERE id = ?";
        String resultSql = """
                SELECT farge, COUNT(*) AS antall
                FROM tilbakemelding
                WHERE forelesning_id = ?
                GROUP BY farge
                """;

        try (Connection conn = DBUtil.getConnection()) {
            String lectureName = "";

            try (PreparedStatement ps = conn.prepareStatement(lectureSql)) {
                ps.setInt(1, lectureId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        lectureName = rs.getString("navn");
                    }
                }
            }

            Map<String, Integer> counts = new HashMap<>();
            counts.put("gronn", 0);
            counts.put("gul", 0);
            counts.put("rod", 0);

            try (PreparedStatement ps = conn.prepareStatement(resultSql)) {
                ps.setInt(1, lectureId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        counts.put(rs.getString("farge"), rs.getInt("antall"));
                    }
                }
            }

            request.setAttribute("lectureId", lectureId);
            request.setAttribute("lectureName", lectureName);
            request.setAttribute("gronn", counts.get("gronn"));
            request.setAttribute("gul", counts.get("gul"));
            request.setAttribute("rod", counts.get("rod"));

            request.getRequestDispatcher("/results.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Could not fetch results", e);
        }
    }
}