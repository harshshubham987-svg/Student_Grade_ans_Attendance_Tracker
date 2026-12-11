import java.util.LinkedHashMap;
import java.util.Map;

public class Student {
    private final String studentId;
    private String name;
    private String department;
    private double attendancePercentage;
    private final Map<String, Integer> subjectMarks;

    public Student(String studentId, String name, String department, double attendancePercentage) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.attendancePercentage = attendancePercentage;
        this.subjectMarks = new LinkedHashMap<>();
    }

    public void addOrUpdateMark(String subject, int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks for " + subject + " must be between 0 and 100. Given: " + marks);
        }
        subjectMarks.put(subject, marks);
    }

    public double calculateAverage() {
        if (subjectMarks.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (int mark : subjectMarks.values()) {
            total += mark;
        }
        return (double) total / subjectMarks.size();
    }

    public String calculateGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "O";
        if (avg >= 80) return "A+";
        if (avg >= 70) return "A";
        if (avg >= 60) return "B";
        if (avg >= 50) return "C";
        return "F";
    }

    public boolean isEligibleForExam() {
        return attendancePercentage >= 75.0;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }

    public Map<String, Integer> getSubjectMarks() {
        return subjectMarks;
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %-8s | Name: %-18s | Dept: %-6s | Attendance: %5.1f%% | Avg: %5.2f%% | Grade: %-2s | Exam Eligible: %s",
            studentId, name, department, attendancePercentage, calculateAverage(), calculateGrade(),
            isEligibleForExam() ? "YES" : "NO"
        );
    }
}
