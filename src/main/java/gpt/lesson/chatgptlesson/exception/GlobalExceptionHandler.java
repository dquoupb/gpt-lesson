package gpt.lesson.chatgptlesson.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * 커스텀 예외가 발생하면
 * 커스텀한 ErrorResponse로 메시지 형태를 만들어 응답을 내보낸다.
 *
 * @RestControllerAdvice는
 * 모든 @RestController에서 발생한 예외를 공통으로 처리하는 클래스
 * GlobalExceptionHandler는 Controller 또는 그 하위 호출 과정에서 예외가 밖으로 던져졌을 때, Spring MVC가 그 예외를 가로채서 적절한 @ExceptionHandler 메서드로 연결해주는 구조입니다.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ArticleNotFoundException이 발생하면 이 메서드가 처리한다.
    @ExceptionHandler(ArticleNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleArticleNotFoundException(
            ArticleNotFoundException e,
            HttpServletRequest request
    ) {
        ErrorResponse response = new ErrorResponse(
                "ARTICLE_NOT_FOUND",
                "게시글을 찾을 수 없습니다.",
                e.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(InvalidArticleTitleException.class)
    public ResponseEntity<ErrorResponse> handleInvalidArticleTitleException(
            InvalidArticleTitleException e,
            HttpServletRequest request
    ) {
        ErrorResponse response = new ErrorResponse(
                "INVALID_ARTICLE_TITLE",
                "사용할 수 없는 게시글 제목입니다.",
                e.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException e,
            HttpServletRequest request
    ) {
        String detail = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponse response = new ErrorResponse(
                "VALIDATION_ERROR",
                "요청값이 올바르지 않습니다.",
                detail,
                LocalDateTime.now(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    // 예상치 못한 예외처리
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception e,
            HttpServletRequest request
    ) {
        ErrorResponse response = new ErrorResponse(
                "INTERNAL_SERVER_ERROR",
                "서버 내부 오류가 발생했습니다.",
                "관리자에게 문의하세요.",
                LocalDateTime.now(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}
