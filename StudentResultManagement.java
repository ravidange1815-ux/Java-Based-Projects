import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    int mark1, mark2, mark3;
    int total;
    double average;
    String grade;

    public Student(int rollNumber, String name, int mark1, int mark2, int mark3) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
        calculateResult();
    }

    public void calculateResult() {
        total = mark1 + mark2 + mark3;
        average = total / 3.0;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
    }
}

public class StudentResultManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty() || line.matches("\\d+")) {
                continue;
            }

            String[] parts = line.contains("|") ? line.split("\\|") : line.split("\\s+");
            String cmd = parts[0].trim().toUpperCase();

            if (cmd.equals("ADD")) {
                int roll = Integer.parseInt(parts[1].trim());
                String name;
                int m1, m2, m3;
                if (line.contains("|")) {
                    name = parts[2].trim();
                    m1 = Integer.parseInt(parts[3].trim());
                    m2 = Integer.parseInt(parts[4].trim());
                    m3 = Integer.parseInt(parts[5].trim());
                } else {
                    int len = parts.length;
                    m3 = Integer.parseInt(parts[len - 1]);
                    m2 = Integer.parseInt(parts[len - 2]);
                    m1 = Integer.parseInt(parts[len - 3]);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 2; i < len - 3; i++) {
                        if (i > 2) sb.append(" ");
                        sb.append(parts[i]);
                    }
                    name = sb.toString();
                }
                students.add(new Student(roll, name, m1, m2, m3));
                System.out.println("ADDED");

            } else if (cmd.equals("RESULT")) {
                int roll = Integer.parseInt(parts[1].trim());
                Student found = null;
                for (Student s : students) {
                    if (s.rollNumber == roll) {
                        found = s;
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("NOT_FOUND");
                } else {
                    System.out.printf("RESULT|%d|%d|%.2f|%s%n",
                            found.rollNumber, found.total, found.average, found.grade);
                }

            } else if (cmd.equals("DISPLAY") || cmd.equals("LIST") || cmd.equals("SHOW") || cmd.equals("ALL")) {
                if (students.isEmpty()) {
                    System.out.println("NOT_FOUND");
                } else {
                    for (Student s : students) {
                        System.out.printf("RECORD|%d|%s|%d|%d|%d|%d|%.2f|%s%n",
                                s.rollNumber, s.name, s.mark1, s.mark2, s.mark3,
                                s.total, s.average, s.grade);
                    }
                }

            } else if (cmd.equals("TOPPER") || cmd.equals("HIGHEST") || cmd.equals("MAX")) {
                if (students.isEmpty()) {
                    System.out.println("NOT_FOUND");
                } else {
                    Student topper = students.get(0);
                    for (int i = 1; i < students.size(); i++) {
                        if (students.get(i).average > topper.average) {
                            topper = students.get(i);
                        }
                    }
                    System.out.printf("TOPPER|%d|%s|%.2f%n",
                            topper.rollNumber, topper.name, topper.average);
                }
            }
        }

        sc.close();
    }
}