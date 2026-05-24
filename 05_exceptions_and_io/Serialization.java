/*
 * MODULE 05: Exceptions & I/O — Serialization
 * =============================================
 *
 * SERIALIZATION: converting an object to a byte stream (to save to file or send).
 * DESERIALIZATION: reconstructing the object from the byte stream.
 *
 * To serialize: implement Serializable (marker interface — no methods).
 * Use: ObjectOutputStream / ObjectInputStream
 *
 * Keyword: transient — field is NOT serialized.
 * serialVersionUID: version control for serialized classes.
 *
 * NOTE: Records are serializable by default (if all components are serializable).
 */

import java.io.*;

// ─── SERIALIZABLE CLASS ───────────────────────────────────
class Person implements Serializable {
    // Strongly recommended — used during deserialization to verify compatibility
    private static final long serialVersionUID = 1L;

    private String name;
    private int    age;
    private transient String password;  // won't be serialized

    public Person(String name, int age, String password) {
        this.name     = name;
        this.age      = age;
        this.password = password;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age
            + ", password='" + password + "'}";
    }
}

// ─── RECORDS ARE SERIALIZABLE BY DEFAULT ──────────────────
record Point(double x, double y) implements Serializable {}

public class Serialization {

    static void serialize(Object obj, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filename))) {
            oos.writeObject(obj);
        }
    }

    static <T> T deserialize(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filename))) {
            @SuppressWarnings("unchecked")
            T obj = (T) ois.readObject();
            return obj;
        }
    }

    public static void main(String[] args) throws Exception {
        // ─── SERIALIZE ────────────────────────────────────
        Person alice = new Person("Alice", 30, "secret123");
        serialize(alice, "person.ser");
        System.out.println("Serialized: " + alice);

        // ─── DESERIALIZE ──────────────────────────────────
        Person deserialized = deserialize("person.ser");
        System.out.println("Deserialized: " + deserialized);
        // Note: password field is null (transient)

        // ─── RECORD SERIALIZATION ──────────────────────────
        Point p = new Point(3.5, 7.2);
        serialize(p, "point.ser");
        Point pLoaded = deserialize("point.ser");
        System.out.println("Point loaded: " + pLoaded);

        // Cleanup
        new File("person.ser").delete();
        new File("point.ser").delete();

        // ─── EXERCISES ────────────────────────────────────
        // EXERCISE 1: Create a serializable class `Book` with title, author, year.
        //             Add a transient field `borrowerName`.
        //             Serialize it, deserialize it, and show borrowerName is null.
        // EXERCISE 2: What happens if you change the class fields after serialization
        //             but before deserialization (without updating serialVersionUID)?
        //             Research and answer in a comment.
        // EXERCISE 3: Why is serialVersionUID important?
        //             Answer in a comment.
    }
}
