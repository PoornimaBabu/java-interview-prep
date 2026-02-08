import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

//ArrayList is backed by Dynamic Array. Has continuous memory and can be accessed through index. Better for frequent reading.
//LinkedList is backed by Doubly LinkedList. Has value, next and prev pointers. Used for frequent deletion and insertion.


public class ArrayLinkedList {
    public static void main(String a[]) {
        List<String> users = new ArrayList<>();
        List<String> names = new LinkedList<>();

        users.add("Poorni");
        users.add("Saran");
        users.add("Sri");

        names.add("Prasath");
        names.add("Praveen");
        names.add("Sundal");

        names.addFirst("Coco");
        users.addLast("Happy");
        users.addFirst("Test");

        for(String user : users) {
            System.out.println("User name - " + user);
        }

        for(String name : names) {
            System.out.println("Name - " + name);
        }

        System.out.println(users.get(2));
        // users.clear();
        // users.removeAll(users);
        System.out.println("Users" + users);
    }
}
