package gpt.lesson.chatgptlesson.dto;

/**
 * 의문: Article이 있는데 ArticleResponse는 왜 또만들까?
 * Article: 내부 도메인 객체
 * ArticleResponse: 클라이언트에게 응답으로 보여줄 객체
 * 즉, 내부에서 쓰는 객체와 외부로 내보내는 객체를 분리하는 연습!!
 */
public class ArticleResponse {
    private Long id;
    private String title;
    private String content;
    private String writer;

    public ArticleResponse(Long id, String title, String content, String writer) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.writer = writer;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getWriter() {
        return writer;
    }

    @Override
    public String toString() {
        return "ArticleResponse{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", writer='" + writer + '\'' +
                '}';
    }
}
