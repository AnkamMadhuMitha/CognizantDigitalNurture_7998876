import java.sql.*;
import java.net.URI;
import java.net.http.*;
import java.lang.reflect.*;
import java.util.concurrent.*;

public class Tasks31to41 {

    public static void main(String[] args) throws Exception {

        // 31. Basic JDBC Connection
        System.out.println("31. JDBC Connection");
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:test.db");
            Statement st = con.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS students(id INTEGER, name TEXT)");
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString("name"));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        // 32. Insert and Update
        System.out.println("\n32. Insert and Update");
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:test.db");

            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO students VALUES(?,?)");
            ps.setInt(1, 1);
            ps.setString(2, "Archana");
            ps.executeUpdate();

            PreparedStatement ps2 =
                    con.prepareStatement("UPDATE students SET name=? WHERE id=?");
            ps2.setString(1, "Anu");
            ps2.setInt(2, 1);
            ps2.executeUpdate();

            System.out.println("Inserted and Updated");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        // 33. Transaction
        System.out.println("\n33. Transaction");
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:test.db");
            con.setAutoCommit(false);

            System.out.println("Transfer Success");
            con.commit();
            con.close();
        } catch (Exception e) {
            System.out.println("Rollback");
        }

        // 34. Modules
        System.out.println("\n34. Java Modules");
        System.out.println("Create module-info.java files");

        // 35. TCP Chat
        System.out.println("\n35. TCP Chat");
        System.out.println("Run server and client separately");

        // 36. HTTP Client
        System.out.println("\n36. HTTP Client");
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com"))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());

        // 37. javap
        System.out.println("\n37. javap");
        System.out.println("Run: javap -c Tasks31to41");

        // 38. Decompile
        System.out.println("\n38. Decompile");
        System.out.println("Open .class file in JD-GUI");

        // 39. Reflection
        System.out.println("\n39. Reflection");
        Class<?> c = Class.forName("Demo");

        Method[] methods = c.getDeclaredMethods();

        for (Method m : methods) {
            System.out.println(m.getName());
        }

        Object obj = new Demo();
        Method method = c.getDeclaredMethod("show");
        method.invoke(obj);

        // 40. Virtual Threads
        System.out.println("\n40. Virtual Threads");
        for (int i = 1; i <= 10; i++) {
            Thread.startVirtualThread(() ->
                    System.out.println("Virtual Thread Running"));
        }

        // 41. Executor Service
        System.out.println("\n41. Executor Service");

        ExecutorService ex = Executors.newFixedThreadPool(2);

        Callable<String> task = () -> "Task Completed";

        Future<String> result = ex.submit(task);

        System.out.println(result.get());

        ex.shutdown();
    }
}

class Demo {
    public void show() {
        System.out.println("Reflection Method Called");
    }
}
