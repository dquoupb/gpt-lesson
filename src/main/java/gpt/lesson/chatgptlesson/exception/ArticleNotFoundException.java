package gpt.lesson.chatgptlesson.exception;

/**
 * 게시글이 없을 때 사용하는 예외
 */
public class ArticleNotFoundException extends RuntimeException {

    private final Long articleId;

    public ArticleNotFoundException(Long articleId) {
        super("articleId=" + articleId);
        this.articleId = articleId;
    }

    public Long getArticleId() {
        return articleId;
    }
}
