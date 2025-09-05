package com.taskmanagementsystem.json;
import com.fasterxml.jackson.databind.*;

import java.io.*;
import java.util.*;

public class TaskRepository {
    private final File file;
    private final ObjectMapper mapper = new ObjectMapper();
    private final ObjectWriter pretty = mapper.writerWithDefaultPrettyPrinter();

    public TaskRepository(String path) {
        this.file = new File(path);
    }

    public List<Task> load() {
        try {
            if (!file.exists()) {
                return new ArrayList<>();
            }
            Task[] arr = mapper.readValue(file, Task[].class);
            List<Task> list = new ArrayList<>();
            if (arr != null) {
                for (Task t : arr) {
                    list.add(t);
                }
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void save(List<Task> tasks) {
        try {
            pretty.writeValue(file, tasks);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean existsById(List<Task> tasks, int id) {
        return tasks.stream()
                     .anyMatch(t -> t.getId() == id);
    }

    public Optional<Task> findById(List<Task> tasks, int id) {
        return tasks.stream()
                    .filter(t -> t.getId() == id)
                    .findFirst();
    }
}
