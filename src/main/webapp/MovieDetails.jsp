<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.cineflix.model.Movie"%>
<%@ page import="com.cineflix.model.User"%>
<%
    Movie m = (Movie) request.getAttribute("movie");
    User u = (User) session.getAttribute("user");
    Boolean inWishObj = (Boolean) request.getAttribute("inWishlist");
    boolean inWish = inWishObj != null && inWishObj;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title><%= m.getTitle() %> — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="movie-detail">
    <img src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>">
    <div>
        <h1><%= m.getTitle() %></h1>
        <div class="meta">
            <span><%= m.getYear() %></span> &nbsp;•&nbsp;
            <span class="rating">★ <%= m.getRating() %></span>
        </div>
        <h3 style="margin-bottom:8px">Overview</h3>
        <p class="overview"><%= m.getOverview() != null ? m.getOverview() : "No overview available." %></p>

        <% if (u != null) { %>
        <form class="wishlist-toggle" action="WishlistServlet" method="post">
            <input type="hidden" name="movieId" value="<%= m.getId() %>">
            <input type="hidden" name="redirect" value="MovieDetailsServlet?id=<%= m.getId() %>">
            <% if (inWish) { %>
                <input type="hidden" name="action" value="remove">
                <button class="btn">♥ Remove from Wishlist</button>
            <% } else { %>
                <input type="hidden" name="action" value="add">
                <button class="btn btn-primary">♡ Add to Wishlist</button>
            <% } %>
        </form>
        <% } else { %>
            <p style="margin-top:20px;color:rgba(255,255,255,.6)">
                <a href="Login.jsp" style="color:var(--accent)">Login</a> to add this movie to your wishlist.
            </p>
        <% } %>
    </div>
</div>

<jsp:include page="footer.jsp" />
</body>
</html>
