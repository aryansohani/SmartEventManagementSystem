package com.aryan.Model;

public class Event {


private int id;
private String title;
private String description;
private String eventDate;
private String location;
private String image;
private int totalSeats;
private int availableSeats;

// Default Constructor
public Event() {
}

// Parameterized Constructor
public Event(int id, String title, String description, String eventDate,
             String location, String image, int totalSeats, int availableSeats) {

    this.id = id;
    this.title = title;
    this.description = description;
    this.eventDate = eventDate;
    this.location = location;
    this.image = image;
    this.totalSeats = totalSeats;
    this.availableSeats = availableSeats;
}

// Getters and Setters

public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public String getEventDate() {
    return eventDate;
}

public void setEventDate(String eventDate) {
    this.eventDate = eventDate;
}

public String getLocation() {
    return location;
}

public void setLocation(String location) {
    this.location = location;
}

public String getImage() {
    return image;
}

public void setImage(String image) {
    this.image = image;
}

public int getTotalSeats() {
    return totalSeats;
}

public void setTotalSeats(int totalSeats) {
    this.totalSeats = totalSeats;
}

public int getAvailableSeats() {
    return availableSeats;
}

public void setAvailableSeats(int availableSeats) {
    this.availableSeats = availableSeats;
}


}
