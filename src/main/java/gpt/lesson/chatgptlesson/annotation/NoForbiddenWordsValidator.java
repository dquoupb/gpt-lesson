package gpt.lesson.chatgptlesson.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

// <NoForbiddenWords, String> -> NoForbiddenWords 어노테이션이 붙은 String 값을 검증하는 validator
public class NoForbiddenWordsValidator implements ConstraintValidator<NoForbiddenWords, String> {

    private static final List<String> FORBIDDEN_WORDS = List.of("바보", "광고");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if(value == null){
            return true; // null일때 true로 한 이유는, 빈값일때 @NotBlank, NotNull 과 같은 어노테이션에서 검증하게 하기 위해서
        }

        // true면 검증 성공, false면 검증 실패
        return FORBIDDEN_WORDS.stream().noneMatch(value::contains);
    }
}
