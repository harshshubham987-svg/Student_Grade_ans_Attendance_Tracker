import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentManager {
    private final Map<String, Student> studentMap = new LinkedHashMap<>();

    public void addStudent(Student student) {
        studentMap.put(student.getStudentId().toUpperCase(), student);
    }

    public Student findById(String studentId) throws StudentNotFoundException {
        Student student = studentMap.get(studentId.toUpperCase());
        if (student == null) {
            throw new StudentNotFoundException("No student found with ID: " + studentId);
        }
        return student;
    }

    public List<Student> searchByName(String keyword) {
        List<Student> results = new ArrayList<>();
        String query = keyword.toLowerCase();
        for (Student s : studentMap.values()) {
            if (s.getName().toLowerCase().contains(query)) {
                results.add(s);
            }
        }
        return results;
    }

    public List<Student> getStudentsRankedByAverage() {
        List<Student> ranked = new ArrayList<>(studentMap.values());
        ranked.sort(Comparator.comparingDouble(Student::calculateAverage).reversed());
        return ranked;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    public void saveToCsv(String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("StudentID,Name,Department,Attendance,Java,SQL,DSA");
            writer.newLine();
            for (Student s : studentMap.values()) {
                Map<String, Integer> m = s.getSubjectMarks();
                int javaMark = m.getOrDefault("Java", 0);
                int sqlMark = m.getOrDefault("SQL", 0);
                int dsaMark = m.getOrDefault("DSA", 0);
                writer.write(String.format("%s,%s,%s,%.1f,%d,%d,%d",
                    s.getStudentId(), s.getName(), s.getDepartment(),
                    s.getAttendancePercentage(), javaMark, sqlMark, dsaMark));
                writer.newLine();
            }
        }
    }

    public void loadFromCsv(String filePath) throws IOException, InvalidMarksException {
        File file = new File(filePath);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    Student s = new Student(parts[0].trim(), parts[1].trim(), parts[2].trim(), Double.parseDouble(parts[3].trim()));
                    s.addOrUpdateMark("Java", Integer.parseInt(parts[4].trim()));
                    s.addOrUpdateMark("SQL", Integer.parseInt(parts[5].trim()));
                    s.addOrUpdateMark("DSA", Integer.parseInt(parts[6].trim()));
                    addStudent(s);
                }
            }
        }
    }
}
