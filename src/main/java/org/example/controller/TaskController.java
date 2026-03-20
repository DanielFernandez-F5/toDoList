package org.example.controller;

import org.example.model.Task;
import org.example.model.TaskStatus;
import org.example.repository.TaskRepositoryImpl;

public class TaskController
{
    private TaskRepositoryImpl repository;

    public TaskController()
    {
        this.repository = new TaskRepositoryImpl();
    }

    public void createTask(String taskName, TaskStatus taskStatus)
    {
        Task newTask = new Task(taskName, taskStatus);
        repository.saveTask(newTask);
    }
}
