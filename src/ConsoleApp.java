import java.util.*;
import java.time.LocalDate;

public class ConsoleApp {
    private final University university;
    private final Scanner input;

    public ConsoleApp(University university, Scanner input) {
        this.university = university; this.input = input;
    }

    public void run() {
        System.out.println("Университетская информационная система");
        while (input.hasNextLine()) {
            System.out.println("\n1 Структура | 2 Сотрудники | 3 Проекты | 4 Курсы | 5 Участие в проекте | 0 Выход");
            String command = input.nextLine();
            switch (command) {
                case "1" -> showStructure();
                case "2" -> showEmployees();
                case "3" -> showProjects();
                case "4" -> showCourses();
                case "5" -> registerParticipation();
                case "0" -> { return; }
                default -> System.out.println("Неизвестная команда");
            }
        }
    }

    private void showStructure() {
        university.getFaculties().forEach(System.out::println);
    }

    private void showEmployees() {
        System.out.println("Всего сотрудников: " + university.getNumberOfEmployees());
        university.getEmployees().forEach(System.out::println);
    }

    private void showProjects() {
        List<Project> projects = university.getProjects();
        for (int i = 0; i < projects.size(); i++) System.out.println((i + 1) + ". " + projects.get(i));
        for (Employee e : university.getEmployees()) if (e instanceof ResearchAssociate r) for (Participation p : r.getParticipations()) System.out.println(r.getName() + " → " + p);
    }

    private void showCourses() {
        for (Employee e : university.getEmployees()) if (e instanceof Lecturer l) for (Course c : l.getCourses()) System.out.println(c + " | преподаватель: " + l.getName());
    }

    public void registerParticipation() {
        System.out.println("Введите социальный код, номер проекта и часы через пробел:");
        if (!input.hasNextLine()) return;
        try {
            String[] values = input.nextLine().trim().split("\\s+");
            if (values.length != 3) throw new IllegalArgumentException("Нужно три числа");
            university.registerParticipation(Integer.parseInt(values[0]), Integer.parseInt(values[1]), Integer.parseInt(values[2]));
            System.out.println("Участие зарегистрировано");
        } catch (IllegalArgumentException ex) { System.out.println("Ошибка: " + ex.getMessage()); }
    }

    public static void main(String[] args) {
        Institute i = new Institute("Информационные системы", "Учебный корпус 1");
        Course c = new Course(101, "UML-моделирование", 4);
        Lecturer l = new Lecturer(1001, "Иван Петров", "petrov@example.org", "Моделирование", List.of(i), List.of(c));
        ResearchAssociate r = new ResearchAssociate(1002, "Анна Смирнова", "smirnova@example.org", "Анализ данных", List.of(i));
        AdministrativeEmployee a = new AdministrativeEmployee(1003, "Олег Иванов", "ivanov@example.org");
        Faculty f = new Faculty("Факультет компьютерных наук", l, List.of(i));
        Project p = new Project("Цифровой университет", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 5, 31));
        University u = new University(List.of(f), List.of(l, r, a), List.of(p));
        new ConsoleApp(u, new Scanner(System.in)).run();
    }
}
