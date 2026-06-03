package gpt.lesson.chatgptlesson.dto;

import gpt.lesson.chatgptlesson.annotation.NoForbiddenWords;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ArticleCreateRequest {

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 100, message = "제목은 100자 이하로 입력해야 합니다.")
    @NoForbiddenWords(message = "제목에 금지어가 포함되어 있습니다.")
    private String title;

    @NotBlank(message = "내용은 필수입니다.")
    @Size(max = 5000, message = "내용은 5000자 이하로 입력해야 합니다.")
    @NoForbiddenWords(forbiddenWords = {"금지어", "욕설", "비속어"}, message = "내용에 금지어가 포함되어 있습니다.")
    private String content;

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
