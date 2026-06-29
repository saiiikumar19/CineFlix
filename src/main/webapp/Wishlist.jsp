<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*, com.cineflix.model.Movie" %>
<%
    List<Movie> movies = (List<Movie>) request.getAttribute("movies");
    if (movies == null) movies = Collections.emptyList();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>My Wishlist — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<section class="section">
    <div class="section-header">
        <h2>My Wishlist</h2>
        <span class="section-sub"><%= movies.size() %> saved</span>
    </div>
    <% if (movies.isEmpty()) { %>
        <p style="color:rgba(255,255,255,.6)">Your wishlist is empty. Browse movies and add some favorites.</p>
    <% } else { %>
    <div class="grid grid-trending">
        <% for (Movie m : movies) { %>
        <article class="card">
            <a href="MovieDetailsServlet?id=<%= m.getId() %>">
                <img class="poster" src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>">
            </a>
            <div class="card-body">
                <div class="card-title"><%= m.getTitle() %></div>
                <div class="card-meta">
                    <span><%= m.getYear() %></span>
                    <span class="rating">★ <%= m.getRating() %></span>
                </div>
                <form action="WishlistServlet" method="post" style="margin-top:10px">
                    <input type="hidden" name="action" value="remove">
                    <input type="hidden" name="movieId" value="<%= m.getId() %>">
                    <button class="btn" style="width:100%">Remove</button>
                </form>
            </div>
        </article>
        <% } %>
    </div>
    <% } %>
</section>
<jsp:include page="footer.jsp" />
</body>
</html>
