<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.feedback.servlet.ListLecturesServlet.Lecture" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">

    <div class="topbar">
        <div>
            <h1>Studentpanel</h1>
            <p class="small-text">Logget inn som: <strong><%= session.getAttribute("username") %></strong></p>
        </div>
        <a href="logout">Logg ut</a>
    </div>

    <% if ("1".equals(request.getParameter("success"))) { %>
    <p class="success">Tilbakemelding lagret.</p>
    <% } %>

    <% if ("1".equals(request.getParameter("duplicate"))) { %>
    <p class="error">Du har allerede gitt tilbakemelding på denne forelesningen.</p>
    <% } %>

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
                <th>Gi tilbakemelding</th>
            </tr>
            <% for (Lecture lecture : lectures) { %>
            <tr>
                <td><%= lecture.getId() %></td>
                <td><%= lecture.getNavn() %></td>
                <td><%= lecture.getTidspunkt() %></td>
                <td><%= lecture.getSted() %></td>
                <td>
                    <form class="feedback-form" action="submitFeedback" method="post">
                        <input type="hidden" name="forelesningId" value="<%= lecture.getId() %>">
                        <div class="feedback-buttons">
                            <button class="feedback-button feedback-green" type="submit" name="farge" value="gronn">Grønn</button>
                            <button class="feedback-button feedback-yellow" type="submit" name="farge" value="gul">Gul</button>
                            <button class="feedback-button feedback-red" type="submit" name="farge" value="rod">Rød</button>
                        </div>
                    </form>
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