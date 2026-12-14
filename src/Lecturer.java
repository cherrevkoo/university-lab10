import java.util.*;
import java.time.LocalDate;

public class Lecturer extends ResearchAssociate {
    private final List<Course> courses;

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy, List<Institute> institutes, List<Course> courses) {
        super(ssNo, name, email, fieldOfStudy, institutes);
        if (courses.isEmpty()) throw new IllegalArgumentException("Нужен хотя бы один курс");
        this.courses = List.copyOf(courses);
    }

    public List<Course> getCourses() {
        return courses;
    }
}
