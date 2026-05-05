package org.example.example;

import java.util.Set;

public class SearchManager {
    private final PhotoRepo Repo;

    public SearchManager(PhotoRepo Repo) {
        this.Repo = Repo;
    }

    public Set<Photo> search(SearchSpecification spec) {
        return spec.apply(Repo);
    }
}
