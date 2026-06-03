package gpt.lesson.chatgptlesson.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
        String errorCode,
        String message,
        String detail,
        LocalDateTime timestamp,
        String path
) {
}
