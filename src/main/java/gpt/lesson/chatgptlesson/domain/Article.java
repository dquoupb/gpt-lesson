package gpt.lesson.chatgptlesson.domain;

/**
 * 게시글 데이터 자체를 표현하는 객체
 */
public class Article {
    private Long id;
    private String title;
    private String content;
    private String writer;

    public Article(Long id, String title, String content, String writer) {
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
}
