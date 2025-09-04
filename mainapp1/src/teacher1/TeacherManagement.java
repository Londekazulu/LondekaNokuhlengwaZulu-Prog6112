package teacher1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TeacherManagement {

    // Teacher info
    private static String teacherName;
    private static String teacherID;

    // Student class inside TeacherManagement
    private static class Student {
        String name;
        String id;
        List<Double> marks = new ArrayList<>();
        int attendanceCount = 0;
        int totalSessions = 0;

        public Student(String name, String id) {
            this.name = name;
            this.id = id;
        }

        public void addMark(double mark) { marks.add(mark); }

        public double getAverageMarks() {
            if (marks.isEmpty()) return 0;
            double sum = 0;
            for (double m : marks) sum += m;
            return sum / marks.size();
        }

        public void recordAttendance(boolean present) {
            totalSessions++;
            if (present) attendanceCount++;
        }

        public double getAttendanceRate() {
            if (totalSessions == 0) return 0;
            return (attendanceCount * 100.0) / totalSessions;
        }

        public double getFinalScore() {
            return (getAverageMarks() * 0.8) + (getAttendanceRate() * 0.2);
        }

        public String getMarksString() {
            if (marks.isEmpty()) return "No marks";
            StringBuilder sb = new StringBuilder();
            for (double m : marks) sb.append(m).append(" ");
            return sb.toString().trim();
        }
    }

    private static List<Student> students = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== Teacher & Student Management System =====");

        // Teacher registration
        System.out.print("Enter Teacher Name: ");
        teacherName = input.nextLine();
        System.out.print("Enter Teacher ID: ");
        teacherID = input.nextLine();

        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks to Student");
            System.out.println("3. Record Attendance for Student");
            System.out.println("4. Print Student Report");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1" -> addStudent();
                case "2" -> addMarks();
                case "3" -> recordAttendance();
                case "4" -> printReport();
                case "5" -> {
                    System.out.println("Exiting program... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();
        students.add(new Student(name, id));
        System.out.println("✅ Student added successfully!");
    }

    private static Student findStudentById(String id) {
        for (Student s : students) {
            if (s.id.equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    private static void addMarks() {
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();
        Student s = findStudentById(id);
        if (s != null) {
            System.out.print("Enter mark: ");
            double mark = Double.parseDouble(input.nextLine());
            s.addMark(mark);
            System.out.println("✅ Mark added successfully!");
        } else {
            System.out.println("❌ Student not found.");
        }
    }

    private static void recordAttendance() {
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();
        Student s = findStudentById(id);
        if (s != null) {
            System.out.print("Is student present? (yes/no): ");
            boolean present = input.nextLine().equalsIgnoreCase("yes");
            s.recordAttendance(present);
            System.out.println("✅ Attendance recorded!");
        } else {
            System.out.println("❌ Student not found.");
        }
    }

    private static void printReport() {
        System.out.println("\n===== Teacher: " + teacherName + " (ID: " + teacherID + ") =====");
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student s : students) {
            System.out.println("----------------------------------------");
            System.out.println("Student Name: " + s.name);
            System.out.println("Student ID: " + s.id);
            System.out.println("Marks: " + s.getMarksString());
            System.out.printf("Average Marks: %.2f\n", s.getAverageMarks());
            System.out.printf("Attendance Rate: %.2f%%\n", s.getAttendanceRate());
            System.out.printf("Final Score: %.2f\n", s.getFinalScore());
        }
        System.out.println("----------------------------------------");
    }
}
