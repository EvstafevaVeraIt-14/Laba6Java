package ru.evstafeva.main.testing;

import org.junit.Test;
import ru.evstafeva.main.annotations.ToStringProcessor;
import ru.evstafeva.main.lines.Line3;

import static org.junit.Assert.*;

/**
 * Тесты для проверки работы аннотации ToString
 *
 * <p>Проверяет корректность формирования строкового представления объектов.</p>
 *
 * <p>Тестируемые случаи:</p>
 * <ul>
 *   <li>Включение полей с {@code @ToString} или {@code @ToString(Mode.YES)}</li>
 *   <li>Исключение полей с {@code @ToString(Mode.NO)}</li>
 *   <li>Правильный формат вывода</li>
 *   <li>Поведение полей без аннотаций при аннотированном классе</li>
 * </ul>
 */
public class ToStringTest {

    /**
     * Тест: поля с аннотацией @ToString включаются в вывод
     *
     * <p>Проверяет, что поля x1, y1, x2 класса Line3 (с @ToString)
     * отображаются в строковом представлении.</p>
     */
    @Test
    public void testToStringIncludesYesFields() {
        // Arrange
        Line3 line = new Line3(1.0, 2.0, 3.0, 4.0);

        // Act
        String result = ToStringProcessor.toString(line);

        // Assert
        assertTrue("Поле x1 должно быть в выводе", result.contains("x1=1.0"));
        assertTrue("Поле y1 должно быть в выводе", result.contains("y1=2.0"));
        assertTrue("Поле x2 должно быть в выводе", result.contains("x2=3.0"));
    }

    /**
     * Тест: поля с аннотацией @ToString(Mode.NO) исключаются из вывода
     *
     * <p>Проверяет, что поле y2 класса Line3 (с @ToString(Mode.NO))
     * не отображается в строковом представлении.</p>
     */
    @Test
    public void testToStringExcludesNoFields() {
        Line3 line = new Line3(1.0, 2.0, 3.0, 4.0);

        String result = ToStringProcessor.toString(line);

        assertFalse("Поле y2 не должно быть в выводе", result.contains("y2"));
        assertFalse("Значение y2 не должно быть в выводе", result.contains("4.0"));

        // Проверяем количество полей
        String fieldsPart = result.substring(result.indexOf('{') + 1, result.length() - 1);
        int fieldCount = fieldsPart.isEmpty() ? 0 : fieldsPart.split(", ").length;
        assertEquals("Должно быть 3 поля", 3, fieldCount);
    }

    /**
     * Тест: проверка формата вывода
     *
     * <p>Проверяет, что строка имеет правильный формат:
     * начинается с имени класса и '{', заканчивается '}',
     * содержит '=' между именами полей и значениями.</p>
     */
    @Test
    public void testToStringFormat() {
        Line3 line = new Line3(1.5, 2.5, 3.5, 4.5);

        String result = ToStringProcessor.toString(line);

        assertTrue("Должен начинаться с 'Line3{'", result.startsWith("Line3{"));
        assertTrue("Должен заканчиваться '}'", result.endsWith("}"));
        assertTrue("Должен содержать знак '='", result.contains("="));
    }

    /**
     * Тест: поля без аннотаций при аннотированном классе
     *
     * <p>Проверяет, что при аннотации {@code @ToString} на классе,
     * поля без аннотаций также включаются в вывод.</p>
     */
    @Test
    public void testUnannotatedFieldsWhenClassIsAnnotated() {
        @ru.evstafeva.main.annotations.ToString
        class TestClass {
            @ru.evstafeva.main.annotations.ToString
            private String annotated = "yes";
            private String notAnnotated = "also yes";
        }

        TestClass obj = new TestClass();

        String result = ToStringProcessor.toString(obj);

        assertTrue("Поле с аннотацией должно быть в выводе", result.contains("annotated=yes"));
        assertTrue("Поле без аннотации должно быть в выводе", result.contains("notAnnotated=also yes"));
    }
}