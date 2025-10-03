package com.test.taskmgr.resources;

import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

/**
 * Resource configuration class for the Task Manager application.
 */
public class TaskResourceConfig extends ResourceConfig {
	public TaskResourceConfig() {
		packages("com.test.taskmgr.resources").		// Register all resource classes in the specified package
		register(JacksonFeature.class); // To support JSON serialization/deserialization in Jersey when running as a standalone application
	}

}
