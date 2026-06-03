package gpt.lesson.chatgptlesson.simulation;


import java.util.HashMap;
import java.util.Map;

public class SimpleHandlerMapping {
    private final Map<String, HandlerMethod> handlerMethods = new HashMap<>();

    public void register(String httpMethod, String urlPattern, HandlerMethod handlerMethod) {
        String key = httpMethod + " " + urlPattern;
        handlerMethods.put(key, handlerMethod);
    }

    public HandlerMethod getHandler(String httpMethod, String requestUri) {
        for (Map.Entry<String, HandlerMethod> entry : handlerMethods.entrySet()) {
            String key = entry.getKey();

            String[] parts = key.split(" ");
            String registeredHttpMethod = parts[0];
            String registeredUrlPattern = parts[1];

            if (!registeredHttpMethod.equals(httpMethod)) {
                continue;
            }

            if (match(registeredUrlPattern, requestUri)) {
                return entry.getValue();
            }
        }

        throw new IllegalArgumentException("매칭되는 Controller 메서드가 없습니다.");
    }

    private boolean match(String urlPattern, String requestUri) {
        String regex = urlPattern.replaceAll("\\{[^/]+}", "[^/]+");
        return requestUri.matches(regex);
    }
}
