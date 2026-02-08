//Encapsulation - binding data to method, so that it is accessed only through the methods of the class, keeping it private. 
// The access modifier must be private for those data.

class User {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }
}

public class Encapsulation {
    public static void main(String args[]) {
        User user1 = new User();
        User user2 = new User();
        user1.setName("Poornima");
        user1.setAge(30);
        user2.setName("Saranya");
        user2.setAge(32);
        System.out.println("User details 1 " + user1.getName() + " " + user1.getAge());
        System.out.println("User details 2 " + user2.getName() + " " + user2.getAge());
    }
}