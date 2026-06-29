<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.cineflix.model.User"%>
<%
    User _user = (User) session.getAttribute("user");
    String _initial = _user != null && _user.getName() != null && !_user.getName().isEmpty()
        ? _user.getName().substring(0,1).toUpperCase() : "U";
%>
<nav class="navbar">
    <a href="index.jsp" class="logo">CINE<span>FLIX</span></a>

    <!-- Mobile hamburger -->
    <input type="checkbox" id="nav-toggle" hidden>
    <label for="nav-toggle" class="menu-btn" aria-label="Menu">
        <span></span><span></span><span></span>
    </label>

    <!-- Desktop / Tablet actions -->
    <div class="nav-actions desktop-only">
        <form action="SearchServlet" method="get" style="display:inline">
            <input class="search" type="search" name="q" placeholder="Search movies..." />
        </form>
        <% if (_user == null) { %>
            <a href="Login.jsp"><button class="btn">Login</button></a>
            <a href="Signup.jsp"><button class="btn btn-primary">Sign Up</button></a>
        <% } else { %>
            <a href="TopRatedServlet"><button class="btn">Top Rated</button></a>
            <a href="movieAssistant"><button class="btn">AI Assistant</button></a>
            <a href="WishlistServlet"><button class="btn">Wishlist</button></a>
            <div class="profile" tabindex="0">
                <div class="profile-trigger">
                    <span class="avatar"><%= _initial %></span>
                    <span><%= _user.getName() %></span>
                </div>
                <div class="profile-menu">
                    <a href="ProfileServlet">Profile</a>
                    <a href="WishlistServlet">My Wishlist</a>
                    <form action="LogoutServlet" method="post" style="margin:0">
                        <button type="submit">Logout</button>
                    </form>
                </div>
            </div>
        <% } %>
    </div>

    <!-- Mobile menu -->
    <div class="mobile-menu">
        <% if (_user == null) { %>
            <a href="Login.jsp">Login</a>
            <a href="Signup.jsp">Sign Up</a>
        <% } else { %>
            <a href="ProfileServlet">Profile (<%= _user.getName() %>)</a>
            <a href="TopRatedServlet">Top Rated</a>
            <a href="WishlistServlet">Wishlist</a>
            <form action="LogoutServlet" method="post" style="margin:0">
                <button type="submit">Logout</button>
            </form>
        <% } %>
    </div>
</nav>
