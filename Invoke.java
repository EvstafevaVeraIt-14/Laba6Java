package ru.evstafeva.main;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD) // может применяться только к методам
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Invoke {
}

