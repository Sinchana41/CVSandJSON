package com.taskmanagementsystem.json;
import java.util.*;

public class TaskApp {
    private static final String TASKS_FILE = "tasks.json";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskRepository repo = new TaskRepository(TASKS_FILE);

        while (true) {
            System.out.println("\n=== Task Management ===");
            System.out.println("1. Add New Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task (description & due date)");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task as Completed");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addTask(scanner, repo);
                case "2" -> viewAll(repo);
                case "3" -> updateTask(scanner, repo);
                case "4" -> deleteTask(scanner, repo);
                case "5" -> markCompleted(scanner, repo);
                case "0" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void addTask(Scanner sc, TaskRepository repo) {
        List<Task> tasks = repo.load();
        int id = readInt(sc, "Enter task ID (unique): ");
        if (repo.existsById(tasks, id)) {
            System.out.println("Task ID already exists.");
            return;
        }
        System.out.print("Description: ");
        String desc = sc.nextLine();
        System.out.print("Due date (YYYY-MM-DD or any string): ");
        String due = sc.nextLine();
        tasks.add(new Task(id, desc, due, false));
        repo.save(tasks);
        System.out.println("Task added.");
    }

    private static void viewAll(TaskRepository repo) {
        List<Task> tasks = repo.load();
        if (tasks.isEmpty())
            System.out.println("(no tasks)");
        else
            tasks.forEach(System.out::println);
    }

    private static void updateTask(Scanner sc, TaskRepository repo) {
        List<Task> tasks = repo.load();
        int id = readInt(sc, "Enter task ID to update: ");
        var opt = repo.findById(tasks, id);
        if (opt.isEmpty()) {
            System.out.println("Not found.");
            return;
        }
        Task t = opt.get();
        System.out.print("New description (leave blank to keep): ");
        String nd = sc.nextLine();
        if (!nd.isBlank()) t.setDescription(nd);
        System.out.print("New due date (leave blank to keep): ");
        String dd = sc.nextLine();
        if (!dd.isBlank()) t.setDueDate(dd);
        repo.save(tasks);
        System.out.println("Updated.");
    }

    private static void deleteTask(Scanner sc, TaskRepository repo) {
        List<Task> tasks = repo.load();
        int id = readInt(sc, "Enter task ID to delete: ");
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        repo.save(tasks);
        System.out.println(removed ? "Deleted." : "Not found.");
    }

    private static void markCompleted(Scanner sc, TaskRepository repo) {
        List<Task> tasks = repo.load();
        int id = readInt(sc, "Enter task ID to mark completed: ");
        var opt = repo.findById(tasks, id);
        if (opt.isEmpty()) {
            System.out.println("Not found.");
            return;
        }
        opt.get().setCompleted(true);
        repo.save(tasks);
        System.out.println("Marked as completed.");
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }
}
