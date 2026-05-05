package org.example.example;

import java.util.Set;

public class TagSpec implements SearchSpecification {
    private final String tag;

    public TagSpec(String tag) {
        this.tag = tag.toLowerCase();
    }

    @Override
    public Set<Photo> apply(PhotoRepo Repo) {
        return Repo.getByTag(tag);
    }
}
