import java.util.*;
import java.time.LocalDate;

public class Faculty {
    private final String name;
    private final Employee dean;
    private final List<Institute> institutes;

    public Faculty(String name, Employee dean, List<Institute> institutes) {
        if (institutes.isEmpty()) throw new IllegalArgumentException("Нужна хотя бы одна кафедра");
        this.name = name; this.dean = Objects.requireNonNull(dean); this.institutes = List.copyOf(institutes);
    }

    public Employee getDean() {
        return dean;
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }

    public String toString() {
        return name + " | декан: " + dean.getName() + " | кафедры: " + institutes;
    }
}
