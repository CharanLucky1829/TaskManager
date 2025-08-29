import java.util.ArrayList;
import java.util.Scanner;

// Step 1: Define Task class
class Task {
    private int id;
    private String title;
    private String description;

    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("---------------------");
    }
}

public class TaskManager {
    static ArrayList<Task> tasks = new ArrayList<>();
    static int idCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Menu loop
        do {
            System.out.println("\n===== Task Manager Menu =====");
            System.out.println("1. Create Task");
            System.out.println("2. Read Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    createTask(scanner);
                    break;
                case 2:
                    ReadTasks();
                    break;
                case 3:
                    updateTask(scanner);
                    break;
                case 4:
                    deleteTask(scanner);
                    break;
                case 5:
                    System.out.println("Exiting Task Manager. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }

    // Step 2: Create new task
    public static void createTask(Scanner scanner) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter task description: ");
        String desc = scanner.nextLine();

        Task task = new Task(idCounter++, title, desc);
        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    // Step 3: Read and display tasks
    public static void ReadTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to display.");
            return;
        }
        System.out.println("\n--- Task List ---");
        for (Task task : tasks) {
            task.display();
        }
    }

    // Step 4: Update task
    public static void updateTask(Scanner scanner) {
        System.out.print("Enter task ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        for (Task task : tasks) {
            if (task.getId() == id) {
                System.out.print("Enter new title: ");
                String newTitle = scanner.nextLine();
                System.out.print("Enter new description: ");
                String newDesc = scanner.nextLine();
                task.setTitle(newTitle);
                task.setDescription(newDesc);
                System.out.println("Task updated successfully.");
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    // Step 5: Delete task
    public static void deleteTask(Scanner scanner) {
        System.out.print("Enter task ID to delete: ");
        int id = scanner.nextInt();

        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                System.out.println("Task deleted successfully.");
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }
}
