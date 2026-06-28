package org.example;

import java.util.ArrayList;

public class TodoList {
    private ArrayList<Task> tasks;

    public TodoList() {
        tasks = new ArrayList<Task>();
    }

    public void add(String description) {
        if (description != null && !description.equals("")) {
            Task task = new Task(description);
            tasks.add(task);
        }
    }

    public boolean complete(int taskNumber) {
        if (taskNumber >= 1 && taskNumber <= tasks.size()) {
            Task task = tasks.get(taskNumber - 1);
            task.markComplete();

            return true;
        }

        return false;
    }

    public String all() {
        String result = "";

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);

            if (task.isComplete()) {
                result = result + (i + 1) + ". [x] " + task.getDescription() + "\n";
            } else {
                result = result + (i + 1) + ". [ ] " + task.getDescription() + "\n";
            }
        }

        return result;
    }

    public String complete() {
        String result = "";

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);

            if (task.isComplete()) {
                result = result + (i + 1) + ". [x] " + task.getDescription() + "\n";
            }
        }

        return result;
    }

    public String incomplete() {
        String result = "";

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);

            if (!task.isComplete()) {
                result = result + (i + 1) + ". [ ] " + task.getDescription() + "\n";
            }
        }

        return result;
    }

    public void clear() {
        tasks.clear();
    }
}
