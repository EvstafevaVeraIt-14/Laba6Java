package ru.evstafeva.main.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Маркерная аннотация для автоматического вызова методов.
 * <p>
 * Помеченные методы будут автоматически вызваны обработчиком
 * через Reflection API во время выполнения программы.
 */
@Target(ElementType.METHOD) // может применяться только к методам
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Invoke {
}

