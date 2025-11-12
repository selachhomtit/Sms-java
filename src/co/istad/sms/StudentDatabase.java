package co.istad.sms;

import java.util.ArrayList;
import java.util.List;

public class StudentDatabase {

    private List<Student> students;

    public StudentDatabase() {
        students = new ArrayList<>();

        Student student1 = new Student();
        student1.setId(1);
        student1.setName("Dara");
        student1.setGender("Male");
        student1.setScore(90.99);

        Student student2 = new Student();
        student2.setId(2);
        student2.setName("Kanha");
        student2.setGender("Female");
        student2.setScore(95.99);

        students.add(student1);
        students.add(student2);
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Student> getStudentsDesc() {
        return students.reversed();
    }

    private Integer autoId() {
        return students.size() + 1;
    }

    public void addStudent(Student student) {
        student.setId(autoId());
        students.add(student);
    }

    //  Search by ID
    public Student searchById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    //  Search by Name
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    //  Search by Gender
    public ArrayList<Student> searchByGender(String gender) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }
        return result;
    }

    //  Search by Score range
    public ArrayList<Student> searchByScore(double min, double max) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getScore() >= min && s.getScore() <= max) {
                result.add(s);
            }
        }
        return result;
    }

    //  Update student
    public boolean updateStudent(String id, String name, String gender, double score) {
        Student s = searchById(id);
        if (s != null) {
            s.setName(name);
            s.setGender(gender);
            s.setScore(score);
            return true;
        }
        return false;
    }

    //  Delete student
    public boolean deleteStudent(String id) {
        Student s = searchById(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }
    public List<Student> searchStudent(String keyword) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (String.valueOf(s.getId()).equalsIgnoreCase(keyword)
                    || s.getName().equalsIgnoreCase(keyword)
                    || s.getGender().equalsIgnoreCase(keyword)
                    || String.valueOf(s.getScore()).equalsIgnoreCase(keyword)) {
                result.add(s);
            }
        }
        return result;
    }
    public boolean updateStudentById(int id, String newName, String newGender, double newScore) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(newName);
                s.setGender(newGender);
                s.setScore(newScore);
                return true; // success
            }
        }
        return false; // not found
    }
    public boolean deleteStudentById(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

}