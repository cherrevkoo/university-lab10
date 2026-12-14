import java.util.*;
import java.time.LocalDate;

public class Project {
    private final String name;
    private final LocalDate start;
    private final LocalDate end;

    public Project(String name, LocalDate start, LocalDate end) {
        if (end.isBefore(start)) throw new IllegalArgumentException("Неверные даты");
        this.name = name; this.start = start; this.end = end;
    }

    public String toString() {
        return name + " (" + start + " — " + end + ")";
    }
}
