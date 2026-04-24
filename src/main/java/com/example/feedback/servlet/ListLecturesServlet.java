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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/lectures")
public class ListLecturesServlet extends HttpServlet {

    public static class Lecture {
        private final int id;
        private final String navn;
        private final String tidspunkt;
        private final String sted;

        public Lecture(int id, String navn, String tidspunkt, String sted) {
            this.id = id;
            this.navn = navn;
            this.tidspunkt = tidspunkt;
            this.sted = sted;
        }

        public int getId() { return id; }
        public String getNavn() { return navn; }
        public String getTidspunkt() { return tidspunkt; }
        public String getSted() { return sted; }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String sql = "SELECT id, navn, tidspunkt, sted FROM forelesning ORDER BY id DESC";
        List<Lecture> lectures = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lectures.add(new Lecture(
                        rs.getInt("id"),
                        rs.getString("navn"),
                        rs.getString("tidspunkt"),
                        rs.getString("sted")
                ));
            }

            request.setAttribute("lectures", lectures);

            String role = (String) request.getSession().getAttribute("role");
            if ("ADMIN".equals(role)) {
                request.getRequestDispatcher("/admin.jsp").forward(request, response);
            } else {
                request.getRequestDispatcher("/student.jsp").forward(request, response);
            }

        } catch (Exception e) {
            throw new ServletException("Could not list lectures", e);
        }
    }
}