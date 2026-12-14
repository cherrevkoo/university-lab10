import java.util.*;
import java.time.LocalDate;

public class Institute {
    private final String name;
    private final String address;

    public Institute(String name, String address) {
        this.name = name; this.address = address;
    }

    public String toString() {
        return name + " (" + address + ")";
    }
}
