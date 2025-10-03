package com.test.taskmgr;

import java.net.URI;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import com.test.taskmgr.db.DBManager;
import com.test.taskmgr.resources.TaskResourceConfig;

public class TaskManagerApplication {

	public static final String BASE_URI = String.format("http://localhost:%s/api/", System.getProperty("server.port", "8080"));
	
	public static HttpServer startServer() {
		final ResourceConfig rc = new TaskResourceConfig();
		return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
	}
	
	public static void main(String[] args) {
		try {
			DBManager.intializeDB();	// Initialize the database
			
			final HttpServer server = startServer();	// Start the Jersey server
			System.out.println("Started server at: " + BASE_URI);
			
			System.out.println("Press Ctrl+C to stop the server...");
			System.in.read();	// Wait for user input to stop the server
			server.shutdownNow();	// Shutdown the server
		}	catch(Exception ex) {
			System.err.println(ex);
		}

	}

}
