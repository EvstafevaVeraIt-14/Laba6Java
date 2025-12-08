package ru.evstafeva.main.annotations;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Обработчик аннотации {@link ToString}
 *
 * <p>Формирует строковое представление объектов на основе аннотаций.</p>
 */
public class ToStringProcessor {

    /**
     * Формирует строку на основе аннотаций @ToString
     *
     * @param obj объект для преобразования
     * @return строковое представление или "null" если obj == null
     */
    public static String toString(Object obj) {
        if (obj == null) {
            return "null";
        }

        Class<?> clazz = obj.getClass();
        List<String> fieldValues = new ArrayList<>();

        // Проверяем аннотацию на классе
        boolean classHasAnnotation = clazz.isAnnotationPresent(ToString.class);
        Mode defaultMode = classHasAnnotation ?
                clazz.getAnnotation(ToString.class).value() : Mode.YES;

        // Обрабатываем все поля класса
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true); // разрешаем доступ к приватным полям

            Mode fieldMode = defaultMode;

            // Если у поля есть своя аннотация @ToString, используем её
            if (field.isAnnotationPresent(ToString.class)) {
                fieldMode = field.getAnnotation(ToString.class).value();
            }

            // Добавляем поле в результат, если его режим не NO
            if (fieldMode != Mode.NO) {
                try {
                    Object value = field.get(obj); // получаем значение поля
                    fieldValues.add(field.getName() + "=" + value);
                } catch (IllegalAccessException e) {
                    fieldValues.add(field.getName() + "=ERROR");
                }
            }
        }

        // Формируем итоговую строку
        return clazz.getSimpleName() + "{" + String.join(", ", fieldValues) + "}";
    }
}