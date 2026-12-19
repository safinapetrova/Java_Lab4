import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    // ==================== ВВОД ====================

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Ошибка! Число должно быть от " + min + " до " + max + ".");
        }
    }

    private static int readCount(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) return value;
            System.out.println("Ошибка! Количество не может быть отрицательным.");
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите число.");
            }
        }
    }

    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Ошибка! Строка не может быть пустой.");
        }
    }

    private static List<String> readStringList(String prompt) {
        int count = readCount(prompt + " (количество): ");
        List<String> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(readString("  Строка " + (i + 1) + ": "));
        }
        return list;
    }

    private static List<Integer> readIntList(String prompt) {
        int count = readCount(prompt + " (количество): ");
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(readInt("  Число " + (i + 1) + ": "));
        }
        return list;
    }

    private static List<int[]> readIntArrayList(String prompt) {
        int count = readCount(prompt + " (количество массивов): ");
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int size = readInt("  Размер массива " + (i + 1) + ": ", 1, Integer.MAX_VALUE);
            int[] arr = new int[size];
            for (int j = 0; j < size; j++) {
                arr[j] = readInt("    Элемент " + (j + 1) + ": ");
            }
            list.add(arr);
        }
        return list;
    }

    private static List<List<Integer>> readIntListList(String prompt) {
        int count = readCount(prompt + " (количество подсписков): ");
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(readIntList("  Подсписок " + (i + 1)));
        }
        return list;
    }

    // ==================== СТУДЕНТЫ ====================

    private static Student inputStudent(String label) {
        System.out.println("--- Ввод студента " + label + " ---");
        String name = readString("Имя: ");
        int n = readInt("Количество оценок: ", 1, Integer.MAX_VALUE);

        Student student = new Student(name);
        for (int i = 0; i < n; i++) {
            int grade = readInt("Оценка " + (i + 1) + " (от 2 до 5): ", 2, 5);
            student.addGrade(grade);
        }
        return student;
    }

    private static void printStudentResult(Student a, Student b, int res) {
        if (res > 0)      System.out.println(a.getName() + " имеет средний балл выше.");
        else if (res < 0) System.out.println(b.getName() + " имеет средний балл выше.");
        else              System.out.println("Средние баллы одинаковы.");
    }

    // ==================== ЗАДАНИЕ 1.3 ====================

    private static <T extends Comparables<T>> int compare(T a, T b) {
        return a.compare(b);
    }

    private static void task1_3() {
        System.out.println("\n===== Задание 1.3 - Сравнимое =====");
        System.out.println("Демонстрация обобщённого интерфейса Comparables<T>.\n");

        Student demo1 = new Student("Алиса", 5, 5, 5);
        Student demo2 = new Student("Борис", 4, 4, 4);

        System.out.println("Студент 1: " + demo1);
        System.out.println("Студент 2: " + demo2);

        int res = compare(demo1, demo2);
        System.out.println("Результат compare(demo1, demo2): " + res);
        printStudentResult(demo1, demo2, res);
    }

    // ==================== ЗАДАНИЕ 1.4 ====================

    private static void task1_4() {
        System.out.println("\n===== Задание 1.4 - Сравнимый студент =====");
        System.out.println("Ввод двух студентов с клавиатуры и их сравнение.\n");

        Student s1 = inputStudent("1");
        Student s2 = inputStudent("2");

        System.out.println("\nСтудент 1: " + s1);
        System.out.println("Студент 2: " + s2);

        int res = s1.compare(s2);
        printStudentResult(s1, s2, res);
    }

    // ==================== ЗАДАНИЕ 2.3 ====================

    private static void putOrigin(Box<? super Point3D> box) {
        if (box.isFilled()) {
            throw new IllegalStateException("Коробка уже заполнена!");
        }

        System.out.println("Введите координаты трёхмерной точки:");
        double x = readDouble("X: ");
        double y = readDouble("Y: ");
        double z = readDouble("Z: ");

        Point3D p = new Point3D(x, y, z);
        box.put(p);
        System.out.println("В коробку помещена точка: " + p);
    }

    private static void task2_3() {
        System.out.println("\n===== Задание 2.3 - Начало отсчёта =====");

        System.out.println("--- Коробка с параметризацией Box<Point3D> ---");
        Box<Point3D> box1 = new Box<>();
        putOrigin(box1);
        System.out.println("Первая коробка: " + box1);
        System.out.println("Извлекаем: " + box1.get());

        System.out.println("\n--- Коробка с параметризацией Box<Object> ---");
        Box<Object> box2 = new Box<>();
        putOrigin(box2);
        System.out.println("Вторая коробка: " + box2);
        System.out.println("Извлекаем: " + box2.get());
    }

    // ==================== ЗАДАНИЕ 3.1 ====================

    private static void task3_1() {
        System.out.println("\n===== Задание 3.1 (Функция) =====");

        List<String> strings = readStringList("Список строк");
        List<Integer> lengths = ListUtils.applyToList(strings, s -> s.length());
        System.out.println("Строки: " + strings + " -> длины: " + lengths);

        List<Integer> nums = readIntList("Список целых чисел");
        List<Integer> abs = ListUtils.applyToList(nums, x -> Math.abs(x));
        System.out.println("Числа: " + nums + " -> модули: " + abs);

        List<int[]> arrays = readIntArrayList("Список массивов целых чисел");
        List<Integer> maxs = ListUtils.applyToList(arrays, a -> {
            if (a.length == 0) return 0;
            int m = a[0];
            for (int v : a) if (v > m) m = v;
            return m;
        });
        System.out.println("Максимумы массивов: " + maxs);
    }

    // ==================== ЗАДАНИЕ 3.2 ====================

    private static void task3_2() {
        System.out.println("\n===== Задание 3.2 (Фильтр) =====");

        List<String> strings = readStringList("Список строк");
        List<String> longStrings = ListUtils.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки >= 3 символов: " + longStrings);

        List<Integer> nums = readIntList("Список целых чисел");
        List<Integer> positive = ListUtils.filter(nums, x -> x > 0);
        System.out.println("Положительные: " + positive);

        List<int[]> arrays = readIntArrayList("Список массивов целых чисел");
        List<int[]> noPositive = ListUtils.filter(arrays, a -> {
            for (int v : a) if (v > 0) return false;
            return true;
        });
        System.out.println("Массивы без положительных:");
        for (int[] a : noPositive) System.out.println("  " + Arrays.toString(a));
    }

    // ==================== ЗАДАНИЕ 3.3 ====================

    private static void task3_3() {
        System.out.println("\n===== Задание 3.3 (Сокращение) =====");

        List<String> strings = readStringList("Список строк");
        String concat = ListUtils.reduce(strings, "", (acc, s) -> acc + s);
        System.out.println("Конкатенация: " + concat);

        List<Integer> nums = readIntList("Список целых чисел");
        int sum = ListUtils.reduce(nums, 0, Integer::sum);
        System.out.println("Сумма: " + sum);

        List<List<Integer>> lists = readIntListList("Список списков целых чисел");
        List<Integer> sizes = ListUtils.applyToList(lists, l -> l.size());
        int total = ListUtils.reduce(sizes, 0, Integer::sum);
        System.out.println("Длины подсписков: " + sizes);
        System.out.println("Общее количество элементов: " + total);

        List<Integer> empty = new ArrayList<>();
        int safeSum = ListUtils.reduce(empty, 0, Integer::sum);
        System.out.println("Сумма пустого списка (без null и ошибок): " + safeSum);
    }

    // ==================== ЗАДАНИЕ 3.4 ====================

    private static void task3_4() {
        System.out.println("\n===== Задание 3.4 (Коллекционирование) =====");

        List<Integer> nums = readIntList("Список целых чисел");
        List<List<Integer>> partitioned = ListUtils.collect(nums,
                () -> { List<List<Integer>> l = new ArrayList<>();
                    l.add(new ArrayList<>()); l.add(new ArrayList<>()); return l; },
                (lists, n) -> {
                    if (n >= 0) lists.get(0).add(n);
                    else lists.get(1).add(n);
                });
        System.out.println("Положительные: " + partitioned.get(0));
        System.out.println("Отрицательные: " + partitioned.get(1));

        List<String> strings = readStringList("Список строк");
        Map<Integer, List<String>> byLength = ListUtils.collect(strings,
                HashMap::new,
                (map, s) -> map.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s));
        System.out.println("Группировка по длине: " + byLength);

        List<String> strings2 = readStringList("Список строк");
        Set<String> unique = ListUtils.collect(strings2,
                HashSet::new,
                (set, s) -> set.add(s));
        System.out.println("Уникальные строки: " + unique);
    }

    // ==================== МЕНЮ ====================

    public static void main(String[] args) {
        int choice;

        while (true) {
            System.out.println("\n--- Меню лабораторной работы №4 (вариант 9) ---");
            System.out.println("1. Задание 1.3 - Сравнимое (интерфейс)");
            System.out.println("2. Задание 1.4 - Сравнимый студент");
            System.out.println("3. Задание 2.3 - Начало отсчёта");
            System.out.println("4. Задание 3.1 - Функция");
            System.out.println("5. Задание 3.2 - Фильтр");
            System.out.println("6. Задание 3.3 - Сокращение");
            System.out.println("7. Задание 3.4 - Коллекционирование");
            System.out.println("0. Выход");
            choice = readInt("Выберите задание: ");

            switch (choice) {
                case 1: task1_3(); break;
                case 2: task1_4(); break;
                case 3: task2_3(); break;
                case 4: task3_1(); break;
                case 5: task3_2(); break;
                case 6: task3_3(); break;
                case 7: task3_4(); break;
                case 0:
                    System.out.println("Выход из программы.");
                    return;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }
}