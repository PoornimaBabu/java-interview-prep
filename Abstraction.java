//Abstraction Example

//All the methods inside interface by default are public and abstract - which means we need to provide them with implementation. 
//And cannot be instantiated like class. See the example below where you try to instantiate the interface but will throw error because we need to provide 
//the implementation for all the methods.
interface CalculatorInterface {
    //Interfaces cannot have instance variable declared. They are implicitly public, static and final(constants) by default.
    double CALC_VERSION = 1.0;

    public int add(int a, int b);
    public int subtract(int a, int b);
    public double multiply(int a, int b);
    public float divide(int a, int b);

    //INTERFACES CANNOT HAVE IMPLEMENTATION INSIDE THEM, WILL THROW ERROR!!
    // public void displayVersion() {
    //     System.out.println(CALC_VERSION);
    // }
}

abstract class ScientificAbstractClass {
    //For a method to be abstract the class MUST BE abstract!
    //Abstract classes can have instance variables.
    //We cannot instantiate abstract classes directly.
    //To instantiate the variable we need concrete subclass. Refer ScientificCalculator for example.
    double VERSION = 1.0;
    String calcName;
    public abstract double pow2(int a);

    //An abstract class can have implementation
    public void displayVersion() {
        System.out.println("Version is - " + VERSION);
    }
}

//Named concrete subclass
class ScientificCalculator extends ScientificAbstractClass {
    public double pow2(int a) {
        return a * a;
    }
}

class Calculator implements CalculatorInterface {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public double multiply(int a, int b) {
        return a * b;
    }

    public float divide(int a, int b) {
        return a / b;
    }
}

public class Abstraction {
    public static void main(String args[]) {
        //Will throw error since no implementation is provided try uncommenting and check!
        // CalculatorInterface cI = new CalculatorInterface() {
            
        // };
        Calculator calculator = new Calculator();

        //Anonymous concrete subclass
        ScientificAbstractClass scienceCalc = new ScientificAbstractClass() {
            //Provide the implementation of the abstract class
            public double pow2(int a) {
                return a * a;
            }
        };

        ScientificCalculator sciCalc = new ScientificCalculator();
        sciCalc.calcName = "Luna's Calculator";

        int add = calculator.add(10, 20);
        int sub = calculator.subtract(100, 90);
        double mul = calculator.multiply(10, 20);
        float div = calculator.divide(100, 90);
        System.err.println("Results are out in the order add, sub, mul and div " + add + " " + sub + " " + mul + " " + div );

        scienceCalc.displayVersion();
        System.out.println(scienceCalc.pow2(add));
        System.out.println(sciCalc.calcName);
    }
}
