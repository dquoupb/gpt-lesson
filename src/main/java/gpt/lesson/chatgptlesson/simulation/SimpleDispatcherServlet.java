package gpt.lesson.chatgptlesson.simulation;

import java.lang.reflect.Method;

/**
 * 메서드 요청(Get /api/articles)이 들어왔을때 (=serviec 메서드 호출)
 * handlerMapping으로 해당 http method와 uri이 매핑되어있는지 조회함
 * 찾으면 결과반환(요청)
 */
class SimpleDispatcherServlet {

    private final SimpleHandlerMapping handlerMapping;

    public SimpleDispatcherServlet(SimpleHandlerMapping handlerMapping) {
        this.handlerMapping = handlerMapping;
    }

    public void service(String httpMethod, String requestUri) throws Exception {
        System.out.println("요청 수신: " + httpMethod + " " + requestUri);

        HandlerMethod handlerMethod = handlerMapping.getHandler(httpMethod, requestUri);

        Object controller = handlerMethod.getController();
        Method method = handlerMethod.getMethod();

        System.out.println("찾은 Controller: " + controller.getClass().getSimpleName());
        System.out.println("찾은 Method: " + method.getName());

        Object result;

        if (method.getParameterCount() == 0) {
            result = method.invoke(controller);
        } else if (method.getParameterCount() == 1) {
            Long id = extractLastPathAsLong(requestUri);
            result = method.invoke(controller, id);
        } else {
            throw new IllegalStateException("현재 시뮬레이션은 파라미터 0개 또는 1개 메서드만 지원합니다.");
        }

        System.out.println("Controller 반환값: " + result);
    }

    private Long extractLastPathAsLong(String requestUri) {
        String[] parts = requestUri.split("/");
        String lastPath = parts[parts.length - 1];

        return Long.valueOf(lastPath);
    }
}
