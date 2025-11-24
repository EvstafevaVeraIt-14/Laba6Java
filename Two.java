package ru.evstafeva.main.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация с двумя обязательными свойствами разных типов.
 * <p>
 * Предназначена для передачи пары значений: строкового и числового.
 * <p>
 * Может использоваться для конфигурации классов, передачи метаданных
 * или параметров инициализации.
 */
@Target(ElementType.TYPE) // целью может быть ТИП
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Two {
    String first();
    int second();
}
