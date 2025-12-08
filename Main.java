package ru.evstafeva.main;

import ru.evstafeva.errors.Check;
import ru.evstafeva.main.annotations.*;
import ru.evstafeva.main.lines.*;

import java.util.Scanner;
import java.lang.reflect.Method;


public class Main {
    public static void main(String[] args) {
        int choice, choice1;
        double x1, y1, x2, y2;
        boolean subtask1, subtask2;
        Scanner scanner = new Scanner(System.in);
        Check check = new Check();
        while (true) {
            System.out.println("\nНомер задания:");
            System.out.println("1 - Аннотации");
            System.out.println("2 - Тестирование");
            System.out.println("0 - Выход");
            System.out.print("Ваш выбор: ");

            choice = check.checkAnInteger();
            switch (choice) {
                case 1: {
                    subtask1 = true;
                    while (subtask1) {
                        System.out.println("\nНомер подзадания:");
                        System.out.println("1 - @Invoke");
                        System.out.println("2 - @Default");
                        System.out.println("3 - @ToString");
                        System.out.println("4 - @Validate");
                        System.out.println("5 - @Two");
                        System.out.println("6 - @Cache");
                        System.out.println("0 - Выход");
                        System.out.print("Ваш выбор: ");
                        choice1 = check.checkAnInteger();
                        switch (choice1) {
                            case 1: {
                                System.out.println("\n@Invoke.\n" +
                                        "Разработайте аннотацию @Invoke, со следующими характеристиками:\n" +
                                        "• Целью может быть только МЕТОД\n" +
                                        "• Доступна во время исполнения программы\n" +
                                        "• Не имеет свойств\n" +
                                        "Создайте класс, содержащий несколько методов, и проаннотируйте хотя бы один из них\n" +
                                        "аннотацией @Invoke.\n" +
                                        "Реализуйте обработчик (через Reflection API), который находит методы, отмеченные\n" +
                                        "аннотацией @Invoke, и вызывает их автоматически.\n\n");

                                System.out.println("Введите координаты линии:");
                                System.out.print("x1: ");
                                x1 = check.checkDouble();
                                System.out.print("y1: ");
                                y1 = check.checkDouble();
                                System.out.print("x2: ");
                                x2 = check.checkDouble();
                                System.out.print("y2: ");
                                y2 = check.checkDouble();
                                Line1 line1 = new Line1(x1, y1, x2, y2);

                                line1.printCoordinates();

                                Method[] methods = line1.getClass().getMethods(); // получение всех методов класса Line
                                for (Method method : methods) {
                                    if (method.isAnnotationPresent(Invoke.class)) {
                                        try {
                                            Object result = method.invoke(line1);

                                            if (result != null) {
                                                method.getName();
                                            }

                                        } catch (Exception e) {
                                            System.out.println("Ошибка при вызове метода " + method.getName() + ": " + e.getCause().getMessage());
                                        }
                                    }
                                }
                                break;
                            }
                            case 2: {
                                System.out.println("\n@Default.\n" +
                                        "Разработайте аннотацию @Default, со следующими характеристиками:\n" +
                                        "• Целью может быть ТИП или ПОЛЕ\n" +
                                        "• Доступна во время исполнения программы\n" +
                                        "• Имеет обязательное свойство value типа Class\n" +
                                        "Проаннотируйте какой-либо класс данной аннотацией, указав тип по умолчанию.\n" +
                                        "Напишите обработчик, который выводит имя указанного класса по умолчанию.\n\n");

                                System.out.println("Введите координаты линии:");
                                System.out.print("x1: ");
                                x1 = check.checkDouble();
                                System.out.print("y1: ");
                                y1 = check.checkDouble();
                                System.out.print("x2: ");
                                x2 = check.checkDouble();
                                System.out.print("y2: ");
                                y2 = check.checkDouble();
                                Line2 line2 = new Line2(x1, y1, x2, y2);

                                line2.printCoordinates();

                                // Обработка аннотации на классе Line
                                if (Line2.class.isAnnotationPresent(Default.class)) {
                                    Default annotation = Line2.class.getAnnotation(Default.class);
                                    System.out.println("Класс Line по умолчанию: " + annotation.value().getName());
                                }

                                // Обработка аннотации на поле description
                                try {
                                    java.lang.reflect.Field field = Line2.class.getDeclaredField("description");
                                    if (field.isAnnotationPresent(Default.class)) {
                                        Default annotation = field.getAnnotation(Default.class);
                                        System.out.println("Поле description по умолчанию: " + annotation.value().getName());
                                    }
                                } catch (Exception e) {
                                    System.out.println("Ошибка: " + e.getMessage());
                                }
                                break;
                            }
                            case 3: {
                                System.out.println("\n@ToString.\n" +
                                        "Разработайте аннотацию @ToString, со следующими характеристиками:\n" +
                                        "• Целью может быть ТИП или ПОЛЕ\n" +
                                        "• Доступна во время исполнения программы\n" +
                                        "• Имеет необязательное свойство valuec двумя вариантами значений: YES или NO\n" +
                                        "• Значение свойства по умолчанию: YES\n" +
                                        "Проаннотируйте класс аннотацией @ToString, а одно из полей – с @ToString(Mode.NO).\n" +
                                        "Создайте метод, который формирует строковое представление объекта, учитывая только те поля,\n" +
                                        "где @ToString имеет значение YES.\n\n");

                                System.out.println("Введите координаты линии:");
                                System.out.print("x1: ");
                                x1 = check.checkDouble();
                                System.out.print("y1: ");
                                y1 = check.checkDouble();
                                System.out.print("x2: ");
                                x2 = check.checkDouble();
                                System.out.print("y2: ");
                                y2 = check.checkDouble();

                                Line3 line3 = new Line3(x1, y1, x2, y2);
                                StringBuilder sb = new StringBuilder(line3.getClass().getSimpleName() + "{");

                                for (java.lang.reflect.Field f : line3.getClass().getDeclaredFields()) {
                                    if (f.isAnnotationPresent(ToString.class) && f.getAnnotation(ToString.class).value() == Mode.YES) {
                                        f.setAccessible(true);
                                        try { sb.append(f.getName()).append("=").append(f.get(line3)).append(", "); } catch (Exception e) {}
                                    }
                                }

                                // Убираем последнюю запятую
                                if (sb.length() > line3.getClass().getSimpleName().length() + 1) {
                                    sb.setLength(sb.length() - 2);
                                }

                                System.out.println(sb.append("}"));
                                break;
                            }
                            case 4: {
                                System.out.println("\n@Validate.\n" +
                                        "Разработайте аннотацию @Validate, со следующими характеристиками:\n" +
                                        "• Целью может быть ТИП или АННОТАЦИЯ\n" +
                                        "• Доступна во время исполнения программы\n" +
                                        "• Имеет обязательное свойство value, типа Class[]\n" +
                                        "Проаннотируйте класс аннотацией @Validate, передав список типов для проверки.\n" +
                                        "Реализуйте обработчик, который выводит, какие классы указаны в аннотации.\n\n");
                                System.out.println("Введите координаты линии:");
                                System.out.print("x1: ");
                                x1 = check.checkDouble();
                                System.out.print("y1: ");
                                y1 = check.checkDouble();
                                System.out.print("x2: ");
                                x2 = check.checkDouble();
                                System.out.print("y2: ");
                                y2 = check.checkDouble();
                                Line4 line4 = new Line4(x1, y1, x2, y2);

                                line4.printCoordinates();
                                try {
                                    Class<?> lineClass = Class.forName("ru.evstafeva.main.lines.Line4");

                                    if (lineClass.isAnnotationPresent(Validate.class)) {
                                        Validate annotation = (Validate) lineClass.getAnnotation(Validate.class);
                                        Class<?>[] classes = annotation.value();

                                        System.out.println("Классы для проверки:");
                                        for (Class<?> clazz : classes) {
                                            System.out.println("  - " + clazz.getSimpleName());
                                        }
                                    } else {
                                        System.out.println("Аннотация @Validate не найдена на классе Line4");
                                    }
                                } catch (ClassNotFoundException e) {
                                    System.out.println("Класс Line4 не найден");
                                }
                                break;
                            }
                            case 5: {
                                System.out.println("\n@Two.\n" +
                                        "Разработайте аннотацию @Two, со следующими характеристиками:\n" +
                                        "• Целью может быть ТИП\n" +
                                        "• Доступна во время исполнения программы\n" +
                                        "• Имеет два обязательных свойства: first типа String и second типа int\n" +
                                        "Проаннотируйте какой-либо класс аннотацией @Two, передав строковое и числовое значения.\n" +
                                        "Реализуйте обработчик, который считывает и выводит значения этих свойств.\n\n");

                                System.out.println("Введите координаты линии:");
                                System.out.print("x1: ");
                                x1 = check.checkDouble();
                                System.out.print("y1: ");
                                y1 = check.checkDouble();
                                System.out.print("x2: ");
                                x2 = check.checkDouble();
                                System.out.print("y2: ");
                                y2 = check.checkDouble();

                                Line5 line5 = new Line5(x1, y1, x2, y2);
                                line5.printCoordinates();

                                if (Line5.class.isAnnotationPresent(Two.class)) {
                                    Two annotation = Line5.class.getAnnotation(Two.class);
                                    System.out.println("Объект класса: " + annotation.first());
                                    System.out.println("Количество объектов: " + annotation.second());
                                }

                                break;
                            }
                            case 6: {
                                System.out.println("\n@Cache.\n" +
                                        "Разработайте аннотацию @Cache, со следующими характеристиками:\n" +
                                        "• Целью может быть ТИП\n" +
                                        "• Доступна во время исполнения программы\n" +
                                        "• Имеет необязательное свойство value, типа String[]\n" +
                                        "• Значение свойства по умолчанию: пустой массив\n" +
                                        "Проаннотируйте класс аннотацией @Cache, указав несколько кешируемых областей.\n" +
                                        "Создайте обработчик, который выводит список всех кешируемых областей или сообщение, что\n" +
                                        "список пуст.\n\n");

                                System.out.println("Введите координаты линии:");
                                System.out.print("x1: ");
                                x1 = check.checkDouble();
                                System.out.print("y1: ");
                                y1 = check.checkDouble();
                                System.out.print("x2: ");
                                x2 = check.checkDouble();
                                System.out.print("y2: ");
                                y2 = check.checkDouble();

                                Line6 line6 = new Line6(x1, y1, x2, y2);
                                line6.printCoordinates();

                                if (Line6.class.isAnnotationPresent(Cache.class)) {
                                    Cache annotation = Line6.class.getAnnotation(Cache.class);
                                    String[] areas = annotation.value();

                                    System.out.println("Класс Line6 кеширует следующие данные:");
                                    if (areas.length == 0) {
                                        System.out.println("  Нет кешируемых областей");
                                    } else {
                                        for (String area : areas) {
                                            System.out.println("  - " + area);
                                        }
                                    }
                                }

                                break;
                            }
                            case 0: {
                                System.out.println("Выход из программы");
                                subtask1 = false;
                                break;
                            }
                            default:
                                System.out.println("Неверный выбор, попробуйте снова");
                        }
                    }

                    break;
                }
                case 2: {
                    subtask2 = true;
                    while (subtask2) {
                        System.out.println("\nНомер подзадания:");
                        System.out.println("1 - 1. ToString");
                        System.out.println("2 - 4. Validate");
                        System.out.print("Ваш выбор: ");
                        choice1 = check.checkAnInteger();
                        switch (choice1) {
                            case 1: {
                                System.out.println("\n------Запуск JUnit тестов ToString------\n");

                                org.junit.runner.JUnitCore junit = new org.junit.runner.JUnitCore();
                                org.junit.runner.Result result = junit.run(ru.evstafeva.main.testing.ToStringTest.class);

                                System.out.println("------Результаты тестов------");
                                System.out.println("Всего тестов: " + result.getRunCount());
                                System.out.println("Провалено: " + result.getFailureCount());
                                System.out.println("Время тестирования: " + result.getRunTime() + "ms");

                                if (result.wasSuccessful()) {
                                    System.out.println("Все тесты пройдены!");
                                    System.out.println("*Поля с @ToString(Mode.YES) или без аннотации отображаются");
                                    System.out.println("*Поля с @ToString(Mode.NO) не попадают в вывод");
                                } else {
                                    System.out.println("*Проваленные тесты:");
                                    for (org.junit.runner.notification.Failure failure : result.getFailures()) {
                                        System.out.println("  - " + failure.getDescription().getMethodName() +
                                                ": " + failure.getMessage());
                                    }
                                }
                                break;
                            }
                            case 2: {
                                System.out.println("\n------Запуск JUnit тестов Validate------\n");

                                org.junit.runner.JUnitCore junit = new org.junit.runner.JUnitCore();
                                org.junit.runner.Result result = junit.run(ru.evstafeva.main.testing.ValidateTest.class);

                                System.out.println("------Результаты тестов------");
                                System.out.println("Всего тестов: " + result.getRunCount());
                                System.out.println("Провалено: " + result.getFailureCount());
                                System.out.println("Время тестирования: " + result.getRunTime() + "ms");

                                if (result.wasSuccessful()) {
                                    System.out.println("Все тесты пройдены успешно!");
                                    System.out.println("*Аннотация @Validate корректно извлекает классы");
                                    System.out.println("*Пустой массив вызывает исключение");
                                    System.out.println("*Реальный класс Line4 правильно аннотирован");
                                } else {
                                    System.out.println("*Проваленные тесты:");
                                    for (org.junit.runner.notification.Failure failure : result.getFailures()) {
                                        System.out.println("  - " + failure.getDescription().getMethodName() +
                                                ": " + failure.getMessage());
                                    }
                                }
                                break;
                            }
                            case 0: {
                                System.out.println("Выход из программы");
                                subtask2 = false;
                                break;
                            }
                            default:
                                System.out.println("Неверный выбор, попробуйте снова");
                        }
                    }
                    break;
                }
                case 0: {
                    System.out.println("Выход из программы");
                    return;
                }
                default:
                    System.out.println("Неверный выбор, попробуйте снова");
            }
        }
    }
}