import java.io.*;
import java.util.*;

// Student class for serialization (Part b)
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private int studentID;
    private String name;
    private String grade;

    public Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student{ID=" + studentID + ", Name='" + name + "', Grade='" + grade + "'}";
    }

    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }
}

// Employee class for file handling (Part c)
class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int employeeID;
    private String designation;
    private double salary;

    public Employee(String name, int employeeID, String designation, double salary) {
        this.name = name;
        this.employeeID = employeeID;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("Employee{ID=%d, Name='%s', Designation='%s', Salary=%.2f}",
                employeeID, name, designation, salary);
    }

    public String toFileFormat() {
        return employeeID + "," + name + "," + designation + "," + salary;
    }

    public static Employee fromFileFormat(String line) {
        String[] parts = line.split(",");
        return new Employee(parts[1], Integer.parseInt(parts[0]), parts[2], Double.parseDouble(parts[3]));
    }
}

public class NimbusDataManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static final String STUDENT_FILE = "student.ser";
    private static final String EMPLOYEE_FILE = "employees.txt";

    public static void main(String[] args) {
        boolean exit = false;

        System.out.println("==============================================");
        System.out.println("   NIMBUS DATA MANAGEMENT SYSTEM");
        System.out.println("==============================================\n");

        while (!exit) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Sum of Integers (Autoboxing/Unboxing)");
            System.out.println("2. Student Serialization/Deserialization");
            System.out.println("3. Employee Management System");
            System.out.println("4. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        partA_SumOfIntegers();
                        break;
                    case 2:
                        partB_StudentSerialization();
                        break;
                    case 3:
                        partC_EmployeeManagement();
                        break;
                    case 4:
                        exit = true;
                        System.out.println("\nThank you for using Nimbus Data Management System!");
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1-4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        scanner.close();
    }

    // PART A: Sum of Integers using Autoboxing and Unboxing
    private static void partA_SumOfIntegers() {
        System.out.println("\n========== SUM OF INTEGERS ==========");
        System.out.print("How many integers do you want to add? ");

        try {
            int count = Integer.parseInt(scanner.nextLine());
            ArrayList<Integer> numbers = new ArrayList<>();

            System.out.println("Enter " + count + " integers:");

            // Autoboxing: Converting primitive int to Integer objects
            for (int i = 0; i < count; i++) {
                System.out.print("Integer " + (i + 1) + ": ");
                String input = scanner.nextLine();
                Integer num = Integer.parseInt(input); // String to Integer conversion
                numbers.add(num); // Autoboxing happens here
            }

            // Calculate sum using unboxing
            int sum = 0;
            System.out.println("\nProcessing numbers:");
            for (Integer num : numbers) {
                System.out.println("  Adding: " + num);
                sum += num; // Unboxing: Integer to int
            }

            System.out.println("\n--- Results ---");
            System.out.println("Total numbers entered: " + numbers.size());
            System.out.println("Sum of all integers: " + sum);
            System.out.println("Average: " + (sum / (double) numbers.size()));

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format!");
        }
    }

    // PART B: Student Serialization and Deserialization
    private static void partB_StudentSerialization() {
        System.out.println("\n========== STUDENT SERIALIZATION ==========");
        System.out.println("1. Create and Serialize Student");
        System.out.println("2. Deserialize and Display Student");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    serializeStudent();
                    break;
                case 2:
                    deserializeStudent();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    private static void serializeStudent() {
        System.out.println("\n--- Create Student ---");
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Grade: ");
        String grade = scanner.nextLine();

        Student student = new Student(id, name, grade);

        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STUDENT_FILE))) {
            oos.writeObject(student);
            System.out.println("\n✓ Student object serialized successfully!");
            System.out.println("  Saved to: " + STUDENT_FILE);
            System.out.println("  Data: " + student);
        } catch (IOException e) {
            System.out.println("Error during serialization: " + e.getMessage());
        }
    }

    private static void deserializeStudent() {
        System.out.println("\n--- Deserialize Student ---");

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(STUDENT_FILE))) {
            Student student = (Student) ois.readObject();
            System.out.println("\n✓ Student object deserialized successfully!");
            System.out.println("\n--- Student Details ---");
            System.out.println("Student ID: " + student.getStudentID());
            System.out.println("Name: " + student.getName());
            System.out.println("Grade: " + student.getGrade());
            System.out.println("\nFull Object: " + student);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Student file not found! Please create a student first.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error during deserialization: " + e.getMessage());
        }
    }

    // PART C: Employee Management System
    private static void partC_EmployeeManagement() {
        boolean back = false;

        while (!back) {
            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add an Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.println("================================================");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addEmployee();
                        break;
                    case 2:
                        displayAllEmployees();
                        break;
                    case 3:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1-3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static void addEmployee() {
        System.out.println("\n--- Add New Employee ---");

        try {
            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Designation: ");
            String designation = scanner.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            Employee employee = new Employee(name, id, designation, salary);

            // Write to file using BufferedWriter
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(EMPLOYEE_FILE, true))) {
                writer.write(employee.toFileFormat());
                writer.newLine();
                System.out.println("\n✓ Employee added successfully!");
                System.out.println("  " + employee);
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format!");
        }
    }

    private static void displayAllEmployees() {
        System.out.println("\n--- All Employees ---");

        File file = new File(EMPLOYEE_FILE);
        if (!file.exists()) {
            System.out.println("No employees found! Please add employees first.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(EMPLOYEE_FILE))) {
            String line;
            int count = 0;

            System.out.println("\n" + "=".repeat(80));
            System.out.printf("%-5s %-20s %-20s %-15s%n", "ID", "Name", "Designation", "Salary");
            System.out.println("=".repeat(80));

            while ((line = reader.readLine()) != null) {
                Employee emp = Employee.fromFileFormat(line);
                String[] parts = line.split(",");
                System.out.printf("%-5s %-20s %-20s ₹%-15s%n",
                        parts[0], parts[1], parts[2], parts[3]);
                count++;
            }

            System.out.println("=".repeat(80));
            System.out.println("Total Employees: " + count);

            if (count == 0) {
                System.out.println("No employees found!");
            }

        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
