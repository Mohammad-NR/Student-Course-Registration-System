package oop_p;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StudentFileManager {

    private static final String FILE_NAME = "students.txt";

    public void saveStudent(Student student) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(student.toFileRecord());
            writer.newLine();
        }
    }

    public boolean deleteStudent(String id) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists() || file.length() == 0) {
            return false;
        }

        List<String> remaining = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                String[] parts = trimmed.split("\\|");
                if (parts.length >= 1 && parts[0].trim().equals(id)) {
                    found = true;
                } else {
                    remaining.add(trimmed);
                }
            }
        }

        if (!found) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
            for (String rec : remaining) {
                writer.write(rec);
                writer.newLine();
            }
        }

        return true;
    }

    public void clearAllStudents() throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
                // فتح الملف بوضع false يفرغه بالكامل
            }
        }
    }

    public String readStudents() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists() || file.length() == 0) {
            return "  No student records found.\n  Save a student first.";
        }

        StringBuilder sb = new StringBuilder();
        String line;
        int count = 1;
        String divider = "  " + "-".repeat(60) + "\n";

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|");
                if (parts.length != 5) {
                    continue;
                }

                sb.append(divider);
                sb.append(String.format("  Record #%d%n", count++));
                sb.append(String.format("  Student ID   : %s%n", parts[0]));
                sb.append(String.format("  Name         : %s%n", parts[1]));
                sb.append(String.format("  Major        : %s%n", parts[2]));
                sb.append(String.format("  Course       : %s%n", parts[3]));
                sb.append(String.format("  Credit Hours : %s%n", parts[4]));
            }
        }

        if (sb.length() == 0) {
            return "  No valid records found in the file.";
        }

        sb.append(divider);
        sb.append(String.format("  Total records: %d%n", count - 1));
        return sb.toString();
    }

    public List<Student> loadAllStudents() throws IOException {
        List<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    try {
                        Course c = new Course(parts[3], Integer.parseInt(parts[4].trim()));
                        Student s = new Student(parts[0], parts[1], parts[2], c);
                        students.add(s);
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }

        return students;
    }

    public boolean isIdExists(String id) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return false;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|");
                if (parts.length >= 1 && parts[0].trim().equals(id)) {
                    return true;
                }
            }
        }

        return false;
    }
}