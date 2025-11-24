package ru.evstafeva.main.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для указания типа по умолчанию.
 * <p>
 * При применении к классу определяет тип по умолчанию для всего класса.
 * При применении к полю определяет тип по умолчанию для конкретного поля.
 */
@Target({ElementType.TYPE, ElementType.FIELD}) // применяется на классы/интерфейсы и поля
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Default {
    Class<?> value(); //
}

