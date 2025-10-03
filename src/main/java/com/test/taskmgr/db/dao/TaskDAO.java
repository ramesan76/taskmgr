package com.test.taskmgr.db.dao;

import java.util.List;

import com.test.taskmgr.model.Task;

/**
 * Data Access Object (DAO) interface for Task entity.
 */
public interface TaskDAO {

	public Task createTask(Task task);
	public Task getTaskById(int id);
	public Task updateTask(Task task);
	public boolean deleteTask(int id);
	public List<Task> getAllTasks();
	
}
