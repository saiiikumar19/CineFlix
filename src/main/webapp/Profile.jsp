<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.cineflix.model.User" %>
<% User u = (User) session.getAttribute("user"); %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Profile — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<section class="section">
    <div class="auth-card" style="margin:0 auto">
        <h1>My Profile</h1>
        <p class="sub">Account details</p>
        <p><strong>Name:</strong> <%= u.getName() %></p>
        <p style="margin-top:8px"><strong>Email:</strong> <%= u.getEmail() %></p>
        <div style="display:flex;gap:10px;margin-top:24px">
            <a href="WishlistServlet" style="flex:1"><button class="btn" style="width:100%">My Wishlist</button></a>
            <form action="LogoutServlet" method="post" style="flex:1;margin:0">
                <button class="btn btn-primary" style="width:100%">Logout</button>
            </form>
        </div>
    </div>
</section>
<jsp:include page="footer.jsp" />
</body>
</html>
