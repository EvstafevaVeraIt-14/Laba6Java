package ru.evstafeva.main.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для указания областей класса, которые должны кешироваться.
 * Определяет массив строк, представляющих идентификаторы кешируемых данных.
 * <p>
 * Каждая строка может соответствовать имени поля, метода или логической
 * группе данных внутри класса.
 */
@Target(ElementType.TYPE) // целью может быть ТИП
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Cache {
    String[] value() default {};
}

