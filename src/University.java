import java.util.*;
import java.time.LocalDate;

public class University {
    private final List<Faculty> faculties;
    private final List<Employee> employees;
    private final List<Project> projects;

    public University(List<Faculty> faculties, List<Employee> employees, List<Project> projects) {
        if (faculties.isEmpty()) throw new IllegalArgumentException("Нет факультетов");
        if (employees.stream().map(Employee::getSsNo).distinct().count() != employees.size()) throw new IllegalArgumentException("Повтор социального кода");
        if (faculties.stream().map(Faculty::getDean).distinct().count() != faculties.size()) throw new IllegalArgumentException("Один декан на несколько факультетов");
        Set<Institute> known = new HashSet<>();
        for (Faculty f : faculties) {
            if (!employees.contains(f.getDean())) throw new IllegalArgumentException("Декан не сотрудник университета");
            for (Institute i : f.getInstitutes()) if (!known.add(i)) throw new IllegalArgumentException("Кафедра уже принадлежит факультету");
        }
        Map<Integer, Course> courseIds = new HashMap<>();
        for (Employee e : employees) {
            if (e instanceof ResearchAssociate r && !known.containsAll(r.getInstitutes())) throw new IllegalArgumentException("Неизвестная кафедра");
            if (e instanceof Lecturer l) for (Course c : l.getCourses()) {
                Course previous = courseIds.putIfAbsent(c.getId(), c);
                if (previous != null && previous != c) throw new IllegalArgumentException("Повтор ID курса");
            }
        }
        this.faculties = List.copyOf(faculties); this.employees = List.copyOf(employees); this.projects = List.copyOf(projects);
    }

    public int getNumberOfEmployees() {
        return employees.size();
    }

    public List<Faculty> getFaculties() {
        return faculties;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void registerParticipation(int ssNo, int projectNumber, int hours) {
        if (projectNumber < 1 || projectNumber > projects.size()) throw new IllegalArgumentException("Проект не найден");
        for (Employee e : employees) {
            if (e.getSsNo() == ssNo && e instanceof ResearchAssociate r) {
                r.addParticipation(projects.get(projectNumber - 1), hours); return;
            }
        }
        throw new IllegalArgumentException("Научный сотрудник не найден");
    }
}
