package com.cineflix.dao;

import com.cineflix.db.DBConnection;
import com.cineflix.model.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WishlistDAO {

    public boolean add(int userId, int movieId) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT IGNORE INTO wishlist(user_id, movie_id) VALUES(?,?)")) {
            ps.setInt(1, userId); ps.setInt(2, movieId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean remove(int userId, int movieId) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "DELETE FROM wishlist WHERE user_id=? AND movie_id=?")) {
            ps.setInt(1, userId); ps.setInt(2, movieId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean contains(int userId, int movieId) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT 1 FROM wishlist WHERE user_id=? AND movie_id=?")) {
            ps.setInt(1, userId); ps.setInt(2, movieId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public Set<Integer> idsForUser(int userId) throws SQLException {
        Set<Integer> ids = new HashSet<>();
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT movie_id FROM wishlist WHERE user_id=?")) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ids.add(rs.getInt(1));
            }
        }
        return ids;
    }

    public List<Movie> moviesForUser(int userId) throws SQLException {
        List<Movie> out = new ArrayList<>();
        String sql = "SELECT m.* FROM movies m JOIN wishlist w ON w.movie_id=m.id WHERE w.user_id=? ORDER BY w.added_at DESC";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Movie m = new Movie();
                    m.setId(rs.getInt("id"));
                    m.setTitle(rs.getString("title"));
                    m.setYear(rs.getInt("year"));
                    m.setRating(rs.getDouble("rating"));
                    m.setPosterUrl(rs.getString("poster_url"));
                    m.setOverview(rs.getString("overview"));
                    out.add(m);
                }
            }
        }
        return out;
    }
}
