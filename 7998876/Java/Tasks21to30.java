import java.io.*;
import java.util.*;

public class Tasks21to30 {

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18)
            throw new InvalidAgeException("Age must be 18 or above");
        else
            System.out.println("Valid Age");
    }

    // Fixed pattern matching
    static void checkType(Object obj) {
        if (obj instanceof Integer)
            System.out.println("This is Integer");
        else if (obj instanceof String)
            System.out.println("This is String");
        else if (obj instanceof Double)
            System.out.println("This is Double");
        else
            System.out.println("Unknown Type");
    }

    public static void main(String[] args) throws Exception {

        // 21. Custom Exception
        System.out.println("21. Custom Exception");
        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        // 22. File Writing
        System.out.println("\n22. File Writing");
        FileWriter fw = new FileWriter("output.txt");
        fw.write("Hello Java File");
        fw.close();
        System.out.println("Data written to file");

        // 23. File Reading
        System.out.println("\n23. File Reading");
        BufferedReader br = new BufferedReader(new FileReader("output.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();

        // 24. ArrayList Example
        System.out.println("\n24. ArrayList Example");
        ArrayList<String> names = new ArrayList<>();
        names.add("Archana");
        names.add("Ravi");
        names.add("Priya");

        for (String name : names) {
            System.out.println(name);
        }

        // 25. HashMap Example
        System.out.println("\n25. HashMap Example");
        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Archana");
        students.put(102, "Ravi");

        System.out.println(students.get(101));

        // 26. Thread Creation
        System.out.println("\n26. Thread Creation");
        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");

        t1.start();
        t2.start();

        // Wait for threads to finish
        t1.join();
        t2.join();

        // 27. Lambda Expressions
        System.out.println("\n27. Lambda Expressions");
        List<String> list = new ArrayList<>();
        list.add("Banana");
        list.add("Apple");
        list.add("Mango");

        Collections.sort(list, (a, b) -> a.compareTo(b));
        System.out.println(list);

        // 28. Stream API
        System.out.println("\n28. Stream API");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);

        nums.stream()
            .filter(n -> n % 2 == 0)
            .forEach(System.out::println);

        // 29. Record-like Class
        System.out.println("\n29. Person Class");
        Person p1 = new Person("Archana", 20);
        Person p2 = new Person("Ravi", 17);

        System.out.println(p1);
        System.out.println(p2);

        // 30. Type Checking
        System.out.println("\n30. Type Checking");
        checkType(10);
        checkType("Hello");
        checkType(10.5);
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class MyThread extends Thread {
    String msg;

    MyThread(String msg) {
        this.msg = msg;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(msg);
        }
    }
}

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}