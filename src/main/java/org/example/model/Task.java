package org.example.model;

public class Task
{
    private int id;
    private String taskName;
    private TaskStatus statement;

    public Task(String taskName, TaskStatus statement)
    {
        this.taskName = taskName;
        this.statement = statement;
    }

    public int getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public TaskStatus getStatement() {
        return statement;
    }

    public void setStatement(TaskStatus statement) {
        this.statement = statement;
    }
}
