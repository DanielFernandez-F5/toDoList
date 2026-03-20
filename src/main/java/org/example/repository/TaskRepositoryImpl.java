package org.example.repository;

import org.example.config.DBManager;
import org.example.model.Task;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TaskRepositoryImpl
{
    private Connection connection;

    public void saveTask(Task task)
    {
        String querySQLCreate = "INSERT INTO tasks (taskName, statement) VALUES ('"
            + task.getTaskName() + "', '"
            + task.getStatement() + "')";

        try {
            connection = DBManager.initConnection();
            Statement statement = connection.createStatement();
            statement.execute(querySQLCreate);
            System.out.println(">> [Database] Tarea guardada correctamente :)");
        } catch (SQLException e) {
            System.out.println(">> [Error Repo] " + e.getMessage());
        } finally {
            DBManager.closeConnection();
        }
    }
}
