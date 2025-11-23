package ru.evstafeva.main;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.FIELD}) // применяется на классы/интерфейсы и поля
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface ToString {
    Mode value() default Mode.YES;
}
