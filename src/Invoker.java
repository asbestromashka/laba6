import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Invoker {

    public static void invokeAnnotatedMethods(Object target) throws Exception {
        Class<?> clazz = target.getClass();
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            if (!method.isAnnotationPresent(Repeat.class)) {
                continue;
            }

            int modifiers = method.getModifiers();
            // Проверяем, что метод защищённый (protected) или закрытый (private)
            if (Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers)) {
                Repeat repeat = method.getAnnotation(Repeat.class);
                int times = repeat.times();

                // Разрешаем доступ к приватным и защищённым методам
                method.setAccessible(true);

                // Подбираем аргументы в зависимости от параметров метода
                Object[] args = getDefaultArguments(method.getParameterTypes());

                for (int i = 0; i < times; i++) {
                    method.invoke(target, args);
                }
            }
        }
    }

    // Вспомогательный метод для подстановки значений аргументов
    private static Object[] getDefaultArguments(Class<?>[] parameterTypes) {
        Object[] args = new Object[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> type = parameterTypes[i];
            if (type == String.class) {
                args[i] = "Тестовая строка";
            } else if (type == int.class || type == Integer.class) {
                args[i] = 19;
            } else if (type == double.class || type == Double.class) {
                args[i] = 3.14;
            } else if (type == boolean.class || type == Boolean.class) {
                args[i] = true;
            } else {
                args[i] = null;
            }
        }
        return args;
    }
}
