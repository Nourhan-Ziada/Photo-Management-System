package org.example.example;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        PhotoRepo Repo = new PhotoRepo();
        SearchManager engine = new SearchManager(Repo);

        // Upload some Egyptian photos
        Repo.uploadPhoto(new Photo("1", "pyramids.jpg", LocalDate.of(2023, 3, 10),
                "Giza", Set.of("pyramids", "history", "egypt", "tourism")));

        Repo.uploadPhoto(new Photo("2", "nile.jpg", LocalDate.of(2023, 4, 22),
                "Cairo", Set.of("nile", "river", "sunset", "egypt")));

        Repo.uploadPhoto(new Photo("3", "mosque.jpg", LocalDate.of(2023, 4, 22),
                "Cairo", Set.of("mosque", "islamic", "architecture", "egypt")));

        Repo.uploadPhoto(new Photo("4", "museum.jpg", LocalDate.of(2023, 5, 15),
                "Cairo", Set.of("museum", "antiquities", "egypt", "pharaohs")));

        // =========================
        // 1. Search by single tag
        // =========================
        System.out.println("Photos with tag 'egypt':");

        Set<Photo> result1 = engine.search(
                new TagSpec("egypt")
        );

        result1.forEach(System.out::println);

        // =========================
        // 2. Search by date
        // =========================
        System.out.println("\nPhotos taken on 2023-04-22:");

        Set<Photo> result2 = engine.search(
                new DateSpec(LocalDate.of(2023, 4, 22))
        );

        result2.forEach(System.out::println);

        // =========================
        // 3. Search by location
        // =========================
        System.out.println("\nPhotos taken in Cairo:");

        Set<Photo> result3 = engine.search(
                new LocationSpec("Cairo")
        );

        result3.forEach(System.out::println);

        // =========================
        // 4. AND query (multiple filters)
        // =========================
        System.out.println("\nPhotos in Cairo tagged with 'egypt':");

        Set<Photo> result4 = engine.search(
                new AndSpec(List.of(
                        new LocationSpec("Cairo"),
                        new TagSpec("egypt")
                ))
        );

        result4.forEach(System.out::println);

        // =========================
        // 5. OR query (flexible search)
        // =========================
        System.out.println("\nPhotos with tag 'museum' OR 'sunset':");

        Set<Photo> result5 = engine.search(
                new OrSpec(List.of(
                        new TagSpec("museum"),
                        new TagSpec("sunset")
                ))
        );

        result5.forEach(System.out::println);
    }
}