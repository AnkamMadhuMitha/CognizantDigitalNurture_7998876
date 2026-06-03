import java.util.Scanner;
import java.util.Random;

public class Tasks1to10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Hello World Program
        System.out.println("1. Hello, World!");

        // 2. Simple Calculator
        System.out.println("\n2. Simple Calculator");
        int a = 10, b = 5;
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));

        // 3. Even or Odd Checker
        System.out.println("\n3. Even or Odd Checker");
        int num = 7;
        if (num % 2 == 0)
            System.out.println(num + " is Even");
        else
            System.out.println(num + " is Odd");

        // 4. Leap Year Checker
        System.out.println("\n4. Leap Year Checker");
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println(year + " is Leap Year");
        else
            System.out.println(year + " is Not Leap Year");

        // 5. Multiplication Table
        System.out.println("\n5. Multiplication Table of 5");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }

        // 6. Data Type Demonstration
        System.out.println("\n6. Data Types");
        int i = 10;
        float f = 5.5f;
        double d = 20.99;
        char c = 'A';
        boolean bool = true;

        System.out.println("int: " + i);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);

        // 7. Type Casting Example
        System.out.println("\n7. Type Casting");
        double doubleValue = 9.78;
        int intValue = (int) doubleValue;
        System.out.println("Double to Int: " + intValue);

        int x = 25;
        double y = (double) x;
        System.out.println("Int to Double: " + y);

        // 8. Operator Precedence
        System.out.println("\n8. Operator Precedence");
        int result = 10 + 5 * 2;
        System.out.println("10 + 5 * 2 = " + result);

        // 9. Grade Calculator
        System.out.println("\n9. Grade Calculator");
        int marks = 85;

        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 80)
            System.out.println("Grade B");
        else if (marks >= 70)
            System.out.println("Grade C");
        else if (marks >= 60)
            System.out.println("Grade D");
        else
            System.out.println("Grade F");

        // 10. Number Guessing Game
        System.out.println("\n10. Number Guessing Game");
        Random rand = new Random();
        int randomNum = rand.nextInt(100) + 1;
        System.out.println("Random Number Generated: " + randomNum);

        sc.close();
    }
}