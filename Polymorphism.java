class User {
    String name;
    boolean isAuthorised;

    public User(String name) {
        this.name = name;
        isAuthorised = false;
    }

    public void displayDetails() {
        System.out.println("User is " + name + " and authorization is " + isAuthorised);
    }
}

class UserValidate extends User {
    boolean validate;

    public UserValidate(String name) {
        super(name); //Invoke parent constructor
        validate = true;
    }

    //Method overriding
    public void displayDetails() {
        if(validate) isAuthorised = true;
        System.out.println("User is " + name + " and authorization is " + isAuthorised);
    }
}

public class Polymorphism {
    public static void main(String a[]) {
        User u = new User("Poornima");
        UserValidate user = new UserValidate("Sundal");
        u.displayDetails();
        user.displayDetails();
    }
}
