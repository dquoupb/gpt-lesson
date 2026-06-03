package gpt.lesson.chatgptlesson.service;

import gpt.lesson.chatgptlesson.domain.Article;
import gpt.lesson.chatgptlesson.dto.ArticleResponse;
import gpt.lesson.chatgptlesson.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<ArticleResponse> findAll() {
        List<Article> articles = articleRepository.findAll();

        return articles.stream()
                .map(article -> new ArticleResponse(
                        article.getId(),
                        article.getTitle(),
                        article.getContent(),
                        article.getWriter()
                ))
                .toList();
    }

    public ArticleResponse findById(Long id) {
        System.out.println("ArticleService#findById 호출");

        Article article = articleRepository.findById(id);

        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getWriter()
        );
    }
}
