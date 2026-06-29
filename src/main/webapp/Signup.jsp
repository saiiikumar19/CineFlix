<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Sign Up — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="auth-wrap">
    <div class="auth-card">
        <h1>Create Account</h1>
        <p class="sub">Join CineFlix to build your wishlist.</p>
        <% String err = (String) request.getAttribute("error"); if (err != null) { %>
            <div class="error"><%= err %></div>
        <% } %>
        <form action="SignupServlet" method="post">
            <input type="text" name="name" placeholder="Enter Name" required>
            <input type="email" name="email" placeholder="Enter Email" required>
            <input type="password" name="password" placeholder="Enter Password" required minlength="6">
            <button type="submit" class="btn btn-primary">Sign Up</button>
        </form>
        <p class="alt">Already have an account? <a href="Login.jsp">Login</a></p>
    </div>
</div>
<jsp:include page="footer.jsp" />
</body>
</html>
