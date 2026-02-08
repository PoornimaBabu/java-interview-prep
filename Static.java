class User {

    String name;
    int userId;
    static String email;

    //static block will be called before constructor and can be used for initialization.
    //Order of calling - static, instance, constructor
    static {
        System.out.println("Static block called!");
    }
    //Constructor will be called every time object is created which means "new" keyword.
    public User() {
        System.out.println("Constructor called");
    }

    public User(String name, int userId) {
        System.out.println("Parameterized constructor!");
        this.name = name;
        this.userId = userId;
        // this.email = email; 
    }

    void displayData() {
        //Can access all instance and static variables inside the outer class
        System.out.println("Display data - " + this.name + " - " + this.userId + " - " + email);
    }

    //static methods cannot be overridden and use compile time binding unlike instance methods which are runtime
    static void getEmail() {
        System.out.println("Email is - " + email); // can access only static variables
    }

    static {
        System.out.println("Static block 2 called!");
    }

    //Instance block will be called every time object is created before constructor
    {
        System.out.println("Instance block");
    }

    static class User2 {
        public User2() {
            System.out.println("Constructor for User 2");
            //Cannot access instance variable other than static inside static class
            System.out.println(email);
        }

        void print() {
            System.out.println("Some random data");
        }
    }
}

public class Static {
    public static void main(String args[]) {
        User user = new User();
        User user1 = new User("Poorni", 21000);
        User.email = "poorni@gmail.com";
        User.getEmail();
        user.displayData();
        User.User2 innerClass = new User.User2();
        innerClass.print();
        System.out.println(user.name + " - " + user.userId + " - " + user.email);
        System.out.println(user1.name + " - " + user1.userId + " - " + user1.email);
    }
}
