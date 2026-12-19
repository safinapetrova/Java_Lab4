import java.util.ArrayList;
import java.util.List;

public class Student implements Comparables<Student> {
    private String name;
    private List<Integer> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public Student(String name, int... grades) {
        this.name = name;
        this.grades = new ArrayList<>();
        for (int grade : grades) {
            addGrade(grade);
        }
    }

    public String getName() { return name; }
    public List<Integer> getGrades() { return grades; }

    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        }
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (int grade : grades) sum += grade;
        return sum / grades.size();
    }

    @Override
    public int compare(Student other) {
        if (other == null) {
            throw new IllegalArgumentException("Нельзя сравнить с null");
        }
        double thisAvg = this.getAverage();
        double otherAvg = other.getAverage();
        if (thisAvg > otherAvg) return 1;
        if (thisAvg < otherAvg) return -1;
        return 0;
    }

    @Override
    public String toString() {
        return "Студент{имя='" + name + "', оценки=" + grades +
                ", средний балл=" + String.format("%.2f", getAverage()) + "}";
    }
}