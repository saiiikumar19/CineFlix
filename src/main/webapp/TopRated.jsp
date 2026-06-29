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
    <title>Top Rated — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<section class="section">
    <div class="section-header">
        <h2>Top Rated Movies</h2>
        <span class="section-sub">Critics' favorites</span>
    </div>
    <div class="grid grid-top">
        <% int rank=1; for (Movie m : movies) { %>
        <a href="MovieDetailsServlet?id=<%= m.getId() %>">
            <article class="card top-card">
                <img class="poster" src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>">
                <div class="card-body">
                    <div class="card-title"><span class="rank">#<%= rank++ %></span><%= m.getTitle() %></div>
                    <div class="card-meta"><span>Highly Rated</span><span class="rating">★ <%= m.getRating() %></span></div>
                </div>
            </article>
        </a>
        <% } %>
    </div>
</section>
<jsp:include page="footer.jsp" />
</body>
</html>
