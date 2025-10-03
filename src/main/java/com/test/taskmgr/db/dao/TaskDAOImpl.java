package com.test.taskmgr.db.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.test.taskmgr.db.DBManager;
import com.test.taskmgr.model.Task;

/**
 * Implementation of the TaskDAO interface for managing tasks in the database.
 */
public class TaskDAOImpl implements TaskDAO {
	
	public TaskDAOImpl() {
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * Creates a new task in the database.
	 * 
	 * @param task the Task object containing title and description
	 * @return the created Task object with assigned ID and default status "pending"
	 * @throws IllegalArgumentException if the task is null or title is null/empty
	 */
	public Task createTask(Task task) {
		Task newTask = null;
		
		if (task == null) {
			throw new IllegalArgumentException("Task cannot be null");
		}
		
		if (task.title() == null || task.title().isBlank()) {
			throw new IllegalArgumentException("Task title cannot be null or empty");
		}
		
		String insertSQL = "INSERT INTO tasks (title, description, status) VALUES (?, ?, ?);";
		
		try(Connection conn = DBManager.getConnection(); 
				PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
			pstmt.setString(1, task.title());
			pstmt.setString(2, task.description());
			pstmt.setString(3, "pending");
			pstmt.executeUpdate();
			
			String fetchSQL = "SELECT last_insert_rowid();"; 
			try (Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(fetchSQL)) {
				if(rs.next()) {
					int id = rs.getInt(1);
					newTask = new Task(id, task.title(), task.description(), "pending");
				}
			}	catch (SQLException se) {
				throw new RuntimeException(se);
			}
		}	catch(SQLException e) {
			throw new RuntimeException(e);
		}
		return newTask;
	}
	
	/**
	 * Retrieves a task by its ID from the database.
	 * 
	 * @param id the ID of the task to retrieve
	 * @return the Task object if found, otherwise null
	 */
	public Task getTaskById(int id) {
		Task task = null;
		
		String selectSQL = "SELECT id, title, description, status FROM tasks WHERE id = ?";
		
		try (Connection conn = DBManager.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
			pstmt.setInt(1, id);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					String title = rs.getString("title");
					String description = rs.getString("description");
					String status = rs.getString("status");
					task = new Task(id, title, description, status);
				}
			}	catch (SQLException se) {
				throw new RuntimeException(se);
			}
		}	catch(SQLException e) {
			throw new RuntimeException(e);
		}
		
		return task;
	}
	
	/**
	 * Updates an existing task in the database.
	 * 
	 * @param task the Task object containing updated details
	 * @return the updated Task object
	 * @throws IllegalArgumentException if the task is null or title is null/empty
	 */
	public Task updateTask(Task task) {
		Task updatedTask = null;
		try (Connection conn = DBManager.getConnection()) {
			String updateSQL = "UPDATE tasks SET title = ?, description = ?, status = ? WHERE id = ?";
			try (PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {
				pstmt.setString(1, task.title());
				pstmt.setString(2, task.description());
				pstmt.setString(3, task.status());
				pstmt.setInt(4, task.id());
				int affectedRows = pstmt.executeUpdate();
				if (affectedRows == 0) {
					throw new SQLException("Updating task failed, no rows affected.");
				}
				updatedTask = getTaskById(task.id());
			}	catch (SQLException se) {
				throw new RuntimeException(se);
			}
		}	catch(SQLException e) {
			throw new RuntimeException(e);
		}		
		return updatedTask;
	}
	
	/**
	 * Deletes a task by its ID from the database.
	 * 
	 * @param id the ID of the task to delete
	 * @return true if the task was deleted, false otherwise
	 */
	public boolean deleteTask(int id) {
		String deleteSQL = "DELETE FROM tasks WHERE id = ?";
		
		try (Connection conn = DBManager.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(deleteSQL)) {
			pstmt.setInt(1, id);
			int affectedRows = pstmt.executeUpdate();
			return affectedRows > 0;
		}	catch(SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	/**
	 * Retrieves all tasks from the database.
	 * 
	 * @return a list of all Task objects
	 */
	public java.util.List<Task> getAllTasks() {
		List<Task> tasks = new ArrayList<Task>();
		
		String selectSQL = "SELECT id, title, description, status FROM tasks";
		
		try (Connection conn = DBManager.getConnection();
				Statement stmt = conn.createStatement();){
			ResultSet rs = stmt.executeQuery(selectSQL);
			while (rs.next()) {
				tasks.add(new Task(rs.getInt("id"), 
									rs.getString("title"), 
									rs.getString("description"), 
									rs.getString("status")));
			}
		}	catch(SQLException e) {
			throw new RuntimeException(e);
		}
		return tasks;
	}

}
