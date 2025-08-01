package ru.bi.kovaleva.task01;

import java.util.List;
import java.util.Map;

public class Task01 {

    public static void main(String[] args) {
        List<Map<String, String>> employees = List.of(
                Map.of("Имя", "Максим", "Возраст", "32", "Должность", "Middle java dev", "Зарплата", "$ 1200"),
                Map.of("Имя", "Иван", "Возраст", "25", "Должность", "Junior java dev", "Зарплата", "50000 ₽"),
                Map.of("Имя", "Мария", "Возраст", "35", "Должность", "Senior java automation QA", "Зарплата", "160000 ₽"),
                Map.of("Имя", "Петр", "Возраст", "28", "Должность", "Dev-ops", "Зарплата", "$ 1700"),
                Map.of("Имя", "Анна", "Возраст", "31", "Должность", "Middle functional tester", "Зарплата", "€ 1100"),
                Map.of("Имя", "Кирилл", "Возраст", "36", "Должность", "Senior java dev", "Зарплата", "€ 2500"),
                Map.of("Имя", "Дмитрий", "Возраст", "22", "Должность", "Junior java automation QA", "Зарплата", "45000 ₽")
        );

        double averageAge = employees.stream()
                .mapToInt(e -> Integer.parseInt(e.get("Возраст")))
                .average()
                .orElse(0);

        List<String> younger = employees.stream()
                .filter(e -> Integer.parseInt(e.get("Возраст")) < 30)
                .map(e -> e.get("Имя"))
                .toList();

        List<String> salaryRub = employees.stream()
                .filter(e -> e.get("Зарплата").contains("₽"))
                .map(e -> e.get("Имя"))
                .toList();

        System.out.println("Средний возраст всех сотрудников: " + (int) Math.round(averageAge));
        System.out.println("Имена сотрудников младше 30: " + String.join(", ", younger));
        System.out.println("Имена сотрудников с зарплатой в рублях: " + String.join(", ", salaryRub));
    }
}
