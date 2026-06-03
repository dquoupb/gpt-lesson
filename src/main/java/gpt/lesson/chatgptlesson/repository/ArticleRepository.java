package gpt.lesson.chatgptlesson.repository;

import gpt.lesson.chatgptlesson.domain.Article;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArticleRepository {
    public List<Article> findAll() {
        return List.of(
                new Article(1L, "첫 번째 게시글", "MVC 요청 흐름 학습","writer01"),
                new Article(2L, "두 번째 게시글", "DispatcherServlet 이해", "writer02")
        );
    }

    public Article findById(Long id) {
        System.out.println("ArticleRepository#findById 호출");

        return findAll().stream()
                .filter(article -> article.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다. id = " + id));
    }
}
