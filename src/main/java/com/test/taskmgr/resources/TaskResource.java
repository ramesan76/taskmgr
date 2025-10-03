package com.test.taskmgr.resources;

import java.util.ArrayList;
import java.util.List;

import com.test.taskmgr.db.dao.TaskDAO;
import com.test.taskmgr.db.dao.TaskDAOImpl;
import com.test.taskmgr.model.Task;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;

/**
 * RESTful resource class for managing tasks.
 */
@Path("/tasks")
public class TaskResource {
	
	public TaskResource() {
		
	}
	
	// Create a new task
	@POST
	@Path("/")
	@Produces("application/json")
	@Consumes("application/json")
	public Response createTask(Task task) {
		TaskDAO taskDAO = new TaskDAOImpl();
		Task newTask = null;
		try {
			newTask = taskDAO.createTask(task);
		}	catch(Exception e) {
			System.err.println("Error creating task: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error creating task").build();
		}
		System.out.println("Created task: " + newTask);
		return Response.ok(newTask).build();
	}

	@GET
	@Path("/")
	@Produces("application/json")
	public Response getAllTasks() {
		List<Task> tasks = new ArrayList<Task>();
		TaskDAO taskDAO = new TaskDAOImpl();
		try {
			tasks = taskDAO.getAllTasks();
		}	catch(Exception e) {
			System.err.println("Error fetching tasks: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error fetching tasks").build();
		}
		return Response.ok(tasks).build();
	}
	
	@GET
	@Path("/{id}")
	@Produces("application/json")
	public Response getTaskById(@PathParam("id") int id) {
		Task task = null;
		TaskDAO taskDAO = new TaskDAOImpl();
		try {
			task = taskDAO.getTaskById(id);
		}	catch(Exception e) {
			System.err.println("Error fetching task: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error fetching task").build();
		}
		if (task == null) {
			return Response.status(Response.Status.NOT_FOUND).entity("Task not found").build();
		}
		return Response.ok(task).build();
	}
	
	@PUT
	@Path("/{id}")
	@Produces("application/json")
	@Consumes("application/json")
	public Response updateTask(@PathParam("id") int id, Task task) {
		if (task == null || task.title() == null || task.title().isBlank()) {
			return Response.status(Response.Status.BAD_REQUEST).entity("Invalid task data").build();
		}
		
		if (task.status() == null || 
				(!task.status().equals("pending") && !task.status().equals("completed"))) {
			return Response.status(Response.Status.BAD_REQUEST).entity("Invalid task status").build();
		}
		
		TaskDAO taskDAO = new TaskDAOImpl();
		Task existingTask = null;
		try {
			existingTask = taskDAO.getTaskById(id);
			if (existingTask == null) {
				return Response.status(Response.Status.NOT_FOUND).entity("Task not found").build();
			}
			Task updatedTask = new Task(id, task.title(), task.description(), task.status());
			Task resultTask = taskDAO.updateTask(updatedTask);
			return Response.ok(resultTask).build();
		}	catch(Exception e) {
			System.err.println("Error updating task: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error updating task").build();
		}
	}
	
	@DELETE
	@Path("/{id}")
	public Response deleteTask(@PathParam("id") int id) {
		TaskDAO taskDAO = new TaskDAOImpl();
		try {
			boolean deleted = taskDAO.deleteTask(id);
			if (!deleted) {
				return Response.status(Response.Status.NOT_FOUND).entity("Task not found").build();
			}
			return Response.ok("Deleted Successfully!").build();
		}	catch(Exception e) {
			System.err.println("Error deleting task: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error deleting task").build();
		}
	}
}
