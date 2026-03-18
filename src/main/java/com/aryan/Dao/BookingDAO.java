package com.aryan.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.aryan.Model.Event;
import com.aryan.Util.DBConnection;

public class BookingDAO {


// 🔹 BOOK EVENT
public boolean bookEvent(int userId, int eventId) {

    boolean status = false;

    try {
        Connection con = DBConnection.getConnection();

        // 1. Check seats
        String checkQuery = "SELECT available_seats FROM events WHERE id=?";
        PreparedStatement ps1 = con.prepareStatement(checkQuery);
        ps1.setInt(1, eventId);

        ResultSet rs = ps1.executeQuery();

        if (rs.next()) {
            int seats = rs.getInt("available_seats");

            if (seats > 0) {

                // 2. Insert booking
                String insertQuery = "INSERT INTO bookings (user_id, event_id) VALUES (?, ?)";
                PreparedStatement ps2 = con.prepareStatement(insertQuery);

                ps2.setInt(1, userId);
                ps2.setInt(2, eventId);
                ps2.executeUpdate();

                // 3. Reduce seats
                String updateQuery = "UPDATE events SET available_seats = available_seats - 1 WHERE id=?";
                PreparedStatement ps3 = con.prepareStatement(updateQuery);

                ps3.setInt(1, eventId);
                ps3.executeUpdate();

                status = true;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}

// 🔹 GET USER BOOKINGS (History)
public List<Event> getUserBookings(int userId) {

    List<Event> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT e.* FROM bookings b " +
                       "JOIN events e ON b.event_id = e.id " +
                       "WHERE b.user_id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Event e = new Event();

            e.setId(rs.getInt("id"));
            e.setTitle(rs.getString("title"));
            e.setDescription(rs.getString("description"));
            e.setEventDate(rs.getString("event_date"));
            e.setLocation(rs.getString("location"));
            e.setImage(rs.getString("image"));

            list.add(e);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
public List<String[]> getAllBookings() {


List<String[]> list = new ArrayList<>();

try {
    Connection con = DBConnection.getConnection();

    String query = "SELECT u.name, u.email, e.title, b.booking_date " +
                   "FROM bookings b " +
                   "JOIN users u ON b.user_id = u.id " +
                   "JOIN events e ON b.event_id = e.id";

    PreparedStatement ps = con.prepareStatement(query);
    ResultSet rs = ps.executeQuery();

    while (rs.next()) {

        String[] data = new String[4];
        data[0] = rs.getString("name");
        data[1] = rs.getString("email");
        data[2] = rs.getString("title");
        data[3] = rs.getString("booking_date");

        list.add(data);
    }

} catch (Exception e) {
    e.printStackTrace();
}

return list;


}


}
