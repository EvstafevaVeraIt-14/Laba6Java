package ru.evstafeva.main.testing;

import org.junit.Test;
import ru.evstafeva.main.annotations.Mode;
import ru.evstafeva.main.annotations.ToString;
import ru.evstafeva.main.lines.Line3;

import static org.junit.Assert.*;

import java.lang.reflect.Field;

public class ToStringTest {

    @Test
    public void testToStringIncludesYesFields() throws Exception {
        Line3 line = new Line3(1.0, 2.0, 3.0, 4.0);

        // Копируем код из вашего Main
        String result = line.getClass().getSimpleName() + "{";
        Field[] fields = line.getClass().getDeclaredFields();
        String delimiter = "";

        for (Field field : fields) {
            if (field.isAnnotationPresent(ToString.class)) {
                ToString annotation = field.getAnnotation(ToString.class);
                if (annotation.value() == Mode.YES) {
                    field.setAccessible(true);
                    result += delimiter + field.getName() + "=" + field.get(line);
                    delimiter = ", ";
                }
            }
        }

        result += "}";

        // Проверяем
        assertTrue("Должно содержать x1", result.contains("x1=1.0"));
        assertTrue("Должно содержать y1", result.contains("y1=2.0"));
        assertTrue("Должно содержать x2", result.contains("x2=3.0"));
    }

    @Test
    public void testToStringExcludesNoFields() throws Exception {
        Line3 line = new Line3(1.0, 2.0, 3.0, 4.0);

        // Тот же код
        String result = line.getClass().getSimpleName() + "{";
        Field[] fields = line.getClass().getDeclaredFields();
        String delimiter = "";

        for (Field field : fields) {
            if (field.isAnnotationPresent(ToString.class)) {
                ToString annotation = field.getAnnotation(ToString.class);
                if (annotation.value() == Mode.YES) {
                    field.setAccessible(true);
                    result += delimiter + field.getName() + "=" + field.get(line);
                    delimiter = ", ";
                }
            }
        }

        result += "}";

        // Проверяем что поля NO нет
        assertFalse("Не должно содержать y2", result.contains("y2=4.0"));
    }
}