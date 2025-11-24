package ru.evstafeva.main.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для управления формированием строкового представления объектов.
 * <p>
 * Определяет, какие поля должны включаться в результат метода toString().
 * <p>
 * При применении к классу помечает все поля по умолчанию.
 * При применении к полю управляет конкретным полем.
 */
@Target({ElementType.TYPE, ElementType.FIELD}) // применяется на классы/интерфейсы и поля
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface ToString {
    Mode value() default Mode.YES;
}
