package ru.evstafeva.errors;

import java.util.Scanner;

/**
 * Класс для проверки пользовательского ввода на корректность.
 * <p>
 * Предоставляет методы для проверки различных типов данных, вводимых пользователем
 * через консоль. Все методы включают обработку ошибок и повторный запрос ввода
 * при некорректных данных.
 * </p>
 *
 * @author Evstafeva
 */
public class Check {
    Scanner keyboard = new Scanner(System.in);

    /**
     * Проверяет и возвращает целое число, введенное пользователем.
     * <p>
     * Метод продолжает запрашивать ввод до тех пор, пока пользователь не введет
     * корректное целое число. Игнорирует ведущие и завершающие пробелы.
     * </p>
     */
    public int checkAnInteger() { //проверка на целое число
        int number;
        String line;
        while (true) {
            line = keyboard.next().trim();
            try {
                number = Integer.parseInt(line);
                break;
            } catch (NumberFormatException e) {
                System.out.print("Недопустимое значение. Введите целое число: ");
            }
        }
        return number;
    }

    /**
     * Проверяет и возвращает строку, содержащую только буквы.
     * <p>
     * Метод проверяет, что введенная строка состоит только из буквенных символов
     * (без цифр, пробелов и специальных символов). Запрос повторяется до тех пор,
     * пока не будет введена валидная строка.
     */
    public String checkString() { //проверка на строку без цифр
        String line;
        boolean valid;
        while (true) {
            line = keyboard.next().trim();
            valid = true;
            for (int i = 0; i < line.length(); i++ ){
                char character = line.charAt(i);
                if (!Character.isLetter(character)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return line;
            } else {
                System.out.print("Недопустимое значение. Введите строку: ");
            }
        }
    }

    /**
     * Проверяет и возвращает число с плавающей точкой типа double.
     * <p>
     * Метод продолжает запрашивать ввод до тех пор, пока пользователь не введет
     * корректное число типа double. Поддерживает как целые числа, так и числа
     * с дробной частью.
     * </p>
     */
    public double checkDouble() { //проверка на число double
        double number;
        String line;
        while (true) {
            line = keyboard.next().trim();
            try {
                number = Double.parseDouble(line);
                break;
            } catch (NumberFormatException e) {
                System.out.print("Недопустимое значение. Введите число: ");
            }
        }
        return number;
    }

}
