package org.example.example;

import java.util.*;

public class OrSpec implements SearchSpecification {
    private final List<SearchSpecification> specs;

    public OrSpec(List<SearchSpecification> specs) {
        this.specs = specs;
    }

    public Set<Photo> apply(PhotoRepo Repo) {
        return specs.stream()
                .map(spec -> spec.apply(Repo))
                .reduce((a, b) -> {
                    Set<Photo> res = new HashSet<>(a);
                    res.addAll(b);
                    return res;
                })
                .orElse(Set.of());
    }
}
