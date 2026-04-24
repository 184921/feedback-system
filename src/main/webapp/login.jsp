<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">
    <h1>Feedback System</h1>
    <p class="small-text">Logg inn for å bruke systemet.</p>

    <% if ("1".equals(request.getParameter("error"))) { %>
    <p class="error">Feil brukernavn eller passord.</p>
    <% } %>

    <div class="card">
        <form action="login" method="post">
            <label for="username">Brukernavn</label><br>
            <input type="text" id="username" name="username" required><br>

            <label for="password">Passord</label><br>
            <input type="password" id="password" name="password" required><br>

            <button type="submit">Logg inn</button>
        </form>
    </div>

    <div class="card">
        <h2>Testbrukere</h2>
        <p><strong>Admin:</strong> admin / admin123</p>
        <p><strong>Student:</strong> student1 / student123</p>
    </div>
</div>
</body>
</html>