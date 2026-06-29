package com.cineflix.dao;

import com.cineflix.db.DBConnection;
import com.cineflix.model.User;

import java.sql.*;

public class UserDAO {

    public boolean emailExists(String email) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement("SELECT 1 FROM users WHERE email=?")) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public boolean register(String name, String email, String password) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO users(name,email,password) VALUES(?,?,?)")) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password); // NOTE: hash in production (BCrypt)
            return ps.executeUpdate() > 0;
        }
    }

    public User login(String email, String password) throws SQLException {
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT id,name,email FROM users WHERE email=? AND password=?")) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new User(rs.getInt("id"), rs.getString("name"), rs.getString("email"));
                return null;
            }
        }
    }
}
