package com.cineflix.model;

public class Movie {
    private int id;
    private String title;
    private int year;
    private double rating;
    private String posterUrl;
    private String overview;
    private boolean trending;
    private boolean topRated;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String t) { this.title = t; }
    public int getYear() { return year; }
    public void setYear(int y) { this.year = y; }
    public double getRating() { return rating; }
    public void setRating(double r) { this.rating = r; }
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String p) { this.posterUrl = p; }
    public String getOverview() { return overview; }
    public void setOverview(String o) { this.overview = o; }
    public boolean isTrending() { return trending; }
    public void setTrending(boolean b) { this.trending = b; }
    public boolean isTopRated() { return topRated; }
    public void setTopRated(boolean b) { this.topRated = b; }
}
