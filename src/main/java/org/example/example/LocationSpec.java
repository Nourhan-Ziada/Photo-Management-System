package org.example.example;

import java.util.Set;

public class LocationSpec implements SearchSpecification {

    private final String location;

    public LocationSpec(String location) {
        this.location = location;
    }

    @Override
    public Set<Photo> apply(PhotoRepo Repo) {
        return Repo.getByLocation(location);
    }
}
