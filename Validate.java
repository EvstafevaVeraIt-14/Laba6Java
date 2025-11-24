package ru.evstafeva.main.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для указания типов данных, которые должны проверяться
 * при валидации класса. Определяет массив классов, используемых
 * системами валидации для проверки корректности данных.
 * <p>
 * Может применяться как к классам, так и к другим аннотациям.
 */
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE}) // целью может быть ТИП или АННОТАЦИЯ
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Validate {
    Class<?>[] value();
}
