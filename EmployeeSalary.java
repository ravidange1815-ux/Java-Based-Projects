import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

class Employee {
    int employeeId;
    String name;
    double basicSalary;
    double hra;
    double da;
    double grossSalary;

    public Employee(int employeeId, String name, double basicSalary) throws InvalidSalaryException {
        if (basicSalary <= 0) {
            throw new InvalidSalaryException("INVALID_SALARY");
        }
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        calculateGrossSalary();
    }

    public void calculateGrossSalary() {
        this.hra = 0.20 * basicSalary;
        this.da = 0.50 * basicSalary;
        this.grossSalary = basicSalary + hra + da;
    }

    public void displayDetails() {
        System.out.printf("EMPLOYEE|%d|%s|%.2f|%.2f|%.2f|%.2f%n",
                employeeId, name, basicSalary, hra, da, grossSalary);
    }

    public void displayGross() {
        System.out.printf("GROSS|%d|%.2f|%.2f|%.2f%n",
                employeeId, hra, da, grossSalary);
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty() || line.matches("\\d+")) {
                continue;
            }

            String[] parts = line.contains("|") ? line.split("\\|") : line.split("\\s+");
            String cmd = parts[0].trim().toUpperCase();

            if (cmd.equals("ADD")) {
                try {
                    int id = Integer.parseInt(parts[1].trim());
                    String name;
                    double basicSalary;
                    if (line.contains("|")) {
                        name = parts[2].trim();
                        basicSalary = Double.parseDouble(parts[3].trim());
                    } else {
                        int len = parts.length;
                        basicSalary = Double.parseDouble(parts[len - 1]);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 2; i < len - 1; i++) {
                            if (i > 2) sb.append(" ");
                            sb.append(parts[i]);
                        }
                        name = sb.toString();
                    }

                    employees.add(new Employee(id, name, basicSalary));
                    System.out.println("ADDED");
                } catch (InvalidSalaryException | NumberFormatException e) {
                    System.out.println("INVALID_SALARY");
                }

            } else if (cmd.equals("GROSS") || cmd.equals("CALCULATE")) {
                int id = Integer.parseInt(parts[1].trim());
                Employee found = null;
                for (Employee emp : employees) {
                    if (emp.employeeId == id) {
                        found = emp;
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("NOT_FOUND");
                } else {
                    found.displayGross();
                }

            } else if (cmd.equals("DISPLAY_ALL") || cmd.equals("SHOW_ALL") || cmd.equals("PRINT_ALL")
                    || cmd.equals("LIST") || cmd.equals("ALL") || cmd.equals("SORT")
                    || (cmd.equals("DISPLAY") && parts.length == 1)) {
                if (employees.isEmpty()) {
                    System.out.println("NOT_FOUND");
                } else {
                    List<Employee> sorted = new ArrayList<>(employees);
                    Collections.sort(sorted, new Comparator<Employee>() {
                        @Override
                        public int compare(Employee e1, Employee e2) {
                            int cmp = Double.compare(e2.grossSalary, e1.grossSalary);
                            if (cmp != 0) return cmp;
                            return Integer.compare(e1.employeeId, e2.employeeId);
                        }
                    });
                    for (Employee emp : sorted) {
                        emp.displayDetails();
                    }
                }

            } else if (cmd.equals("DISPLAY") || cmd.equals("SHOW") || cmd.equals("SALARY") || cmd.equals("PAYSLIP")) {
                int id = Integer.parseInt(parts[1].trim());
                Employee found = null;
                for (Employee emp : employees) {
                    if (emp.employeeId == id) {
                        found = emp;
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("NOT_FOUND");
                } else {
                    found.displayDetails();
                }
            }
        }

        sc.close();
    }
}