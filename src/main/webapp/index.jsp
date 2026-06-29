<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.cineflix.dao.MovieDAO"%>
<%@ page import="com.cineflix.model.Movie"%>
<%
    MovieDAO _mdao = new MovieDAO();
    List<Movie> trending = Collections.emptyList();
    List<Movie> top3 = Collections.emptyList();
    try { trending = _mdao.findTrending(); 
    top3 = _mdao.findTopRated(); } catch (Exception ignored) {}
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <title>CineFlix — Find a best for you</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<jsp:include page="navbar.jsp" />

<section class="hero">
    <h1>Find a <em>Best</em> for You</h1>
    <p>Discover trending titles, top-rated picks and timeless favorites — all in one place.</p>
</section>

<section class="section">
    <div class="section-header">
        <h2>Trending Now</h2>
        <span class="section-sub">Updated daily</span>
    </div>
    <div class="grid grid-trending">
        <% for (Movie m : trending) { %>
        <a href="MovieDetailsServlet?id=<%= m.getId() %>">
            <article class="card">
                <img class="poster" src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>" loading="lazy">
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
</section>

<% if (session.getAttribute("user") != null) { %>
<section class="section">
    <div class="section-header">
        <h2>Top 3 Highly Rated</h2>
        <span class="section-sub">Critics' favorites</span>
    </div>
    <div class="grid grid-top">
        <% int rank = 1; for (Movie m : top3) { %>
        <a href="MovieDetailsServlet?id=<%= m.getId() %>">
            <article class="card top-card">
                <img class="poster" src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>" loading="lazy">
                <div class="card-body">
                    <div class="card-title">
                        <span class="rank">#<%= rank++ %></span><%= m.getTitle() %>
                    </div>
                    <div class="card-meta">
                        <span>Highly Rated</span>
                        <span class="rating">★ <%= m.getRating() %></span>
                    </div>
                </div>
            </article>
        </a>
        <% } %>
    </div>
    <div class="explore-wrap">
        <a href="SearchServlet"><button class="btn btn-primary btn-explore">Explore All</button></a>
    </div>
</section>
<% } else { %>
<section class="section" style="text-align:center">
    <h2>Want personalized picks and a wishlist?</h2>
    <p style="color:rgba(255,255,255,.6);margin:10px 0 22px">
        Sign up or login to unlock Top Rated movies, wishlists, and your profile.
    </p>
    <a href="Signup.jsp"><button class="btn btn-primary btn-explore">Get Started</button></a>
</section>
<% } %>

<jsp:include page="footer.jsp" />
</body>
</html>
