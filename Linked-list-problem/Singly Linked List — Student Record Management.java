
import java.util.*;

public class Main {

    static class Student {
        int roll;
        String name;
        int age;
        char grade;
        Student next;

        Student(int roll, String name, int age, char grade) {
            this.roll = roll;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }
    }

    static Student head;

    static void addBeginning(int r, String n, int a, char g) {
        Student s = new Student(r, n, a, g);
        s.next = head;
        head = s;
    }

    static void addEnd(int r, String n, int a, char g) {
        Student s = new Student(r, n, a, g);
        if (head == null) {
            head = s;
            return;
        }
        Student temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = s;
    }

    static void addPosition(int r, String n, int a, char g, int pos) {
        if (pos <= 1) {
            addBeginning(r, n, a, g);
            return;
        }
        Student temp = head;
        for (int i = 1; temp != null && i < pos - 1; i++)
            temp = temp.next;
        if (temp == null) return;
        Student s = new Student(r, n, a, g);
        s.next = temp.next;
        temp.next = s;
    }

    static void delete(int roll) {
        if (head == null) return;
        if (head.roll == roll) {
            head = head.next;
            return;
        }
        Student temp = head;
        while (temp.next != null && temp.next.roll != roll)
            temp = temp.next;
        if (temp.next != null) temp.next = temp.next.next;
    }

    static void search(int roll) {
        Student temp = head;
        while (temp != null) {
            if (temp.roll == roll) {
                System.out.println(temp.name + " " + temp.age + " " + temp.grade);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student not found");
    }

    static void updateGrade(int roll, char grade) {
        Student temp = head;
        while (temp != null) {
            if (temp.roll == roll) {
                temp.grade = grade;
                return;
            }
            temp = temp.next;
        }
    }

    static void display() {
        Student temp = head;
        while (temp != null) {
            System.out.println(temp.roll + " " + temp.name + " " +
                    temp.age + " " + temp.grade);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        addEnd(101, "Aman", 20, 'A');
        addEnd(102, "Riya", 21, 'B');
        addBeginning(100, "Rahul", 19, 'A');
        addPosition(103, "Neha", 20, 'C', 3);

        display();
        search(102);
        updateGrade(102, 'A');
        delete(100);
        display();
    }
}
