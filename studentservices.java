
package studentmanagement;

import java.util.ArrayList;

public class studentservices {

    ArrayList<student> students = new ArrayList<>();

    // CREATE
    public void addStudent(int id, String name, String course, String email) {

        student s = new student(id, name, course, email);

        students.add(s);

        System.out.println("Student added successfully!");
    }

    // READ
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n----- STUDENT DETAILS -----");

        for (student s : students) {
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Course: " + s.getCourse());
            System.out.println("Email: " + s.getEmail());
            System.out.println("---------------------------");
        }
    }

    // UPDATE
    public void updateStudent(int id, String name, String course, String email) {

        for (student s : students) {

            if (s.getId() == id) {

                s.setName(name);
                s.setCourse(course);
                s.setEmail(email);

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // DELETE
    public void deleteStudent(int id) {

        for (student s : students) {

            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // SEARCH
    public void searchStudent(int id) {

        for (student s : students) {

            if (s.getId() == id) {

                System.out.println("Student Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Course: " + s.getCourse());
                System.out.println("Email: " + s.getEmail());
                return;
            }
        }

        System.out.println("Student not found!");
    }
}
