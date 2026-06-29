<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*, com.cineflix.model.Movie" %>
<%
    List<Movie> results = (List<Movie>) request.getAttribute("results");
    String query = (String) request.getAttribute("query");
    String notFound = (String) request.getAttribute("notFound");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>Search — CineFlix</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />

<% if (notFound != null) { %>
    <div class="popup"><%= notFound %></div>
<% } %>

<section class="section">
    <div class="section-header"><h2>Search Movies</h2></div>
    <form action="SearchServlet" method="get" style="margin-bottom:24px;display:flex;gap:10px;flex-wrap:wrap">
        <input class="search" style="flex:1;min-width:220px" type="search" name="q"
               value="<%= query != null ? query : "" %>" placeholder="Type a movie title..." autofocus>
        <button class="btn btn-primary">Search</button>
    </form>

    <% if (results != null) { %>
        <% if (results.isEmpty()) { %>
            <p style="color:rgba(255,255,255,.6)">No movies found for "<%= query %>".</p>
        <% } else { %>
        <div class="grid grid-trending">
            <% for (Movie m : results) { %>
            <a href="MovieDetailsServlet?id=<%= m.getId() %>">
                <article class="card">
                    <img class="poster" src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>">
                    <div class="card-body">
                        <div class="card-title"><%= m.getTitle() %></div>
                        <div class="card-meta">
                            <span><%= m.getYear() %></span>
                            <span class="rating">★ <%= m.getRating() %></span>
                        </div>
                    </div>
                </article>
            </a>
            <% } %>
        </div>
        <% } %>
    <% } %>
</section>

<jsp:include page="footer.jsp" />
</body>
</html>
