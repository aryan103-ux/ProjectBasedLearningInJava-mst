import java.util.*;

class EmptyStudentListException extends Exception {
    public EmptyStudentListException(String message) {
        super(message);
    }
}

class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

public class MenuDrivenProgram {
    private static ArrayList<String> studentList = new ArrayList<>();
    private static HashMap<Integer, String> employeeMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter student name to add: ");
        String name = sc.next();
        studentList.add(name);
        System.out.println("Added: " + name);
    }

    public static void removeStudent() {
        System.out.print("Enter student name to remove: ");
        String name = sc.next();
        if (studentList.remove(name)) {
            System.out.println("Removed: " + name);
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void displayStudents() throws EmptyStudentListException {
        if (studentList.isEmpty()) {
            throw new EmptyStudentListException("Student list is empty!");
        }
        Collections.sort(studentList);
        System.out.println("Sorted names: " + studentList);
    }

    public static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Employee Name: ");
        String name = sc.next();
        employeeMap.put(id, name);
        System.out.println("Added: " + id + " -> " + name);
    }

    public static void getEmployeeById() throws EmployeeNotFoundException {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee ID not found!");
        }
        System.out.println("Name for ID " + id + ": " + employeeMap.get(id));
    }

    public static void displayEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("No employees in the map.");
        } else {
            System.out.println("Employee Map: " + employeeMap);
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Add Employee");
            System.out.println("5. Get Employee by ID");
            System.out.println("6. Display Employees");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        removeStudent();
                        break;
                    case 3:
                        displayStudents();
                        break;
                    case 4:
                        addEmployee();
                        break;
                    case 5:
                        getEmployeeById();
                        break;
                    case 6:
                        displayEmployees();
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (EmptyStudentListException | EmployeeNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);

        sc.close();
    }
}
