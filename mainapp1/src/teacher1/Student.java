/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teacher1;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private List<Double> marks;
    private int attendanceCount;
    private int totalSessions;

    public Student(String name, String id) {
        super(name, id);
        marks = new ArrayList<>();
        attendanceCount = 0;
        totalSessions = 0;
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

    // Helper to print marks nicely
    public String getMarksString() {
        if (marks.isEmpty()) return "No marks";
        StringBuilder sb = new StringBuilder();
        for (double m : marks) sb.append(m).append(" ");
        return sb.toString().trim();
    }
}

  
