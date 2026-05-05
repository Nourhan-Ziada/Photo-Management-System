package org.example.example;

import java.time.LocalDate;
import java.util.Set;

public class DateSpec implements SearchSpecification {

    private final LocalDate date;

    public DateSpec(LocalDate date) {
        this.date = date;
    }

    @Override
    public Set<Photo> apply(PhotoRepo Repo) {
        return Repo.getByDate(date);
    }
}
