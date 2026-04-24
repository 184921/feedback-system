<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Resultater</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">

    <div class="topbar">
        <div>
            <h1>Resultater</h1>
            <p class="small-text">Samlet oversikt over tilbakemeldinger</p>
        </div>
        <a href="admin.jsp">Tilbake</a>
    </div>

    <div class="card">
        <p><strong>Forelesning:</strong> <%= request.getAttribute("lectureName") %></p>
        <p><strong>ID:</strong> <%= request.getAttribute("lectureId") %></p>

        <%
            int gronn = (Integer) request.getAttribute("gronn");
            int gul = (Integer) request.getAttribute("gul");
            int rod = (Integer) request.getAttribute("rod");
            int total = gronn + gul + rod;
        %>

        <div class="result-grid">
            <div class="result-box result-green">
                Grønn
                <span class="count"><%= gronn %></span>
            </div>

            <div class="result-box result-yellow">
                Gul
                <span class="count"><%= gul %></span>
            </div>

            <div class="result-box result-red">
                Rød
                <span class="count"><%= rod %></span>
            </div>
        </div>

        <p style="margin-top: 20px;"><strong>Totalt antall tilbakemeldinger:</strong> <%= total %></p>
    </div>

</div>
</body>
</html>