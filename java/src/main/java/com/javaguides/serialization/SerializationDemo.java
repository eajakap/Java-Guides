package com.javaguides.serialization;

import lombok.Getter;
import lombok.Setter;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
class Demo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int a;
    private String b;

    public Demo(int a, String b) {
        this.a = a;
        this.b = b;
    }
}

class DemoSerializer {
    @Getter
    private String filename;

    public void serialization() {
        Demo object = new Demo(1, "geeksforgeeks");
        String filename = "file.ser";

        // Serialization: try-with-resources closes the streams even if writing fails
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(object);
            this.filename = filename;
            System.out.println("Object has been serialized");
        } catch (IOException ex) {
            System.out.println("IOException is caught: " + ex);
        }
    }
}

class DemoDeserializer {
    public Demo deserialization(String filename) {
        // Deserialization: try-with-resources closes the streams even if reading fails
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            Demo object1 = (Demo) in.readObject();

            System.out.println("Object has been deserialized ");
            // Demo's fields are private to Demo, so read them through the Lombok getters
            System.out.println("a = " + object1.getA());
            System.out.println("b = " + object1.getB());
            return object1;
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Exception is caught: " + ex);
            return null;
        }
    }
}

@Getter
@Setter
class Employee implements Serializable {
    @Serial
    private static final long serialVersionUID = 129348938L;

    // transient fields are not serialized; they come back as the type default (0)
    private transient int a;
    // static fields belong to the class, not the object, so they are not serialized either.
    // Class-level @Getter/@Setter skip static fields, so they need their own annotations.
    @Getter
    @Setter
    private static int b;
    private String name;
    private int age;

    public Employee(String name, int age, int a, int b) {
        this.name = name;
        this.age = age;
        this.a = a;
        Employee.b = b;
    }

    public static void printdata(Employee object1) {
        System.out.println("name = " + object1.getName());
        System.out.println("age = " + object1.getAge());
        System.out.println("a = " + object1.getA());
        System.out.println("b = " + Employee.getB());
    }
}

class EmployeeSerializer {
    private final Employee emp;
    @Getter
    private final String filename;

    public EmployeeSerializer(Employee emp) {
        this.emp = emp;
        // ':' and spaces are not safe in file names (':' is illegal on Windows)
        this.filename = emp.getName().replaceAll("\\W+", "_") + "_" + emp.getAge() + ".ser";
    }

    public void serialization() {
        Employee object = this.emp;
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(object);

            System.out.println("Object has been serialized\n" + "Data before Deserialization.");
            Employee.printdata(object);

            // value of static variable changed
            Employee.setB(2000);
        } catch (IOException ex) {
            System.out.println("IOException is caught: " + ex);
        }
    }
}

class EmployeeDeserializer {
    private final String filename;

    public EmployeeDeserializer(String filename) {
        this.filename = filename;
    }

    public Employee deserialization() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            Employee object = (Employee) in.readObject();

            // a is 0 (transient) and b is 2000 (static value currently in the class, not the stream)
            System.out.println("Object has been deserialized\n" + "Data after Deserialization.");
            Employee.printdata(object);
            return object;
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Exception is caught: " + ex);
            return null;
        }
    }
}

public class SerializationDemo {
    public static void main(String[] args) {
        DemoSerializer demoSerializer = new DemoSerializer();
        demoSerializer.serialization();

        DemoDeserializer demoDeserializer = new DemoDeserializer();
        demoDeserializer.deserialization(demoSerializer.getFilename());

        // Test 2
        System.out.println("*******************************");
        System.out.println("******** TEST 2  **************");
        System.out.println("*******************************");

        Employee object = new Employee("Ajay Kapoor", 20, 2, 1000);
        EmployeeSerializer serializer = new EmployeeSerializer(object);
        serializer.serialization();

        EmployeeDeserializer deserializer = new EmployeeDeserializer(serializer.getFilename());
        deserializer.deserialization();
    }
}
