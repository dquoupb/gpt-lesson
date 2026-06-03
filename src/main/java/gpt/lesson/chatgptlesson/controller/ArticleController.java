package gpt.lesson.chatgptlesson.controller;

import gpt.lesson.chatgptlesson.dto.ArticleCreateRequest;
import gpt.lesson.chatgptlesson.dto.ArticleResponse;
import gpt.lesson.chatgptlesson.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Global Exception Handler 예제
 *
 * 수행 순서
 * Client
 *  → Controller
 *  → Service
 *  → 예외 발생
 *  → GlobalExceptionHandler
 *  → ErrorResponse 생성
 *  → HTTP Response 반환
 *
 *
 *  다시 정리
 * 1. Client가 GET /api/articles/999 요청
 * 2. ArticleController.getArticle(999) 실행
 * 3. ArticleService.getArticle(999) 실행
 * 4. 게시글 없음
 * 5. throw new ArticleNotFoundException(999)
 * 6. Controller로 예외 전파
 * 7. GlobalExceptionHandler가 ArticleNotFoundException 처리
 * 8. ErrorResponse 생성
 * 9. HTTP 404 + JSON 응답 반환
 */
@RestController
@RequestMapping("/api")
public class ArticleController {
    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/article/{id}")
    public ArticleResponse getArticle(@PathVariable Long id) {
        return articleService.getArticle(id);
    }

    // 직접 금기어 확인해서 예외 발생시킬 때
    @PostMapping("/article")
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleResponse createArticle(
            @RequestBody ArticleCreateRequest request
    ) {
        return articleService.createArticle(request);
    }

    // @Valid 어노테이션을 타서 예외가 발생했을 때
    @PostMapping("/article2")
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleResponse createArticle2(
            @Valid @RequestBody ArticleCreateRequest request
    ) {
        return articleService.createArticle2(request);
    }
}
