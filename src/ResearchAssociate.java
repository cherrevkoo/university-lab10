import java.util.*;
import java.time.LocalDate;

public class ResearchAssociate extends Employee {
    private final String fieldOfStudy;
    private final List<Institute> institutes;
    private final List<Participation> participations;

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, List<Institute> institutes) {
        super(ssNo, name, email);
        if (institutes.isEmpty()) throw new IllegalArgumentException("Нужна хотя бы одна кафедра");
        this.fieldOfStudy = fieldOfStudy; this.institutes = List.copyOf(institutes); this.participations = new ArrayList<>();
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }

    public void addParticipation(Project project, int hours) {
        if (participations.stream().anyMatch(p -> p.getProject() == project)) throw new IllegalArgumentException("Участие уже зарегистрировано");
        participations.add(new Participation(project, hours));
    }

    public List<Participation> getParticipations() {
        return List.copyOf(participations);
    }

    public String toString() {
        return super.toString() + " | область: " + fieldOfStudy + " | кафедры: " + institutes;
    }
}
