package ru.evstafeva.main.testing;

import org.junit.Test;
import ru.evstafeva.main.annotations.Validate;

import static org.junit.Assert.*;

/**
 * Тесты для проверки работы аннотации Validate
 *
 * <p>Проверяет корректность извлечения классов из аннотации {@code @Validate}.</p>
 *
 * <p>Тестируемые случаи:</p>
 * <ul>
 *   <li>Извлечение классов из аннотированного класса</li>
 *   <li>Обработка пустого массива классов</li>
 *   <li>Обработка класса без аннотации</li>
 *   <li>Проверка реального класса Line4</li>
 * </ul>
 */
public class ValidateTest {

    /**
     * Извлекает классы из аннотации {@code @Validate}
     *
     * @param clazz класс для проверки
     * @return массив классов из аннотации
     * @throws IllegalArgumentException если класс не аннотирован или массив пуст
     */
    private static Class<?>[] getValidationClasses(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(Validate.class)) {
            throw new IllegalArgumentException("Класс не аннотирован @Validate");
        }

        Validate annotation = clazz.getAnnotation(Validate.class);
        Class<?>[] classes = annotation.value();

        if (classes.length == 0) {
            throw new IllegalArgumentException("Массив классов пуст");
        }

        return classes;
    }

    /** Тестовый класс с аннотацией {@code @Validate} */
    @Validate({String.class, Integer.class, Double.class})
    public static class TestClassValid {}

    /** Тестовый класс с пустым массивом классов */
    @Validate({})
    public static class TestClassEmpty {}

    /** Тестовый класс без аннотации */
    public static class TestClassNoAnnotation {}

    /**
     * Тест: корректное извлечение классов из аннотации
     *
     * <p>Проверяет, что классы извлекаются в правильном порядке и количестве.</p>
     */
    @Test
    public void testValidateExtractsClassesCorrectly() {
        // Проверяем извлечение классов
        Class<?>[] classes = getValidationClasses(TestClassValid.class);

        // Должно быть 3 класса
        assertEquals(3, classes.length);

        // Проверяем порядок классов
        assertEquals(String.class, classes[0]);
        assertEquals(Integer.class, classes[1]);
        assertEquals(Double.class, classes[2]);
    }

    /**
     * Тест: пустой массив классов вызывает исключение
     *
     * <p>Проверяет, что аннотация с пустым массивом вызывает {@code IllegalArgumentException}.</p>
     */
    @Test(expected = IllegalArgumentException.class)
    public void testValidateThrowsExceptionForEmptyArray() {
        getValidationClasses(TestClassEmpty.class);
    }

    /**
     * Тест: класс без аннотации вызывает исключение
     *
     * <p>Проверяет, что попытка извлечь классы из неаннотированного класса
     * вызывает {@code IllegalArgumentException}.</p>
     */
    @Test(expected = IllegalArgumentException.class)
    public void testValidateThrowsExceptionForNoAnnotation() {
        getValidationClasses(TestClassNoAnnotation.class);
    }

    /**
     * Тест: проверка реального класса Line4
     *
     * <p>Проверяет, что класс {@code Line4} правильно аннотирован
     * и содержит ожидаемые классы.</p>
     */
    @Test
    public void testValidateRealClassLine4() {
        // Проверяем реальный класс Line4
        Class<?> line4Class = ru.evstafeva.main.lines.Line4.class;

        // Line4 должен иметь аннотацию
        assertTrue(line4Class.isAnnotationPresent(Validate.class));

        // Получаем классы из аннотации
        Validate annotation = line4Class.getAnnotation(Validate.class);
        Class<?>[] classes = annotation.value();

        // Проверяем количество и порядок
        assertEquals(3, classes.length);
        assertEquals(Double.class, classes[0]);
        assertEquals(String.class, classes[1]);
        assertEquals(Integer.class, classes[2]);
    }

    /**
     * Тест: проверка полных имен классов
     *
     * <p>Проверяет, что извлекаются полные имена классов.</p>
     */
    @Test
    public void testValidateClassNames() {
        // Проверяем полные имена классов
        Class<?>[] classes = getValidationClasses(TestClassValid.class);

        assertEquals("java.lang.String", classes[0].getName());
        assertEquals("java.lang.Integer", classes[1].getName());
        assertEquals("java.lang.Double", classes[2].getName());
    }

    /**
     * Тест: доступность аннотации во время выполнения
     *
     * <p>Проверяет, что аннотация {@code @Validate} доступна через рефлексию
     * и содержит непустой массив классов.</p>
     */
    @Test
    public void testValidateAnnotationRetention() {
        // Проверяем, что аннотация доступна во время выполнения
        Validate annotation = TestClassValid.class.getAnnotation(Validate.class);

        // Аннотация должна существовать
        assertNotNull(annotation);

        // Массив классов не должен быть пустым
        assertTrue(annotation.value().length > 0);
    }
}