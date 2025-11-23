package ru.evstafeva.main;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE}) // целью может быть ТИП или АННОТАЦИЯ
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Validate {
    Class<?>[] value();
}
