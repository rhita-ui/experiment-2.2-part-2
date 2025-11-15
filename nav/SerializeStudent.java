import java.io.*;
import java.util.Scanner;

public class SerializeStudent {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        sc.nextLine();
        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Grade:");
        double grade = sc.nextDouble();

        Student s1 = new Student(id, name, grade);

        // SERIALIZATION
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            oos.writeObject(s1);
            System.out.println("Student object serialized successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // DESERIALIZATION
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student s2 = (Student) ois.readObject();
            System.out.println("\nDeserialized Student Details:");
            s2.display();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}

