package com.aryan.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.aryan.Model.Event;
import com.aryan.Util.DBConnection;

public class EventDAO {


// 🔹 Fetch all events
public List<Event> getAllEvents() {

    List<Event> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM events ORDER BY event_date ASC";
        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Event event = new Event();

            event.setId(rs.getInt("id"));
            event.setTitle(rs.getString("title"));
            event.setDescription(rs.getString("description"));
            event.setEventDate(rs.getString("event_date"));
            event.setLocation(rs.getString("location"));
            event.setImage(rs.getString("image"));
            event.setTotalSeats(rs.getInt("total_seats"));
            event.setAvailableSeats(rs.getInt("available_seats"));

            list.add(event);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
public void addEvent(String title, String description, String date,
String location, String image, int seats) {


try {
    Connection con = DBConnection.getConnection();

    String query = "INSERT INTO events (title, description, event_date, location, image, total_seats, available_seats) VALUES (?, ?, ?, ?, ?, ?, ?)";

    PreparedStatement ps = con.prepareStatement(query);

    ps.setString(1, title);
    ps.setString(2, description);
    ps.setString(3, date);
    ps.setString(4, location);
    ps.setString(5, image);
    ps.setInt(6, seats);
    ps.setInt(7, seats);

    ps.executeUpdate();

} catch (Exception e) {
    e.printStackTrace();
}


}
public void deleteEvent(int id) {


try {
    Connection con = DBConnection.getConnection();

    String query = "DELETE FROM events WHERE id=?";
    PreparedStatement ps = con.prepareStatement(query);

    ps.setInt(1, id);
    ps.executeUpdate();

} catch (Exception e) {
    e.printStackTrace();
}


}
public List<String[]> getEventStats() {


List<String[]> list = new ArrayList<>();

try {
    Connection con = DBConnection.getConnection();

    String query = "SELECT title, total_seats, available_seats FROM events";
    PreparedStatement ps = con.prepareStatement(query);

    ResultSet rs = ps.executeQuery();

    while (rs.next()) {

        String title = rs.getString("title");
        int total = rs.getInt("total_seats");
        int available = rs.getInt("available_seats");

        int booked = total - available;

        list.add(new String[]{
            title,
            String.valueOf(booked),
            String.valueOf(total)
        });
    }

} catch (Exception e) {
    e.printStackTrace();
}

return list;


}


}
