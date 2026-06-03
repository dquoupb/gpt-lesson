package gpt.lesson.chatgptlesson.controller;

import gpt.lesson.chatgptlesson.dto.ArticleCreateRequest;
import gpt.lesson.chatgptlesson.dto.ArticleResponse;
import gpt.lesson.chatgptlesson.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 내부 흐름
 * 1. 요청이 내장 톰캣으로 들어옴
 * 2. 톰캣이 요청을 DispatcherServlet으로 넘김
 * 3. DispatcherServlet이 HandlerMapping에게 물어봄
 *    "GET /api/articles 처리할 Controller 있어?"
 * 4. HandlerMapping이 ArticleController.findAll()을 찾음
 * 5. DispatcherServlet이 HandlerAdapter에게 실행을 맡김
 * 6. HandlerAdapter가 ArticleController.findAll() 호출
 * 7. Controller가 ArticleService.findAll() 호출
 * 8. Service가 ArticleRepository.findAll() 호출
 * 9. Repository가 Article 목록 반환
 * 10. Service가 Article을 ArticleResponse로 변환
 * 11. Controller가 List<ArticleResponse> 반환
 * 12. HttpMessageConverter가 Java 객체를 JSON으로 변환
 * 13. 클라이언트에게 JSON 응답 반환
 */
@RestController
@RequestMapping("/api")
public class ArticleController {
    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/articles")
    public List<ArticleResponse> findAll() {
        System.out.println("ArticleController#findAll 호출");
        return articleService.findAll();
    }

    @GetMapping("/article/{id}")
    public ArticleResponse findById(Long id) {
        System.out.println("ArticleController#findById 호출");
        return articleService.findById(id);
    }

    @PostMapping("/article")
    public String createArticle(
            @Valid @RequestBody ArticleCreateRequest request
    ) {
        System.out.println(request.getContent());
        return "게시글 등록 성공";
    }
}
