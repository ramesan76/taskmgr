package org.test.taskmgr.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;

import com.test.taskmgr.model.Task;
import com.test.taskmgr.resources.TaskResource;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.Response;

public class TaskResourceTest extends JerseyTest {

	@Override
	protected Application configure() {
		return new ResourceConfig(TaskResource.class);
	}
	
	// Test creating a new task
	@Test
	public void testCreateTask() {
		Response response = target("/tasks/").request()
				.post(Entity.json(new Task(null, "Test Task", "This is a test task", "pending")));
		assertEquals(200, response.getStatus());
		Task createdTask = response.readEntity(Task.class);
		assertEquals("Test Task", createdTask.title());
		
	}
}
