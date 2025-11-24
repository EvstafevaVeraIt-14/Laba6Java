package ru.evstafeva.main.testing;

import org.junit.Test;
import ru.evstafeva.main.annotations.Validate;

import static org.junit.Assert.*;

public class ValidateTest {

    // Тестовый класс с аннотацией @Validate
    @Validate({String.class, Integer.class, Double.class})
    static class TestClass {
        private String name;
        private int value;
    }

    // Тестовый класс с пустым массивом
    @Validate({})
    static class EmptyClass {
        private String field;
    }

    // Обработчик аннотации @Validate
    private Class<?>[] getValidationClasses(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(Validate.class)) {
            throw new IllegalArgumentException("Класс не аннотирован @Validate");
        }

        Validate annotation = clazz.getAnnotation(Validate.class);
        Class<?>[] classes = annotation.value();

        if (classes.length == 0) {
            throw new IllegalArgumentException("Массив классов для валидации пуст");
        }

        return classes;
    }

    @Test
    public void testValidateExtractsClassesCorrectly() {
        // Проверяем что классы корректно извлекаются
        Class<?>[] classes = getValidationClasses(TestClass.class);

        assertEquals("Должно быть 3 класса", 3, classes.length);
        assertEquals("Первый класс должен быть String", String.class, classes[0]);
        assertEquals("Второй класс должен быть Integer", Integer.class, classes[1]);
        assertEquals("Третий класс должен быть Double", Double.class, classes[2]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testValidateThrowsExceptionForEmptyArray() {
        // Проверяем что пустой массив вызывает исключение
        getValidationClasses(EmptyClass.class);
    }

    @Test
    public void testValidateReturnsCorrectClassNames() {
        Class<?>[] classes = getValidationClasses(TestClass.class);

        assertEquals("java.lang.String", classes[0].getName());
        assertEquals("java.lang.Integer", classes[1].getName());
        assertEquals("java.lang.Double", classes[2].getName());
    }
}
