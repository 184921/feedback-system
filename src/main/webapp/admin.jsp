<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.feedback.servlet.ListLecturesServlet.Lecture" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">

    <div class="topbar">
        <div>
            <h1>Adminpanel</h1>
            <p class="small-text">Logget inn som: <strong><%= session.getAttribute("username") %></strong></p>
        </div>
        <a href="logout">Logg ut</a>
    </div>

    <% if ("1".equals(request.getParameter("success"))) { %>
    <p class="success">Forelesning lagret.</p>
    <% } %>

    <% if ("1".equals(request.getParameter("error"))) { %>
    <p class="error">Navn må fylles ut.</p>
    <% } %>

    <div class="card">
        <h2>Opprett forelesning</h2>
        <form action="createLecture" method="post">
            <label for="navn">Navn</label><br>
            <input type="text" id="navn" name="navn" required><br>

            <label for="tidspunkt">Tidspunkt</label><br>
            <input type="datetime-local" id="tidspunkt" name="tidspunkt"><br>

            <label for="sted">Sted</label><br>
            <input type="text" id="sted" name="sted"><br>

            <button type="submit">Opprett forelesning</button>
        </form>
    </div>

    <div class="card">
        <h2>Forelesninger</h2>
        <p><a href="lectures">Last inn forelesninger</a></p>

        <%
            List<Lecture> lectures = (List<Lecture>) request.getAttribute("lectures");
            if (lectures != null && !lectures.isEmpty()) {
        %>
        <table>
            <tr>
                <th>ID</th>
                <th>Navn</th>
                <th>Tidspunkt</th>
                <th>Sted</th>
                <th>Resultater</th>
            </tr>
            <% for (Lecture lecture : lectures) { %>
            <tr>
                <td><%= lecture.getId() %></td>
                <td><%= lecture.getNavn() %></td>
                <td><%= lecture.getTidspunkt() %></td>
                <td><%= lecture.getSted() %></td>
                <td>
                    <a href="viewResults?forelesningId=<%= lecture.getId() %>">Se resultater</a>
                </td>
            </tr>
            <% } %>
        </table>
        <% } else { %>
        <p class="small-text">Ingen forelesninger lastet inn ennå.</p>
        <% } %>
    </div>

</div>
</body>
</html>