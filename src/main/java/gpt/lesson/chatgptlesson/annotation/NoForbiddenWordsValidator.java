package gpt.lesson.chatgptlesson.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

// 이전에 만든 예시day20이랑 조금 달라졌음
// 직접 필드위에 금지어를 지정할 수 있도록 바뀌었음(ArticleCreateRequest 참고)
public class NoForbiddenWordsValidator
        implements ConstraintValidator<NoForbiddenWords, String> {

    private String[] forbiddenWords;

    @Override
    public void initialize(NoForbiddenWords constraintAnnotation) {
        this.forbiddenWords = constraintAnnotation.forbiddenWords();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }

        return Arrays.stream(forbiddenWords)
                .noneMatch(value::contains);
    }
}
