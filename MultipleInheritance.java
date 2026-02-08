interface Call {
    void makeCall();
    void answerCall();
}

interface Games {
    void play();
}

interface Phone extends Call, Games {
    void work();
}

class PhoneOS implements Phone {
    String OS;

    public PhoneOS(String OS) {
        this.OS = OS;
    }

    public void makeCall() {

    }

    public void answerCall() {

    }

    public void play() {

    }

    public void work() {
        System.out.println(OS + " is booting....");
    }
}

public class MultipleInheritance {
    public static void main(String a[]) {
        PhoneOS android = new PhoneOS("Android");
        PhoneOS apple = new PhoneOS("Apple");
        android.work();
        apple.work();
    }
}
