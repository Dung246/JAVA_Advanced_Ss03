package bt;

import java.util.List;

record ArticleB6(String titleB6, List<String> tagListB6) {}

public class B6 {
    public static void main(String[] args) {
        List<ArticleB6> articleCollectionB6 = List.of(
                new ArticleB6("Java Post", List.of("java", "backend")),
                new ArticleB6("Python Post", List.of("python", "data"))
        );

        List<String> flattenedTagsB6 = articleCollectionB6.stream()
                .flatMap(a6 -> a6.tagListB6().stream()).toList();
        System.out.println(flattenedTagsB6);
    }
}