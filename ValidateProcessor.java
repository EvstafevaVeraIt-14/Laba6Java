package ru.evstafeva.main.annotations;

/**
 * Обработчик аннотации {@link Validate}
 *
 * <p>Предоставляет методы для работы с аннотацией {@code @Validate}.</p>
 */
public class ValidateProcessor {

    /**
     * Получает классы из аннотации {@code @Validate}
     *
     * @param clazz класс для проверки
     * @return массив классов из аннотации
     * @throws IllegalArgumentException если класс не аннотирован или массив пуст
     */
    public static Class<?>[] getValidationClasses(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(Validate.class)) {
            throw new IllegalArgumentException("Класс " + clazz.getName() + " не аннотирован @Validate");
        }

        Validate annotation = clazz.getAnnotation(Validate.class);
        Class<?>[] classes = annotation.value();

        if (classes.length == 0) {
            throw new IllegalArgumentException("Массив классов для валидации в классе " +
                    clazz.getName() + " пуст");
        }

        return classes;
    }

    /**
     * Проверяет, соответствует ли объект типам из аннотации
     *
     * @param clazz аннотированный класс
     * @param obj объект для проверки
     * @return true если объект является экземпляром любого из классов аннотации
     */
    public static boolean isValidForValidation(Class<?> clazz, Object obj) {
        Class<?>[] allowedClasses = getValidationClasses(clazz);

        for (Class<?> allowedClass : allowedClasses) {
            if (allowedClass.isInstance(obj)) {
                return true;
            }
        }

        return false;
    }
}