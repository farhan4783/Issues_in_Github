import java.util.*;

public class StudentList {
    private List<String> students;
    private List<Integer> grades;

    public StudentList() {
        students = new ArrayList<>();
        grades = new ArrayList<>();
    }

    // Add student
    public void addStudent(String name, int grade) {
        students.add(name);
        grades.add(grade);
        System.out.println("Added: " + name + " (Grade: " + grade + ")");
    }

    // Remove student by name
    public void removeStudent(String name) {
        int index = students.indexOf(name);
        if (index >= 0) {
            students.remove(index);
            grades.remove(index);
            System.out.println("Removed: " + name);
        } else {
            System.out.println("Student not found: " + name);
        }
    }

    // Search student by name
    public void searchStudent(String name) {
        int index = students.indexOf(name);
        if (index >= 0) {
            System.out.println("Found: " + name + " (Grade: " + grades.get(index) + ")");
        } else {
            System.out.println("Student not found: " + name);
        }
    }

    // Print all students
    public void printAll() {
        System.out.println("Student List:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i) + " - Grade: " + grades.get(i));
        }
    }

    public static void main(String[] args) {
        StudentList list = new StudentList();
        
        // Add students
        list.addStudent("Alice", 95);
        list.addStudent("Bob", 87);
        list.addStudent("Charlie", 92);
        
        // Print all
        list.printAll();
        
        // Search
        list.searchStudent("Bob");
        list.searchStudent("David");
        
        // Remove
        list.removeStudent("Charlie");
        
        // Print updated list
        list.printAll();
        
        System.out.println("Total students: " + list.students.size());
    }
}
