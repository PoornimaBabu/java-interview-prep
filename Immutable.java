import java.util.ArrayList;
import java.util.List;

//Rules for immutability
//1. class must be final - so it cannot be inherited
//2. all the instance variables must be private and final
//3. No setter functions
//4. Can be initialized only through constructors
//5. Mutable objects like Date, Collection must be shared as a defensive copy

final class Luna {
    private final String name;
    private final int id;
    private final List<String> allowedTabs;

    public Luna(String name, int id, List<String> allowedTabs) {
        this.name = name;
        this.id = id;
        this.allowedTabs = new ArrayList<>(allowedTabs);
    }

    public String getName() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }

    public List<String> getAllowedTabs() {
        return new ArrayList<>(this.allowedTabs);
    }

}

public class Immutable {
    public static void main(String a[]) {
        List<String> tabs = new ArrayList<>();
        tabs.add("Dashboard");
        tabs.add("Settlement");
        Luna l1 = new Luna("Poorni", 100, tabs);
        tabs.add("Payments");
        System.out.println("Data - " + l1.getName() + " - " + l1.getId() + " - " + l1.getAllowedTabs());
    }
}
