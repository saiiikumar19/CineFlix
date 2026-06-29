package com.cineflix.dao;

import com.cineflix.db.DBConnection;
import com.cineflix.model.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    private Movie map(ResultSet rs) throws SQLException {
        Movie m = new Movie();
        m.setId(rs.getInt("id"));
        m.setTitle(rs.getString("title"));
        m.setYear(rs.getInt("year"));
        m.setRating(rs.getDouble("rating"));
        m.setPosterUrl(rs.getString("poster_url"));
        m.setOverview(rs.getString("overview"));
        m.setTrending(rs.getInt("is_trending") == 1);
        m.setTopRated(rs.getInt("is_top_rated") == 1);
        return m;
    }

    public List<Movie> findTrending() throws SQLException {
        return query("SELECT * FROM movies WHERE is_trending=1 ORDER BY rating DESC");
    }

    public List<Movie> findTopRated() throws SQLException {
        return query("SELECT * FROM movies WHERE is_top_rated=1 ORDER BY rating DESC LIMIT 3");
    }

    public List<Movie> search(String q) throws SQLException {
        List<Movie> out = new ArrayList<>();
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT * FROM movies WHERE LOWER(title) LIKE ? ORDER BY rating DESC")) {
            ps.setString(1, "%" + q.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public Movie findById(int id) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM movies WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    private List<Movie> query(String sql) throws SQLException {
        List<Movie> out = new ArrayList<>();
        try (Connection c = DBConnection.get();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) out.add(map(rs));
        }
        return out;
    }
}
