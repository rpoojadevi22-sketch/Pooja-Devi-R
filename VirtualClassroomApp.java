import java.util.*;

// Main class
public class VirtualClassroomApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClassroomManager manager = ClassroomManager.getInstance();

        while (true) {
            System.out.println("\n=== Virtual Classroom Manager ===");
            System.out.println("1. Add Classroom");
            System.out.println("2. Add Student");
            System.out.println("3. Schedule Assignment");
            System.out.println("4. Submit Assignment");
            System.out.println("5. View Classrooms");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter class name: ");
                    String cname = scanner.nextLine();
                    manager.addClassroom(cname);
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    String sid = scanner.nextLine();
                    System.out.print("Enter class name: ");
                    String classForStudent = scanner.nextLine();
                    manager.addStudent(sid, classForStudent);
                    break;

                case 3:
                    System.out.print("Enter class name: ");
                    String classForAssignment = scanner.nextLine();
                    System.out.print("Enter assignment details: ");
                    String details = scanner.nextLine();
                    manager.scheduleAssignment(classForAssignment, details);
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine();
                    System.out.print("Enter class name: ");
                    String classForSubmit = scanner.nextLine();
                    System.out.print("Enter assignment details: ");
                    String submitDetails = scanner.nextLine();
                    manager.submitAssignment(studentId, classForSubmit, submitDetails);
                    break;

                case 5:
                    manager.viewClassrooms();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}

// Singleton Classroom Manager
class ClassroomManager {
    private static ClassroomManager instance;
    private final Map<String, Classroom> classrooms;

    private ClassroomManager() {
        classrooms = new HashMap<>();
    }

    public static synchronized ClassroomManager getInstance() {
        if (instance == null) {
            instance = new ClassroomManager();
        }
        return instance;
    }

    public void addClassroom(String name) {
        if (classrooms.containsKey(name)) {
            System.out.println("Classroom already exists.");
            return;
        }
        classrooms.put(name, new Classroom(name));
        System.out.println("Classroom " + name + " has been created.");
    }

    public void addStudent(String id, String className) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found.");
            return;
        }
        c.addStudent(new Student(id));
        System.out.println("Student " + id + " enrolled in " + className + ".");
    }

    public void scheduleAssignment(String className, String details) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found.");
            return;
        }
        Assignment a = new Assignment(details);
        c.addAssignment(a);
        System.out.println("Assignment for " + className + " has been scheduled.");
    }

    public void submitAssignment(String studentId, String className, String details) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found.");
            return;
        }
        boolean success = c.submitAssignment(studentId, details);
        if (success) {
            System.out.println("Assignment submitted by Student " + studentId + " in " + className + ".");
        } else {
            System.out.println("Error: Could not submit assignment.");
        }
    }

    public void viewClassrooms() {
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms available.");
            return;
        }
        classrooms.values().forEach(System.out::println);
    }
}

// Classroom Entity
class Classroom {
    private final String name;
    private final List<Student> students;
    private final List<Assignment> assignments;

    public Classroom(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void addAssignment(Assignment a) {
        assignments.add(a);
    }

    public boolean submitAssignment(String studentId, String details) {
        Optional<Student> s = students.stream().filter(st -> st.getId().equals(studentId)).findFirst();
        if (s.isPresent()) {
            assignments.add(new Assignment(details + " (Submitted by " + studentId + ")"));
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Classroom: " + name + ", Students: " + students.size() + ", Assignments: " + assignments.size();
    }
}

// Student Entity
class Student {
    private final String id;

    public Student(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

// Assignment Entity
class Assignment {
    private final String details;

    public Assignment(String details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "Assignment: " + details;
    }
}
