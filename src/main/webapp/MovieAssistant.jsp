<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.cineflix.model.Movie" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AI Movie Assistant</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#141414;
    color:white;
    margin:0;
    padding:0;
}

.container{
    width:80%;
    margin:auto;
    margin-top:40px;
}

h1{
    text-align:center;
    color:#e50914;
}

.form-box{
    background:#222;
    padding:20px;
    border-radius:10px;
}

textarea{
    width:100%;
    height:120px;
    padding:10px;
    font-size:16px;
    border-radius:6px;
    border:none;
}

button{
    margin-top:15px;
    background:#e50914;
    color:white;
    border:none;
    padding:12px 25px;
    border-radius:6px;
    cursor:pointer;
}

button:hover{
    background:#b20710;
}

.movie-card{
    margin-top:30px;
    background:#222;
    padding:20px;
    border-radius:10px;
    display:flex;
    gap:20px;
}

.movie-card img{
    width:250px;
    border-radius:8px;
}

.details{
    flex:1;
}

.error{
    color:red;
    margin-top:15px;
}

.success{
    color:#00ff88;
}

</style>

</head>
<body>

<div class="container">

<h1>AI Movie Discovery Assistant</h1>

<div class="form-box">

<form action="movieAssistant" method="post">

<label>
Describe the movie story:
</label>

<br><br>

<textarea
name="story"
placeholder="Example: A man survives alone on Mars using science..."
><%= request.getAttribute("story") == null ? "" : request.getAttribute("story") %></textarea>

<br>

<button type="submit">
Find Movie
</button>

</form>

<%
String error=(String)request.getAttribute("error");

if(error!=null){
%>

<p class="error"><%= error %></p>

<%
}
%>

</div>

<%

Movie movie=(Movie)request.getAttribute("movie");

String aiMovieTitle=
(String)request.getAttribute("aiMovieTitle");

if(movie!=null){

%>

<div class="movie-card">

<img src="<%= movie.getPosterUrl() %>">

<div class="details">

<h2 class="success">
AI Prediction:
<%= aiMovieTitle %>
</h2>

<h2>
<%= movie.getTitle() %>
</h2>

<p>
<b>Year:</b>
<%= movie.getYear() %>
</p>

<p>
<b>Rating:</b>
<%= movie.getRating() %>
</p>

<p>
<b>Overview:</b>
<%= movie.getOverview() %>
</p>

</div>

</div>

<%
}
%>

</div>

</body>
</html>