package gpt.lesson.chatgptlesson.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NoForbiddenWordsValidator.class) // 이 어노테이션이 붙은 곳은 NoForbiddenWordsValidator가 검사한다.
@Target({ElementType.FIELD}) // 어디에 어노테이션을 붙일 수 있는지 정하는 것. 필드에 붙이겠다.
@Retention(RetentionPolicy.RUNTIME) // 정보를 언제까지 유지할지 정하는 것. 실행중에 필요하니까 런타임으로 지정.
public @interface NoForbiddenWords {
    String message() default "금지어가 포함되어있습니다."; // 검증실패시 메시지

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    String[] forbiddenWords() default {};
}

