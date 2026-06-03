package gpt.lesson.chatgptlesson.simulation;

import java.lang.reflect.Method;

public class HandlerMethod {
    private Object controller;
    private Method method;

    public HandlerMethod(Object controller, Method method) {
        this.controller = controller;
        this.method = method;
    }

    public Object getController() {
        return controller;
    }

    public Method getMethod() {
        return method;
    }
}
