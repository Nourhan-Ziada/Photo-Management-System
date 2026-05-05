package org.example.example;

import java.util.Set;

public interface SearchSpecification {
    Set<Photo> apply(PhotoRepo Repo);
}
