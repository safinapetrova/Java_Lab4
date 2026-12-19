public class Box<T> {
    private T value;

    public Box() {
        this.value = null;
    }

    public void put(T value) {
        if (this.value != null) {
            throw new IllegalStateException("Коробка уже заполнена");
        }
        this.value = value;
    }

    public T get() {
        if (this.value == null) {
            throw new IllegalStateException("Коробка пуста");
        }
        T temp = value;
        value = null;
        return temp;
    }

    public boolean isFilled() {
        return value != null;
    }

    @Override
    public String toString() {
        if (value == null) return "Коробка пуста";
        return "Коробка: " + value;
    }
}