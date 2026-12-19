import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ListUtils {
    private String info;

    public ListUtils() {
        this.info = "Обобщённые методы для работы со списками";
    }

    public ListUtils(String info) {
        this.info = info;
    }

    // 3.1 Функция (преобразование каждого элемента)
    public static <T, R> List<R> applyToList(List<T> list, Function<T, R> function) {
        List<R> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    // 3.2 Фильтр (оставляет элементы, прошедшие проверку)
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // 3.3 Сокращение — вариант из задания (List<T>, reducer) -> T
    // Бросает исключение на пустом списке
    public static <T> T reduce(List<T> list, BinaryOperator<T> operator) {
        if (list == null) throw new IllegalArgumentException("Список не может быть null");
        if (operator == null) throw new IllegalArgumentException("Оператор не может быть null");
        if (list.isEmpty()) throw new IllegalArgumentException("Нельзя свести пустой список без начального значения");
        T result = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            result = operator.apply(result, list.get(i));
        }
        return result;
    }

    // 3.3 Сокращение — расширенный вариант с identity (безопасен для пустого списка)
    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> operator) {
        if (list == null) throw new IllegalArgumentException("Список не может быть null");
        if (operator == null) throw new IllegalArgumentException("Оператор не может быть null");
        T result = identity;
        for (T item : list) {
            result = operator.apply(result, item);
        }
        return result;
    }

    // 3.4 Коллекционирование (сборка в любую структуру P)
    public static <T, P> P collect(List<T> list, Supplier<P> factory, BiConsumer<P, T> accumulator) {
        P result = factory.get();
        for (T item : list) {
            accumulator.accept(result, item);
        }
        return result;
    }

    @Override
    public String toString() {
        return "ListUtils{" + info + "}";
    }
}