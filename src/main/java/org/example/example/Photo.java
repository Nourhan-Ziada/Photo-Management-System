package org.example.example;

import java.time.LocalDate;
import java.util.Set;

public class Photo {
    String id;
    String name;
    LocalDate date;
    String location;
    Set<String> tags;

    public Photo(String id, String name, LocalDate date, String location, Set<String> tags) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.location = location;
        this.tags = tags;
    }

    @Override
    public String toString() {
        return name + " (" + location + ", " + date + ")";
    }
}