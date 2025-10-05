import java.io.*;
class Student implements Serializable {
    private int studentID;
    private String name;
    private String grade;
    public Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }
    public void display() {
        System.out.println("ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}
public class StudentSerialization {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(101, "Priyansh", "A");
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"));
            oos.writeObject(s1);
            oos.close();

            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"));
            Student s2 = (Student) ois.readObject();
            ois.close();

            s2.display();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
