package com.aryan.Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.aryan.Model.User;
import com.aryan.Util.DBConnection;

public class UserDAO {


// 🔹 REGISTER METHOD
public boolean registerUser(User user) {

    boolean status = false;

    try {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            status = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}

// 🔹 LOGIN METHOD
public User loginUser(String email, String password) {

    User user = null;

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM users WHERE email=? AND password=?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            user = new User();
            user.setId(rs.getInt("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return user;
}
public List<User> getAllUsers() {


List<User> list = new ArrayList<>();

try {
    Connection con = DBConnection.getConnection();

    String query = "SELECT * FROM users";
    PreparedStatement ps = con.prepareStatement(query);

    ResultSet rs = ps.executeQuery();

    while (rs.next()) {
        User user = new User();

        user.setId(rs.getInt("id"));
        user.setName(rs.getString("name"));
        user.setEmail(rs.getString("email"));

        list.add(user);
    }

} catch (Exception e) {
    e.printStackTrace();
}

return list;


}
public void deleteUser(int id) {


try {
    Connection con = DBConnection.getConnection();

    String query = "DELETE FROM users WHERE id=?";
    PreparedStatement ps = con.prepareStatement(query);

    ps.setInt(1, id);
    ps.executeUpdate();

} catch (Exception e) {
    e.printStackTrace();
}


}


}
