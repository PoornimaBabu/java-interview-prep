//Multi-level Inheritance. Classes don't allow multiple inheritance because it introduces ambiguity.
//Consider we have extended two child classes in a parent class, and both child have the same method test() and test(), now the parent
//wont know which method to consider.
//Since interfaces only provide signature we can provide the implementation in the parent class and avoid ambiguity.

class Viewer {
    public void readUserDetails() {
        System.out.println("View Access");
    }
}

class Editor extends Viewer {
    public void editUserDetails() {
        System.out.println("View and Edit Access");
    }
}

class Admin extends Editor {
    public void allAccess() {
        System.out.println("Admin have all access including view and edit");
    }
}


public class Inheritance {
    public static void main(String a[]) {
        Admin admin = new Admin();
        admin.readUserDetails();
        admin.editUserDetails();
        admin.allAccess();
    }
}
