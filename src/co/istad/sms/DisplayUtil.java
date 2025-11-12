package co.istad.sms;

import java.util.ArrayList;

public class DisplayUtil {
    public final static String MENU = """
            Student Management System
            1. List students
            2. Search student (ID, NAME, GENDER, SCORE)
            3. Add new student
            4. Update student by ID
            5. Delete student by ID
            0. Exit application
            """;

    public static void showSuccessMsg(String prefix) {
        System.out.println(prefix + " successfully");
    }

    public static void print(String text) {
        System.out.println(text);
    }
    public static void printStudent(Student s) {
        if (s == null) System.out.println("Not found!");
        else System.out.println(s);
    }

    public static void printList(ArrayList<Student> list) {
        if (list.isEmpty()) System.out.println("No results!");
        else for (Student s : list) System.out.println(s);
    }
}