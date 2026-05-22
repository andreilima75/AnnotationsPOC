package org.example;


import java.lang.reflect.Method;

public class Main {
    static void main() {
        UserService userService = new UserService();

        processAnnotations(userService);
    }

    public static void processAnnotations(Object obj) {
        Class<?> clazz = obj.getClass();

        if (clazz.isAnnotationPresent(LogExecution.class)) {
            LogExecution ann = clazz.getAnnotation(LogExecution.class);
            System.out.println("Class annotation: " + ann.value());
        }

        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(LogExecution.class)) {
                LogExecution ann = method.getAnnotation(LogExecution.class);

                System.out.println("Method: " + method.getName());
                System.out.println("Message: " + ann.value());
                System.out.println("Log params: " + ann.logParams());
                System.out.println("Log result: " + ann.logResult());
            }
        }
    }
}
