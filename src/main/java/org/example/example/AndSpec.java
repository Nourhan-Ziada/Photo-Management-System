package org.example.example;

import java.util.*;

public class AndSpec implements SearchSpecification {
    private final List<SearchSpecification> specs;

    public AndSpec(List<SearchSpecification> specs) {
        this.specs = specs;
    }

    public Set<Photo> apply(PhotoRepo Repo) {
        return specs.stream()
                .map(spec -> spec.apply(Repo))
                .reduce((a, b) -> {
                    Set<Photo> res = new HashSet<>(a);
                    res.retainAll(b);
                    return res;
                })
                .orElse(Set.of());
    }
}
