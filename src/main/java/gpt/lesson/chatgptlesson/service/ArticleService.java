package gpt.lesson.chatgptlesson.service;

import gpt.lesson.chatgptlesson.dto.ArticleCreateRequest;
import gpt.lesson.chatgptlesson.dto.ArticleResponse;
import gpt.lesson.chatgptlesson.exception.ArticleNotFoundException;
import gpt.lesson.chatgptlesson.exception.InvalidArticleTitleException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ArticleService {

    private final Map<Long, ArticleResponse> articles = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(2L);

    public ArticleService() {
        articles.put(1L, new ArticleResponse(1L, "첫 번째 제목", "첫 번째 내용", "글쓴이"));
        articles.put(2L, new ArticleResponse(2L, "두 번째 제목", "두 번째 내용", "글쓴이"));
    }

    public ArticleResponse getArticle(Long id) {
        ArticleResponse article = articles.get(id);

        if (article == null) {
            throw new ArticleNotFoundException(id);
        }

        return article;
    }

    // GlobalExceptionHandler에서 InvalidArticleTitleException를 탐
    // 근데 이거는 직접 contains로 금지어를 찾았음
    public ArticleResponse createArticle(ArticleCreateRequest request) {
        if (request.getTitle().contains("금지어")) {
            throw new InvalidArticleTitleException(request.getTitle());
        }

        Long id = sequence.incrementAndGet();

        ArticleResponse response = new ArticleResponse(
                id,
                request.getTitle(),
                request.getContent(),
                "글쓴이"
        );

        articles.put(id, response);

        return response;
    }

    // 요거는 어노테이션 valid 검사인데, 유효성겁사를 통과하지 못하면 이전에서 터지기때문에 서비스를 통과하지 못한다.
    public ArticleResponse createArticle2(ArticleCreateRequest request) {
        Long id = sequence.incrementAndGet();

        ArticleResponse response = new ArticleResponse(
                id,
                request.getTitle(),
                request.getContent(),
                "글쓴이"
        );

        articles.put(id, response);

        return response;
    }
}
