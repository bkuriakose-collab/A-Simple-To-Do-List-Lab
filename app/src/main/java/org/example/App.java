package org.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TodoList list = new TodoList();

        boolean running = true;

        System.out.println("Welcome to the To-Do List Program!");

        while (running) {
            System.out.println();
            System.out.println("Menu");
            System.out.println("1. Add a task");
            System.out.println("2. Mark a task complete");
            System.out.println("3. View all tasks");
            System.out.println("4. View complete tasks");
            System.out.println("5. View incomplete tasks");
            System.out.println("6. Clear the list");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter the task description: ");
                String description = input.nextLine();

                list.add(description);

                System.out.println("Task added.");
            } else if (choice.equals("2")) {
                System.out.println("All Tasks:");
                System.out.print(list.all());

                System.out.print("Enter the task number to mark complete: ");
                String taskNumberText = input.nextLine();

                try {
                    int taskNumber = Integer.parseInt(taskNumberText);
                    boolean completed = list.complete(taskNumber);

                    if (completed) {
                        System.out.println("Task marked complete.");
                    } else {
                        System.out.println("Invalid task number. Please try again.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid task number. Please enter a whole number.");
                }
            } else if (choice.equals("3")) {
                System.out.println("All Tasks:");
                System.out.print(list.all());
            } else if (choice.equals("4")) {
                System.out.println("Complete Tasks:");
                System.out.print(list.complete());
            } else if (choice.equals("5")) {
                System.out.println("Incomplete Tasks:");
                System.out.print(list.incomplete());
            }
            else if (choice.equals("6")) {
                list.clear();
                System.out.println("The to-do list has been cleared.");
            }
            else if (choice.equals("7")) {
                running = false;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("Thank you for using the To-Do List Program. Goodbye!");

        input.close();
    }
}
