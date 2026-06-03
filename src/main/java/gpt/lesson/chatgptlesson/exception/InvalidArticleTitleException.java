package gpt.lesson.chatgptlesson.exception;

/**
 * 게시글 규칙이 맞지 않았을 때 발생하는 예외
 */
public class InvalidArticleTitleException extends RuntimeException {

  public InvalidArticleTitleException(String title) {
    super("title=" + title);
  }
}
