public class Tasks11to20 {

    // 12. Method Overloading
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 13. Recursive Fibonacci
    static int fibonacci(int n) {
        if (n <= 1)
            return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        // 11. Factorial Calculator
        System.out.println("11. Factorial Calculator");
        int num = 5;
        int fact = 1;

        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial = " + fact);


        // 12. Method Overloading
        System.out.println("\n12. Method Overloading");
        System.out.println(add(10, 20));
        System.out.println(add(10.5, 20.5));
        System.out.println(add(10, 20, 30));


        // 13. Recursive Fibonacci
        System.out.println("\n13. Recursive Fibonacci");
        System.out.println(fibonacci(6));


        // 14. Array Sum and Average
        System.out.println("\n14. Array Sum and Average");
        int arr[] = {10, 20, 30, 40, 50};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double avg = sum / arr.length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);


        // 15. String Reversal
        System.out.println("\n15. String Reversal");
        String str = "Java";
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        System.out.println(rev);


        // 16. Palindrome Checker
        System.out.println("\n16. Palindrome Checker");
        String word = "madam";
        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse = reverse + word.charAt(i);
        }

        if (word.equals(reverse))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");


        // 17. Class and Object Creation
        System.out.println("\n17. Class and Object Creation");
        Car c1 = new Car("Toyota", "Innova", 2022);
        c1.displayDetails();


        // 18. Inheritance Example
        System.out.println("\n18. Inheritance Example");
        Animal a = new Animal();
        Dog d = new Dog();

        a.makeSound();
        d.makeSound();


        // 19. Interface Implementation
        System.out.println("\n19. Interface Implementation");
        Guitar g = new Guitar();
        Piano p = new Piano();

        g.play();
        p.play();


        // 20. Try Catch Example
        System.out.println("\n20. Try Catch Example");

        try {
            int x = 10;
            int y = 0;
            int result = x / y;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}

class Car {
    String make, model;
    int year;

    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {
        System.out.println(make + " " + model + " " + year);
    }
}

class Animal {
    void makeSound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Bark");
    }
}

interface Playable {
    void play();
}

class Guitar implements Playable {
    public void play() {
        System.out.println("Playing Guitar");
    }
}

class Piano implements Playable {
    public void play() {
        System.out.println("Playing Piano");
    }
}
    

