package ru.evstafeva.main;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE) // целью может быть ТИП
@Retention(RetentionPolicy.RUNTIME) // доступна во время исполнения программы
public @interface Two {
    String first();
    int second();
}
