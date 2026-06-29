<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Login — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="auth-wrap">
    <div class="auth-card">
        <h1>Welcome Back</h1>
        <p class="sub">Login to continue.</p>
        <% if ("1".equals(request.getParameter("registered"))) { %>
            <div class="error" style="background:rgba(0,200,80,.15);border-color:rgba(0,200,80,.4);color:#b4ffb4">
                Account created. Please login.
            </div>
        <% }
           String err = (String) request.getAttribute("error"); if (err != null) { %>
            <div class="error"><%= err %></div>
        <% } %>
        <form action="LoginServlet" method="post">
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>
            <button type="submit" class="btn btn-primary">Login</button>
        </form>
        <p class="alt">No account? <a href="Signup.jsp">Sign up</a></p>
    </div>
</div>
<jsp:include page="footer.jsp" />
</body>
</html>
