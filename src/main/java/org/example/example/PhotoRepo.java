package org.example.example;

import java.time.LocalDate;
import java.util.*;


public class PhotoRepo {
    private final List<Photo> photos = new ArrayList<>();

    private final Map<String, Set<Photo>> tagIndex = new HashMap<>();
    private final Map<String, Set<Photo>> locationIndex = new HashMap<>();
    private final Map<LocalDate, Set<Photo>> dateIndex = new HashMap<>();

    public void uploadPhoto(Photo photo) {
        photos.add(photo);

        for (String tag : photo.tags) {
            tagIndex.computeIfAbsent(tag.toLowerCase(), k -> new HashSet<>()).add(photo);
        }

        locationIndex
                .computeIfAbsent(photo.location.toLowerCase(), k -> new HashSet<>())
                .add(photo);

        dateIndex
                .computeIfAbsent(photo.date, k -> new HashSet<>())
                .add(photo);
    }

    public Set<Photo> getByTag(String tag) {
        return tagIndex.getOrDefault(tag.toLowerCase(), Set.of());
    }

    public Set<Photo> getByLocation(String location) {
        return locationIndex.getOrDefault(location.toLowerCase(), Set.of());
    }

    public Set<Photo> getByDate(LocalDate date) {
        return dateIndex.getOrDefault(date, Set.of());
    }

    public Set<Photo> getAllPhotos() {
        return new HashSet<>(photos);
    }
}