package org.example.view;

import org.example.controller.TaskController;
import org.example.model.TaskStatus;
import java.util.Scanner;

public class TaskView
{
    private TaskController controller;
    private TaskStatus taskStatus;
    private Scanner sc;

    public TaskView()
    {
        this.controller = new TaskController();
        this.sc = new Scanner(System.in);
    }

    public void showMenu()
    {
        System.out.println("Escriba el nombre de la tarea:");
        String nombreTarea = sc.nextLine();

        controller.createTask(nombreTarea, TaskStatus.ToDo);
    }
}
